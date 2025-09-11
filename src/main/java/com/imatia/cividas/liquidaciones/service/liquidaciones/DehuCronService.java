package com.imatia.cividas.liquidaciones.service.liquidaciones;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.imatia.cividas.liquidaciones.cmis.CmisResourceManager;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaLocaliza;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAccesoReintentos;
import com.imatia.cividas.liquidaciones.model.DehuUltimaEjecucion;
import com.imatia.cividas.liquidaciones.model.SuccessfullNotificationForEmail;
import com.imatia.cividas.liquidaciones.model.xem.XemDocum;
import com.imatia.cividas.liquidaciones.repository.DehuUltimaEjecucionRepository;
import com.imatia.cividas.liquidaciones.service.DehuRespuestaLocalizaService;
import com.imatia.cividas.liquidaciones.service.DehuRespuestaPeticionAccesoReintentosService;
import com.imatia.cividas.liquidaciones.service.DehuRespuestaPeticionAccesoService;
import com.imatia.cividas.liquidaciones.service.utils.PropertiesUtils;
import com.imatia.cividas.liquidaciones.service.utils.ReplaceUtils;
import com.imatia.cividas.liquidaciones.service.utils.TimerUtils;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.common.TipoEnvioEnum;
import com.imatia.cividas.registro.lema.wsdl.common.VinculoEnum;
import com.imatia.cividas.registro.lema.wsdl.localiza.Localiza;
import com.imatia.cividas.registro.lema.wsdl.localizarealizadas.LocalizaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.localizarealizadas.RespuestaLocalizaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Envio;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.RespuestaLocaliza;

