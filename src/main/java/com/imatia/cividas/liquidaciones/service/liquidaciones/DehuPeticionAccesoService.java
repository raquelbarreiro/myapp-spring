package com.imatia.cividas.liquidaciones.service.liquidaciones;

import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.imatia.cividas.liquidaciones.feign.BuscarSujetoClient;
import com.imatia.cividas.liquidaciones.feign.NuevoSujetoClient;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaLocaliza;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.liquidaciones.model.sujetos.RespuestaBuscarSujetos;
import com.imatia.cividas.liquidaciones.model.sujetos.RespuestaNuevoSujeto;
import com.imatia.cividas.liquidaciones.model.sujetos.SolicitudBuscarSujetos;
import com.imatia.cividas.liquidaciones.model.sujetos.SolicitudNuevoSujeto;
import com.imatia.cividas.liquidaciones.model.xem.XemDocum;
import com.imatia.cividas.liquidaciones.repository.xem.XemUltNumRepository;
import com.imatia.cividas.liquidaciones.service.DehuAnexosService;
import com.imatia.cividas.liquidaciones.service.DehuRespuestaPeticionAccesoService;
import com.imatia.cividas.liquidaciones.service.registro.RegistroService;
import com.imatia.cividas.liquidaciones.service.utils.PropertiesUtils;
import com.imatia.cividas.liquidaciones.service.utils.ReplaceUtils;
import com.imatia.cividas.liquidaciones.service.utils.XemService;
import com.imatia.cividas.registro.common.model.response.RegAsientoResponse;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.common.EventoEnum;
import com.imatia.cividas.registro.lema.wsdl.consultaanexos.ConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.ConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.RespuestaConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.peticionacceso.PeticionAcceso;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaanexos.RespuestaConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Envio;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.AnexoReferencia;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;

import io.micrometer.core.instrument.util.StringUtils;

@Service
public class DehuPeticionAccesoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DehuCronService.class);
    private static final String RESPONSE_CODE_SUCCESS = "200";

    @Value("${dehu.data.docum.unr}")
    private Integer documUnrValue;

    private final DehuService service;
    private final DehuRespuestaPeticionAccesoService dehuRespuestaPeticionAccesoService;
    private final DehuAnexosService dehuAnexosService;
    private final BuscarSujetoClient buscarSujetoClient;
    private final NuevoSujetoClient nuevoSujetoClient;
    private final PropertiesUtils propertiesUtil;
    private final XemService xemService;
    private final XemUltNumRepository xemUltNumRepository;
    private final RegistroService registroService;

    public DehuPeticionAccesoService(DehuService service, DehuRespuestaPeticionAccesoService dehuRespuestaPeticionAccesoService,
                                     DehuAnexosService dehuAnexosService, BuscarSujetoClient buscarSujetoClient, NuevoSujetoClient nuevoSujetoClient,
                                     PropertiesUtils propertiesUtil, XemService xemService, XemUltNumRepository xemUltNumRepository, RegistroService registroService) {
        this.service = service;
        this.dehuRespuestaPeticionAccesoService = dehuRespuestaPeticionAccesoService;
        this.dehuAnexosService = dehuAnexosService;
        this.buscarSujetoClient = buscarSujetoClient;
        this.nuevoSujetoClient = nuevoSujetoClient;
        this.propertiesUtil = propertiesUtil;
        this.xemService = xemService;
        this.xemUltNumRepository = xemUltNumRepository;
        this.registroService = registroService;
    }

    @Transactional
    public XemDocum processPeticionAcceso(Envio envio, DehuRespuestaLocaliza dehuRespuestaLocaliza) throws IOException {
        PeticionAcceso peticionAcceso = createPeticionAcceso(envio);
        DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso = new DehuRespuestaPeticionAcceso();
        DehuRespuestaPeticionAcceso.updateRequestResponseWithDataFromEnvio(dehuRespuestaPeticionAcceso, envio);

        ResponseDehuData<RespuestaPeticionAcceso> respuestaPeticionAcceso = service.peticionAcceso(peticionAcceso, propertiesUtil.getProperty("service.environment"));

        if (!Objects.equals(respuestaPeticionAcceso.getCommonServiceData().getCode(), RESPONSE_CODE_SUCCESS)) {
	        LOGGER.error("Error en la petición de acceso: " + respuestaPeticionAcceso.getCommonServiceData().getDescription());
	        dehuRespuestaPeticionAccesoService.createErrorCase(respuestaPeticionAcceso, dehuRespuestaPeticionAcceso, dehuRespuestaLocaliza, peticionAcceso);
			throw new RuntimeException("Error en la petición de acceso, el código de respuesta fue '"
					+ respuestaPeticionAcceso.getCommonServiceData().getCode() + "' y la descripción: "
					+ respuestaPeticionAcceso.getCommonServiceData().getDescription());				
        }

        NotificationExtraData notificationExtraData = new NotificationExtraData();
        notificationExtraData.setCurrentDocum(updateCurrentDocum());
        notificationExtraData.setCurrentDate();

        dehuRespuestaPeticionAcceso = dehuRespuestaPeticionAccesoService.create(respuestaPeticionAcceso, dehuRespuestaPeticionAcceso, dehuRespuestaLocaliza, notificationExtraData);

        if (respuestaPeticionAcceso.getSpecificStateData().getAnexos() != null) {
            processAnexos(respuestaPeticionAcceso.getSpecificStateData(), dehuRespuestaPeticionAcceso, notificationExtraData);
        }

        RespuestaBuscarSujetos respuestaBuscarSujetos = manageSujetos(Optional.ofNullable(dehuRespuestaPeticionAcceso.getNifOrganismoEmisor()).orElse(dehuRespuestaPeticionAcceso.getCodigoOrganismoEmisor()), dehuRespuestaPeticionAcceso.getNombreOrganismoEmisor(), dehuRespuestaPeticionAcceso.getNombreOrganismoEmisor());
        XemDocum xemDocum = xemService.manageXem(dehuRespuestaPeticionAcceso, respuestaBuscarSujetos, notificationExtraData);

        RegAsientoResponse asientoResponse = registroService.createAsientoEntrada(dehuRespuestaPeticionAcceso, notificationExtraData);
        xemService.updateXemNumReg(xemDocum, asientoResponse);
        //Se añadirá un campo con el número de documento de XEM en la tabla dehu_respuesta_peticion_acceso para almacenar el número de documento creado una vez que el proceso finalizó correctamente.
        dehuRespuestaPeticionAccesoService.updateNumDocXem(dehuRespuestaPeticionAcceso.getId(), xemDocum.getDocum());

        notificationExtraData.resetCurrentTramitNumber();
        return xemDocum;
    }
    
    @Transactional
    public XemDocum processConsultaRealizadas(com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Envio envio, DehuRespuestaLocaliza dehuRespuestaLocaliza) throws IOException {
        
    	
    	ConsultaRealizadas consultaRealizadas = createConsultaRealizadas(envio);
        DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso = new DehuRespuestaPeticionAcceso();
        DehuRespuestaPeticionAcceso.updateRequestResponseWithDataFromEnvioRealizadas(dehuRespuestaPeticionAcceso, envio);

        ResponseDehuData<RespuestaConsultaRealizadas> respuestaConsultaRealizadas = service.consultaRealizadas(consultaRealizadas, propertiesUtil.getProperty("service.environment"));

        if (!Objects.equals(respuestaConsultaRealizadas.getCommonServiceData().getCode(), RESPONSE_CODE_SUCCESS)) {
            LOGGER.error("Error en la petición de acceso: " + respuestaConsultaRealizadas.getCommonServiceData().getDescription());
            dehuRespuestaPeticionAccesoService.createErrorCaseRealizadas(respuestaConsultaRealizadas, dehuRespuestaPeticionAcceso, dehuRespuestaLocaliza, consultaRealizadas);
			throw new RuntimeException("Error en la petición de acceso, el código de respuesta fue '"
					+ respuestaConsultaRealizadas.getCommonServiceData().getCode() + "' y la descripción: "
					+ respuestaConsultaRealizadas.getCommonServiceData().getDescription());
        }

        NotificationExtraData notificationExtraData = new NotificationExtraData();
        notificationExtraData.setCurrentDocum(updateCurrentDocum());
        notificationExtraData.setCurrentDate();

        dehuRespuestaPeticionAcceso = dehuRespuestaPeticionAccesoService.createRealizadas(respuestaConsultaRealizadas, dehuRespuestaPeticionAcceso, dehuRespuestaLocaliza, notificationExtraData);

        if (respuestaConsultaRealizadas.getSpecificStateData().getAnexos() != null) {
            processAnexosRealizadas(respuestaConsultaRealizadas.getSpecificStateData(), dehuRespuestaPeticionAcceso, notificationExtraData);
        }

        RespuestaBuscarSujetos respuestaBuscarSujetos = manageSujetos(Optional.ofNullable(dehuRespuestaPeticionAcceso.getNifOrganismoEmisor()).orElse(dehuRespuestaPeticionAcceso.getCodigoOrganismoEmisor()), dehuRespuestaPeticionAcceso.getNombreOrganismoEmisor(), dehuRespuestaPeticionAcceso.getNombreOrganismoEmisor());
        XemDocum xemDocum = xemService.manageXem(dehuRespuestaPeticionAcceso, respuestaBuscarSujetos, notificationExtraData);

        RegAsientoResponse asientoResponse = registroService.createAsientoEntrada(dehuRespuestaPeticionAcceso, notificationExtraData);
        xemService.updateXemNumReg(xemDocum, asientoResponse);
        //Se añadirá un campo con el número de documento de XEM en la tabla dehu_respuesta_peticion_acceso para almacenar el número de documento creado una vez que el proceso finalizó correctamente.
        dehuRespuestaPeticionAccesoService.updateNumDocXem(dehuRespuestaPeticionAcceso.getId(), xemDocum.getDocum());

        notificationExtraData.resetCurrentTramitNumber();
        return xemDocum;
    }

    private Integer updateCurrentDocum() {
    	
        xemUltNumRepository.increaseXemUltNum();
        return xemUltNumRepository.findXemUltNumByUnr(documUnrValue).getNexp();
    }

    private void processAnexos(RespuestaPeticionAcceso respuestaPeticionAcceso, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {
        ConsultaAnexos consultaAnexos = new ConsultaAnexos();
        fillConsultaAnexosWithRespuestaPeticionAcceso(consultaAnexos, respuestaPeticionAcceso);

        if (respuestaPeticionAcceso.getAnexos().getAnexosReferencia() != null) {
            processAnexosReferencia(respuestaPeticionAcceso.getAnexos().getAnexosReferencia().getAnexoReferencia(), consultaAnexos, respuestaPeticionAcceso, dehuRespuestaPeticionAcceso, notificationExtraData);
        }
        if (respuestaPeticionAcceso.getAnexos().getAnexosUrl() != null) {
            processAnexosUrl(respuestaPeticionAcceso, dehuRespuestaPeticionAcceso, notificationExtraData);
        }

    }
    
    private void processAnexosRealizadas(RespuestaConsultaRealizadas respuestaConsultaRealizadas, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {

        if (respuestaConsultaRealizadas.getAnexos().getAnexosReferencia() != null) {
        	
        	// El ws de realizadas no tiene un método para descargar anexos por referencia, por lo tanto no podemos descargarlos 
            throw new RuntimeException("La notificación tiene anexos por referencia que no podemos descargar");
        }
        if (respuestaConsultaRealizadas.getAnexos().getAnexosUrl() != null) {
            processAnexosUrlRealizadas(respuestaConsultaRealizadas, dehuRespuestaPeticionAcceso, notificationExtraData);
        }

    }

    private void processAnexosReferencia(List<AnexoReferencia> anexoReferencias, ConsultaAnexos consultaAnexos, RespuestaPeticionAcceso peticionAcceso, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {
        anexoReferencias.forEach(anexo -> {
            consultaAnexos.setReferencia(anexo.getReferenciaDocumento());
            ResponseDehuData<RespuestaConsultaAnexos> response = service.consultaAnexos(consultaAnexos, propertiesUtil.getProperty("service.environment"));
            dehuAnexosService.create(response, peticionAcceso, dehuRespuestaPeticionAcceso, notificationExtraData);
        });
    }

    private void processAnexosUrl(RespuestaPeticionAcceso peticionAcceso, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {
    	peticionAcceso.getAnexos().getAnexosUrl().getAnexoUrl().forEach(anexo -> {
            dehuAnexosService.createAnexoWithUrl(anexo, peticionAcceso, dehuRespuestaPeticionAcceso, notificationExtraData);
        });
    }
    
    private void processAnexosUrlRealizadas(RespuestaConsultaRealizadas respuestaConsultaRealizadas, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {
    	respuestaConsultaRealizadas.getAnexos().getAnexosUrl().getAnexoUrl().forEach(anexo -> {
            dehuAnexosService.createAnexoWithUrl(anexo, respuestaConsultaRealizadas, dehuRespuestaPeticionAcceso, notificationExtraData);
        });
    }

    private PeticionAcceso createPeticionAcceso(Envio envio) {
        PeticionAcceso peticionAcceso = new PeticionAcceso();
        peticionAcceso.setEvento(EventoEnum.ACEPTADA);
        peticionAcceso.setNifReceptor(propertiesUtil.getProperty("dehu.data.receptor.nif"));
        peticionAcceso.setNombreReceptor(propertiesUtil.getProperty("dehu.data.receptor.name"));
        peticionAcceso.setIdentificador(envio.getIdentificador());
        peticionAcceso.setCodigoOrigen(envio.getCodigoOrigen());
        peticionAcceso.setConcepto(ReplaceUtils.normalizarComillas(envio.getConcepto()));
        return peticionAcceso;
    }
    
    private ConsultaRealizadas createConsultaRealizadas(com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Envio envio) {
    	
    	ConsultaRealizadas consultaRealizadas = new ConsultaRealizadas();
    	consultaRealizadas.setNifPeticion(propertiesUtil.getProperty("dehu.data.receptor.nif"));
    	consultaRealizadas.setNombrePeticion(propertiesUtil.getProperty("dehu.data.receptor.name"));
    	consultaRealizadas.setIdentificador(envio.getIdentificador());
    	consultaRealizadas.setCodigoOrigen(new BigInteger(envio.getCodigoOrigen()));
    	consultaRealizadas.setConcepto(ReplaceUtils.normalizarComillas(envio.getConcepto()));
        return consultaRealizadas;
    }

    private void fillConsultaAnexosWithRespuestaPeticionAcceso(ConsultaAnexos consultaAnexos,
                                                               RespuestaPeticionAcceso respuestaPeticionAcceso) {
        consultaAnexos.setNifReceptor(propertiesUtil.getProperty("dehu.data.receptor.nif"));
        consultaAnexos.setIdentificador(respuestaPeticionAcceso.getIdentificador());
        consultaAnexos.setCodigoOrigen(respuestaPeticionAcceso.getCodigoOrigen());
    }

    private RespuestaBuscarSujetos manageSujetos(String dni, String nombre, String apellido) {

    	SolicitudBuscarSujetos solicitudBuscarSujetos = new SolicitudBuscarSujetos(dni, propertiesUtil.getProperty("sujetos.aplicacionOrigen"), propertiesUtil.getProperty("sujetos.origenDatosInteresado"));
        RespuestaBuscarSujetos respuestaBuscarSujetos = buscarSujetoClient.buscarSujetos(solicitudBuscarSujetos);

        if (respuestaBuscarSujetos.getIdSujeto() == null || "NO_DATA_RESULT".equalsIgnoreCase(respuestaBuscarSujetos.getError()) ) {
        	
        	LOGGER.info("Se va a crear el sujeto con identificador '" + dni + "'");
            RespuestaNuevoSujeto nuevoSujeto = crearSolicitudNuevoSujeto(dni, nombre, apellido);
            
            if(StringUtils.isNotEmpty(nuevoSujeto.getError())) {
            	throw new RuntimeException("Se ha producido un error al hacer la creación del sujeto, el error es: " + nuevoSujeto.getError());
            }

            if (nuevoSujeto.getIdsujeto() != null) {
            	respuestaBuscarSujetos = buscarSujetoClient.buscarSujetos(solicitudBuscarSujetos);

            	if(StringUtils.isNotEmpty(respuestaBuscarSujetos.getError())) {
                	throw new RuntimeException("Se ha producido un error al hacer la consulta del sujeto, el error es: " + respuestaBuscarSujetos.getError());
                }
            }
        } else if(StringUtils.isNotEmpty(respuestaBuscarSujetos.getError())) {
        	
        	throw new RuntimeException("Se ha producido un error al hacer la consulta del sujeto, el error es: '" + respuestaBuscarSujetos.getError() + "' al consultar el identificador: '" + dni + "'");        	
        }
        return respuestaBuscarSujetos;
    }


    private RespuestaNuevoSujeto crearSolicitudNuevoSujeto(String dni, String nombre, String apellido) {
        SolicitudNuevoSujeto nuevoSujeto = new SolicitudNuevoSujeto();
        SolicitudNuevoSujeto.KeyValue keyValue = new SolicitudNuevoSujeto.KeyValue();

        keyValue.setDni(dni);
        keyValue.setNomSuje(truncarString(nombre));
        keyValue.setApellido1Suj(truncarString(apellido));

        fillSolicitudNuevoSujeto(keyValue);

        nuevoSujeto.setKv(keyValue);
        return nuevoSujetoClient.nuevoSujeto(nuevoSujeto);
    }

    private void fillSolicitudNuevoSujeto(SolicitudNuevoSujeto.KeyValue keyValue) {
        keyValue.setFuapor(propertiesUtil.getProperty("xem.usuario"));
        keyValue.setOrigenDatos(propertiesUtil.getProperty("sujetos.origenDatosInteresado"));
        keyValue.setAplicacionOrigen(propertiesUtil.getProperty("sujetos.aplicacionOrigen"));
    }

    private String truncarString(String original) {
        if (original != null && original.length() > 40) {
            return original.substring(0, 40);
        } else {
            return original;
        }
    }


}