@Service
public class DehuCronService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DehuCronService.class);
    private static final String RESPONSE_CODE_SUCCESS = "200";
    @Value("${dehu.num_reintentos_max}")
    private Integer numReintentosMax;

    private final DehuService service;
    private final DehuRespuestaLocalizaService dehuRespuestaLocalizaService;
    private final PropertiesUtils propertiesUtil;
    private final DehuPeticionAccesoService dehuPeticionAccesoService;
    private final DehuMailService dehuMailUtils;
    private final DehuStatsService dehuStatsService;
    private final CmisResourceManager cmisService;
    private final DehuRespuestaPeticionAccesoService dehuRespuestaPeticionAccesoService;
    private final DehuRespuestaPeticionAccesoReintentosService dehuRespuestaPeticionAccesoReintentosService;
    private final DehuUltimaEjecucionRepository dehuUltimaEjecucionRepository; 

    @Autowired
	public DehuCronService(DehuService service, DehuRespuestaLocalizaService dehuRespuestaLocalizaService,
			PropertiesUtils propertiesUtil, DehuPeticionAccesoService dehuPeticionAccesoService,
			DehuMailService dehuMailUtils, DehuStatsService dehuStatsService, CmisResourceManager cmisService,
			DehuRespuestaPeticionAccesoService dehuRespuestaPeticionAccesoService,
			DehuRespuestaPeticionAccesoReintentosService dehuRespuestaPeticionAccesoReintentosService,
			DehuUltimaEjecucionRepository dehuUltimaEjecucionRepository) {
        
    	this.service = service;
        this.dehuRespuestaLocalizaService = dehuRespuestaLocalizaService;
        this.propertiesUtil = propertiesUtil;
        this.dehuPeticionAccesoService = dehuPeticionAccesoService;
        this.dehuMailUtils = dehuMailUtils;
        this.dehuStatsService = dehuStatsService;
        this.cmisService = cmisService;
        this.dehuRespuestaPeticionAccesoService = dehuRespuestaPeticionAccesoService;
        this.dehuRespuestaPeticionAccesoReintentosService = dehuRespuestaPeticionAccesoReintentosService;
        this.dehuUltimaEjecucionRepository = dehuUltimaEjecucionRepository;
    }

	public void executeScheduledTask() {

		TimerUtils timerUtils = new TimerUtils();
		timerUtils.setInitTime();
		LocalDateTime ultimaEjecucion = getUltimaEjecucion();
		LocalizaRealizadas localizaRealizadas = createLocalizaRealizadasRequest(ultimaEjecucion);
		Localiza request = createLocalizaRequest();
		try {
			
			List<String> identificadoresConsultaRealizada = processReintentosConsultaRealizada();
			List<String> identificadoresTratadosPeticionAcceso = processReintentosPeticionAcceso();
			List<String> identificadoresTratados = new ArrayList<>(identificadoresTratadosPeticionAcceso);
			identificadoresTratados.addAll(identificadoresConsultaRealizada);
			
			ResponseDehuData<RespuestaLocalizaRealizadas> responseLocalizaRealizadas = service.localizaRealizadas(localizaRealizadas,
					propertiesUtil.getProperty("service.environment"));

			DehuRespuestaLocaliza dehuRespuestaLocalizaRealizadas = null;
			
			if (!Objects.equals(responseLocalizaRealizadas.getCommonServiceData().getCode(), RESPONSE_CODE_SUCCESS)) {
			
				dehuRespuestaLocalizaService.createErrorCase(responseLocalizaRealizadas);
				LOGGER.error("Código de respuesta: " + responseLocalizaRealizadas.getCommonServiceData().getCode());
			} else {
				
				dehuRespuestaLocalizaRealizadas = dehuRespuestaLocalizaService.createRealizadas(responseLocalizaRealizadas);				
			}

			ResponseDehuData<RespuestaLocaliza> responseLocaliza = service.localiza(request,
					propertiesUtil.getProperty("service.environment"));
			
			if (!Objects.equals(responseLocaliza.getCommonServiceData().getCode(), RESPONSE_CODE_SUCCESS)) {
				dehuRespuestaLocalizaService.createErrorCase(responseLocaliza);
				timerUtils.setEndTime();
				dehuMailUtils.sendLocalizaErrorMail(timerUtils);
				LOGGER.error("Código de respuesta: " + responseLocaliza.getCommonServiceData().getCode());
				cmisService.setCurrentSession(null);
				return;
			}

			DehuRespuestaLocaliza dehuRespuestaLocaliza = dehuRespuestaLocalizaService.create(responseLocaliza);
			
			processEnvios(responseLocaliza, dehuRespuestaLocaliza, responseLocalizaRealizadas, dehuRespuestaLocalizaRealizadas, identificadoresTratados);
			timerUtils.setEndTime();
			dehuMailUtils.sendResumeMail(timerUtils);
			dehuStatsService.resetStats();
			updateUltimaEjecucion();

		} catch (Exception e) {
			LOGGER.error("Error inesperado al realizar la petición Localiza.", e);
		}
		cmisService.setCurrentSession(null);
	}

    private Localiza createLocalizaRequest() {

    	Localiza localizaRequest = new Localiza();
        localizaRequest.setNifTitular(propertiesUtil.getProperty("dehu.data.titular.nif"));
        localizaRequest.setNifDestinatario(propertiesUtil.getProperty("dehu.data.titular.nif"));
        return localizaRequest;
    }
    
    private LocalizaRealizadas createLocalizaRealizadasRequest(LocalDateTime ultimaEjecucion) {
        
    	LocalizaRealizadas localizaRealizadasRequest = new LocalizaRealizadas();
        localizaRealizadasRequest.setNifTitular(propertiesUtil.getProperty("dehu.data.titular.nif"));
        localizaRealizadasRequest.setNifDestinatario(propertiesUtil.getProperty("dehu.data.titular.nif"));
        if(ultimaEjecucion != null) {
        	localizaRealizadasRequest.setFechaDesde(ultimaEjecucion);	
        }
        return localizaRealizadasRequest;
    }

	private void processEnvios(ResponseDehuData<RespuestaLocaliza> responseLocaliza,
			DehuRespuestaLocaliza dehuRespuestaLocaliza,
			ResponseDehuData<RespuestaLocalizaRealizadas> responseLocalizaRealizadas,
			DehuRespuestaLocaliza dehuRespuestaRealizadas,
			List<String> identificadores) {

		TimerUtils timerUtils = new TimerUtils();
		if(responseLocalizaRealizadas != null && responseLocalizaRealizadas.getSpecificStateData() != null) {			
			processEnviosComparecidosPorOtrasPersonas(responseLocalizaRealizadas, dehuRespuestaRealizadas, identificadores, timerUtils);	
		}

		if (responseLocaliza.getSpecificStateData().getEnvios() != null && !responseLocaliza.getSpecificStateData().getEnvios().getItem().isEmpty()) {
		
			List<Envio> envios = responseLocaliza.getSpecificStateData().getEnvios().getItem();
			for (Envio envio : envios) {
				
				if (identificadores.stream().anyMatch(current -> current.equals(envio.getIdentificador()))) {
					
					LOGGER.info("Notificación ya tratada en el reintento. ID: '{}'.", envio.getIdentificador());
				}else {
				
					LOGGER.info("Inicio del procesamiento de notificación. ID: '{}'.", envio.getIdentificador());
					timerUtils.setInitTime();
					try {
						XemDocum xemDocum = dehuPeticionAccesoService.processPeticionAcceso(envio, dehuRespuestaLocaliza);
						timerUtils.setEndTime();
						LOGGER.info("Finalización de la lectura de notificación. ID: '{}'. Duración: {} segundos.",
								envio.getIdentificador(), timerUtils.getDurationInSeconds());
						dehuStatsService.addSuccessfullNotification(new SuccessfullNotificationForEmail(envio.getTipoEnvio(),
								envio.getIdentificador(), xemDocum.getDocum()));
					} catch (Exception e) {
						LOGGER.error(
								"Error inesperado al realizar la petición de acceso con ID :" + envio.getIdentificador() + ".",
								e);
//						updateErrorStats(envio, e.toString());
				        DehuRespuestaPeticionAccesoReintentos dehuRespuestaPeticionAccesoReintentos = new DehuRespuestaPeticionAccesoReintentos();
				        dehuRespuestaPeticionAccesoReintentos.setIdentificador(envio.getIdentificador());
				        dehuRespuestaPeticionAccesoReintentos.setTipo(DehuRespuestaPeticionAcceso.TipoRespuestaPeticionAcceso.peticionAcceso.name());
				        dehuRespuestaPeticionAccesoReintentos.setDehuRespuestaLocalizaId(dehuRespuestaLocaliza);
				        dehuRespuestaPeticionAccesoReintentos.setCodigoOrigen(envio.getCodigoOrigen());
						dehuRespuestaPeticionAccesoReintentos.setConcepto(ReplaceUtils.normalizarComillas(envio.getConcepto()));
						dehuRespuestaPeticionAccesoReintentos.setDescripcion(ReplaceUtils.normalizarComillas(envio.getDescripcion()));
						dehuRespuestaPeticionAccesoReintentos.setCodigoOrganismoEmisor(envio.getOrganismoEmisor().getCodigoOrganismo());
						dehuRespuestaPeticionAccesoReintentos.setNombreOrganismoEmisor(envio.getOrganismoEmisor().getNombreOrganismo());
						dehuRespuestaPeticionAccesoReintentos.setNifOrganismoEmisor(envio.getOrganismoEmisor().getNifOrganismo());
						dehuRespuestaPeticionAccesoReintentos.setCodigoOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getCodigoOrganismo());
						dehuRespuestaPeticionAccesoReintentos.setNombreOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getNombreOrganismo());
						dehuRespuestaPeticionAccesoReintentos.setNifOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getNifOrganismo());
						dehuRespuestaPeticionAccesoReintentos.setFechaPuestaDisposicion(envio.getFechaPuestaDisposicion());
						dehuRespuestaPeticionAccesoReintentos.setTipoDeEnvio(envio.getTipoEnvio().name());
						dehuRespuestaPeticionAccesoReintentos.setNifTitular(envio.getTitular().getNifTitular());
						dehuRespuestaPeticionAccesoReintentos.setNombreTitular(envio.getTitular().getNombreTitular());
						dehuRespuestaPeticionAccesoReintentos.setVinculo(envio.getVinculo().name());
						dehuRespuestaPeticionAccesoReintentosService.save(dehuRespuestaPeticionAccesoReintentos);
					}
				}
			}
		} else {
		
			LOGGER.info("No hay envios disponibles en la petición localiza.");
		}
	}
	
	private List<String> processReintentosPeticionAcceso() {
		List<String> identificadores = new ArrayList<>();
		TimerUtils timerUtils = new TimerUtils();
		List<DehuRespuestaPeticionAccesoReintentos> reintentos = dehuRespuestaPeticionAccesoReintentosService.findAllTipoPeticionAcceso();

		if (CollectionUtils.isEmpty(reintentos)) {
		
			LOGGER.info("No hay reintentos de peticiones de acceso pendientes.");
		} else {
			
			for (DehuRespuestaPeticionAccesoReintentos reintento : reintentos) {

				Integer numReintentosActual = reintento.getNumReintentos();
				// Solo se reintenta hasta el maximo
				if (numReintentosActual<=numReintentosMax) {

					timerUtils.setInitTime();
					com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Envio envio = new com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Envio();
					envio.setIdentificador(reintento.getIdentificador());

					try {
						envio.setTipoEnvio(reintento.getTipoDeEnvio()!=null?(TipoEnvioEnum.COMUNICACION.toString().equals(reintento.getTipoDeEnvio())?TipoEnvioEnum.COMUNICACION:TipoEnvioEnum.NOTIFICACION):null);
						envio.setCodigoOrigen(reintento.getCodigoOrigen());
						envio.setConcepto(reintento.getConcepto());
						envio.setDescripcion(reintento.getDescripcion());
						com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Organismo organismoEmisor = new com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Organismo();
						organismoEmisor.setCodigoOrganismo(reintento.getCodigoOrganismoEmisor());
						organismoEmisor.setNombreOrganismo(reintento.getNombreOrganismoEmisor());
						organismoEmisor.setNifOrganismo(reintento.getNifOrganismoEmisor());
						envio.setOrganismoEmisor(organismoEmisor);
						com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Organismo organismoEmisorRaiz = new com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Organismo();
						organismoEmisorRaiz.setCodigoOrganismo(reintento.getCodigoOrganismoEmisorRaiz());
						organismoEmisorRaiz.setNombreOrganismo(reintento.getNombreOrganismoEmisorRaiz());
						organismoEmisorRaiz.setNifOrganismo(reintento.getNifOrganismoEmisorRaiz());
						envio.setOrganismoEmisorRaiz(organismoEmisorRaiz);
						envio.setFechaPuestaDisposicion(reintento.getFechaPuestaDisposicion());
						TipoEnvioEnum tipoEnvio= null;
						if (reintento.getTipoDeEnvio()!=null) {
							if (TipoEnvioEnum.NOTIFICACION.name().equals(reintento.getTipoDeEnvio())) {
								tipoEnvio = TipoEnvioEnum.NOTIFICACION;
							}else{
								tipoEnvio = TipoEnvioEnum.COMUNICACION;
							}
						}
						envio.setTipoEnvio(tipoEnvio);
						com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Persona titular = new com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Persona();
						titular.setNifTitular(reintento.getNifTitular());
						titular.setNombreTitular(reintento.getNombreTitular());
						envio.setTitular(titular);
						VinculoEnum vinculo = null;
						if (reintento.getVinculo()!=null) {
							if (VinculoEnum.APODERADO.toString().equals(reintento.getVinculo())) {
								vinculo = VinculoEnum.APODERADO; 
							}else if (VinculoEnum.DESTINATARIO.toString().equals(reintento.getVinculo())) {
								vinculo = VinculoEnum.DESTINATARIO;
							}else {
								vinculo = VinculoEnum.TITULAR;
							}
						}
						envio.setVinculo(vinculo);
						
						XemDocum xemDocum = dehuPeticionAccesoService.processPeticionAcceso(envio, reintento.getDehuRespuestaLocalizaId());
						timerUtils.setEndTime();
						LOGGER.info("Finalización de la lectura de notificación en el reintento. ID: '{}'. Duración: {} segundos.",
								envio.getIdentificador(), timerUtils.getDurationInSeconds());
						dehuStatsService.addSuccessfullNotification(new SuccessfullNotificationForEmail(envio.getTipoEnvio(),
								envio.getIdentificador(), xemDocum.getDocum()));
						identificadores.add(reintento.getIdentificador());
						dehuRespuestaPeticionAccesoReintentosService.deleteByIdentificador(reintento.getIdentificador());
					} catch (Exception e) {
						LOGGER.info("Ha ocurrido un error 4210 en el processPeticionAcceso: "+StringUtils.contains(e.getMessage(), "4210 "));						
						if (StringUtils.contains(e.getMessage(), "4209 ") || StringUtils.contains(e.getMessage(), "4210 ")) {
							LOGGER.info("Se reintenta tras el error: "+e.getMessage());
							reintento.setTipo(DehuRespuestaPeticionAcceso.TipoRespuestaPeticionAcceso.consultaRealizadas.name());
							processConsultaRealizadaUnitaria(identificadores, timerUtils, reintento);
						} else {
							LOGGER.error("Error inesperado al realizar la petición de acceso en el reintento con ID :" + envio.getIdentificador() + ".",e);
							// Solo se envía el mail 1 vez
							if (numReintentosActual==numReintentosMax) {
								updateErrorStats(envio, e.toString());
							}
							dehuRespuestaPeticionAccesoReintentosService.updateNumReintentos(reintento);
							identificadores.add(reintento.getIdentificador());
						}
					}

				}else {

					LOGGER.info("Se ha superado el numero de reintentos para el identificador: '{}'.", reintento.getIdentificador());
				}
			}
		
		}
		
		return identificadores;
	}

	private void processEnviosComparecidosPorOtrasPersonas(
			ResponseDehuData<RespuestaLocalizaRealizadas> responseLocalizaRealizadas,
			DehuRespuestaLocaliza dehuRespuestaRealizadas, List<String> identificadores, TimerUtils timerUtils) {

		if (responseLocalizaRealizadas.getSpecificStateData().getEnvios() != null
				&& !responseLocalizaRealizadas.getSpecificStateData().getEnvios().getItem().isEmpty()) {
			List<com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Envio> enviosRealizadas = responseLocalizaRealizadas
					.getSpecificStateData().getEnvios().getItem();

			for (com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Envio envio : enviosRealizadas) {
				
				if (identificadores.stream().anyMatch(current -> current.equals(envio.getIdentificador()))) {
					
					LOGGER.info("Notificación ya tratada en el reintento. ID: '{}'.", envio.getIdentificador());
				}else {

					// Sólamente tratamos las peticiones que fueron comparecidas por alguien
					// distinto al Concello de Vigo
					if (envio.getReceptor() != null && envio.getReceptor() != null && !propertiesUtil
							.getProperty("dehu.data.titular.nif").equalsIgnoreCase(envio.getReceptor().getNifReceptor())) {
	
						if (dehuRespuestaPeticionAccesoService.existsRespuestaPeticionAccesoOk(envio.getIdentificador())) {
	
							LOGGER.info("La notificación con ID '{}' ya había sido descargada con éxito.",
									envio.getIdentificador());
						} else {
	
							LOGGER.info("Inicio del procesamiento de notificación. ID: '{}'.  Comparecida por: {}",
									envio.getIdentificador(), envio.getReceptor().getNifReceptor());
							timerUtils.setInitTime();
							try {
								XemDocum xemDocum = dehuPeticionAccesoService.processConsultaRealizadas(envio,
										dehuRespuestaRealizadas);
									timerUtils.setEndTime();
									LOGGER.info("Finalización de la lectura de notificación. ID: '{}'. Duración: {} segundos.",
											envio.getIdentificador(), timerUtils.getDurationInSeconds());
									dehuStatsService.addSuccessfullNotification(new SuccessfullNotificationForEmail(
											envio.getTipoEnvio(), envio.getIdentificador(), xemDocum.getDocum()));
							} catch (Exception e) {
								LOGGER.error(
										"Error inesperado al realizar la consulta de la notificación realizada con ID :"
												+ envio.getIdentificador() + ".",
										e);
//								updateErrorStats(envio, e.toString());
						        DehuRespuestaPeticionAccesoReintentos dehuRespuestaPeticionAccesoReintentos = new DehuRespuestaPeticionAccesoReintentos();
						        dehuRespuestaPeticionAccesoReintentos.setIdentificador(envio.getIdentificador());
						        dehuRespuestaPeticionAccesoReintentos.setTipo(DehuRespuestaPeticionAcceso.TipoRespuestaPeticionAcceso.consultaRealizadas.name());
						        dehuRespuestaPeticionAccesoReintentos.setDehuRespuestaLocalizaId(dehuRespuestaRealizadas);
						        dehuRespuestaPeticionAccesoReintentos.setCodigoOrigen(new BigInteger(envio.getCodigoOrigen()));
								dehuRespuestaPeticionAccesoReintentos.setConcepto(ReplaceUtils.normalizarComillas(envio.getConcepto()));
								dehuRespuestaPeticionAccesoReintentos.setDescripcion(ReplaceUtils.normalizarComillas(envio.getDescripcion()));
								dehuRespuestaPeticionAccesoReintentos.setCodigoOrganismoEmisor(envio.getOrganismoEmisor().getCodigoOrganismo());
								dehuRespuestaPeticionAccesoReintentos.setNombreOrganismoEmisor(envio.getOrganismoEmisor().getNombreOrganismo());
								dehuRespuestaPeticionAccesoReintentos.setNifOrganismoEmisor(envio.getOrganismoEmisor().getNifOrganismo());
								dehuRespuestaPeticionAccesoReintentos.setCodigoOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getCodigoOrganismo());
								dehuRespuestaPeticionAccesoReintentos.setNombreOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getNombreOrganismo());
								dehuRespuestaPeticionAccesoReintentos.setNifOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getNifOrganismo());
								dehuRespuestaPeticionAccesoReintentos.setFechaPuestaDisposicion(envio.getFechaPuestaDisposicion());
								dehuRespuestaPeticionAccesoReintentos.setTipoDeEnvio(envio.getTipoEnvio().name());
								dehuRespuestaPeticionAccesoReintentos.setNifTitular(envio.getTitular().getNifTitular());
								dehuRespuestaPeticionAccesoReintentos.setNombreTitular(envio.getTitular().getNombreTitular());
								dehuRespuestaPeticionAccesoReintentos.setVinculo(envio.getVinculo().name());
								dehuRespuestaPeticionAccesoReintentosService.save(dehuRespuestaPeticionAccesoReintentos);
							}
						}
					}
				}
			}
		}
	}
	
	private List<String> processReintentosConsultaRealizada() {
		List<String> identificadores = new ArrayList<>();
		TimerUtils timerUtils = new TimerUtils();
		List<DehuRespuestaPeticionAccesoReintentos> reintentos = dehuRespuestaPeticionAccesoReintentosService.findAllTipoConsultaRealizadas();
		
		if (CollectionUtils.isEmpty(reintentos)) {
		
			LOGGER.info("No hay reintentos de consultas realizadas pendientes.");
		} else {
			
			for (DehuRespuestaPeticionAccesoReintentos reintento : reintentos) {
				Integer numReintentosActual = reintento.getNumReintentos();
				// Solo se reintenta hasta el maximo
				if (numReintentosActual<=numReintentosMax) {
					processConsultaRealizadaUnitaria(identificadores, timerUtils, reintento);
				}else {
					LOGGER.info("Se ha superado el numero de reintentos para el identificador: '{}'.", reintento.getIdentificador());
				}
			}
		
		}
		
		return identificadores;
	}

	private void processConsultaRealizadaUnitaria(List<String> identificadores,
			TimerUtils timerUtils, DehuRespuestaPeticionAccesoReintentos reintento) {
		timerUtils.setInitTime();
		com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Envio envio = new com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Envio();
		envio.setIdentificador(reintento.getIdentificador());
		envio.setCodigoOrigen(reintento.getCodigoOrigen().toString());
			
		try {
			envio.setTipoEnvio(reintento.getTipoDeEnvio()!=null?(TipoEnvioEnum.COMUNICACION.toString().equals(reintento.getTipoDeEnvio())?TipoEnvioEnum.COMUNICACION:TipoEnvioEnum.NOTIFICACION):null);
			envio.setConcepto(reintento.getConcepto());
			envio.setDescripcion(reintento.getDescripcion());
			com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Organismo organismoEmisor = new com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Organismo();
			organismoEmisor.setCodigoOrganismo(reintento.getCodigoOrganismoEmisor());
			organismoEmisor.setNombreOrganismo(reintento.getNombreOrganismoEmisor());
			organismoEmisor.setNifOrganismo(reintento.getNifOrganismoEmisor());
			envio.setOrganismoEmisor(organismoEmisor);
			com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Organismo organismoEmisorRaiz = new com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Organismo();
			organismoEmisorRaiz.setCodigoOrganismo(reintento.getCodigoOrganismoEmisorRaiz());
			organismoEmisorRaiz.setNombreOrganismo(reintento.getNombreOrganismoEmisorRaiz());
			organismoEmisorRaiz.setNifOrganismo(reintento.getNifOrganismoEmisorRaiz());
			envio.setOrganismoEmisorRaiz(organismoEmisorRaiz);
			envio.setFechaPuestaDisposicion(reintento.getFechaPuestaDisposicion());
			TipoEnvioEnum tipoEnvio= null;
			if (reintento.getTipoDeEnvio()!=null) {
				if (TipoEnvioEnum.NOTIFICACION.name().equals(reintento.getTipoDeEnvio())) {
					tipoEnvio = TipoEnvioEnum.NOTIFICACION;
				}else{
					tipoEnvio = TipoEnvioEnum.COMUNICACION;
				}
			}
			envio.setTipoEnvio(tipoEnvio);
			com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Persona titular = new com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Persona();
			titular.setNifTitular(reintento.getNifTitular());
			titular.setNombreTitular(reintento.getNombreTitular());
			envio.setTitular(titular);
			VinculoEnum vinculo = null;
			if (reintento.getVinculo()!=null) {
				if (VinculoEnum.APODERADO.toString().equals(reintento.getVinculo())) {
					vinculo = VinculoEnum.APODERADO;
				}else if (VinculoEnum.DESTINATARIO.toString().equals(reintento.getVinculo())) {
					vinculo = VinculoEnum.DESTINATARIO;
				}else {
					vinculo = VinculoEnum.TITULAR;
				}
			}
			envio.setVinculo(vinculo);

			XemDocum xemDocum = dehuPeticionAccesoService.processConsultaRealizadas(envio, reintento.getDehuRespuestaLocalizaId());
			timerUtils.setEndTime();
			LOGGER.info("Finalización de la lectura de notificación en el reintento. ID: '{}'. Duración: {} segundos.",
					envio.getIdentificador(), timerUtils.getDurationInSeconds());
			dehuStatsService.addSuccessfullNotification(new SuccessfullNotificationForEmail(
					envio.getTipoEnvio(), envio.getIdentificador(), xemDocum.getDocum()));
			identificadores.add(reintento.getIdentificador());
			dehuRespuestaPeticionAccesoReintentosService.deleteByIdentificador(reintento.getIdentificador());
		} catch (Exception e) {
			LOGGER.error(
					"Error inesperado al realizar la consulta de la notificación en el reintento realizada con ID :"
							+ envio.getIdentificador() + ".",
					e);
			Integer numReintentosActual = reintento.getNumReintentos();
			// Solo se envía el mail 1 vez
			if (numReintentosActual==numReintentosMax) {
				updateErrorStats(envio, e.toString());
			}
	        dehuRespuestaPeticionAccesoReintentosService.updateNumReintentos(reintento);
			identificadores.add(reintento.getIdentificador());
		}
	}
    
    private void updateErrorStats(Envio envio, String errorMessage) {
        if (envio.getTipoEnvio() == TipoEnvioEnum.COMUNICACION)
            dehuStatsService.addFailedCommunications(envio.getIdentificador(), errorMessage);
        else dehuStatsService.addFailedNotifications(envio.getIdentificador(), errorMessage);
    }
    
    private void updateErrorStats(com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Envio envio, String errorMessage) {
        if (envio.getTipoEnvio() == TipoEnvioEnum.COMUNICACION)
            dehuStatsService.addFailedCommunications(envio.getIdentificador(), errorMessage);
        else dehuStatsService.addFailedNotifications(envio.getIdentificador(), errorMessage);
    }
    
    private LocalDateTime getUltimaEjecucion() {
    	
    	Iterator<DehuUltimaEjecucion> iterator = dehuUltimaEjecucionRepository.findAll().iterator();
    	if(iterator.hasNext()) {
    		return dehuUltimaEjecucionRepository.findAll().iterator().next().getUltimaEjecucion();	
    	}
    	return null;
    }
    
    private void updateUltimaEjecucion() {
    	
    	if(dehuStatsService.getFailedCommunications().size() == 0 && dehuStatsService.getFailedNotifications().size() == 0) {
    		dehuUltimaEjecucionRepository.setUltimaEjecucion(LocalDateTime.now());	
    	}
    }
    
}

