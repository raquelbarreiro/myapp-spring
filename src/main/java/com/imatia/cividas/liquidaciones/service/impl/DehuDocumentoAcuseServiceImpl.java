package com.imatia.cividas.liquidaciones.service.impl;

import java.util.Base64;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.imatia.cividas.liquidaciones.model.DehuDocumentoAcuse;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.liquidaciones.service.CmisService;
import com.imatia.cividas.liquidaciones.service.DehuDocumentoAcuseService;
import com.imatia.cividas.liquidaciones.service.liquidaciones.DehuService;
import com.imatia.cividas.liquidaciones.service.utils.PropertiesUtils;
import com.imatia.cividas.liquidaciones.service.utils.XemService;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.consultaacusepdf.ConsultaAcusePdf;
import com.imatia.cividas.registro.lema.wsdl.consultaacusepdf.IdentificadorAcusePdf;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaacusepdf.RespuestaConsultaAcusePdf;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.Opcion;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.Opciones;

@Service
public class DehuDocumentoAcuseServiceImpl implements DehuDocumentoAcuseService {

    private final String PDF_ACUSE_TYPE = "pdfAcuse";
    private final CmisService cmisService;
    private final XemService xemService;
    private final DehuService dehuService;
    private final PropertiesUtils propertiesUtil;
    private static final Logger LOGGER = LoggerFactory.getLogger(DehuDocumentoAcuseServiceImpl.class);

    @Autowired
	public DehuDocumentoAcuseServiceImpl(CmisService cmisService, XemService xemService, DehuService dehuService,
			PropertiesUtils propertiesUtil) {
        
    	this.cmisService = cmisService;
        this.xemService = xemService;
        this.dehuService = dehuService;
        this.propertiesUtil = propertiesUtil;
    }

	@Override
	public byte[] getAcuseDocument(Opciones opcionesRespuestaPeticionAcceso, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso) {

		byte[] result = null;

		if (opcionesRespuestaPeticionAcceso != null && opcionesRespuestaPeticionAcceso.getOpcion() != null) {
		
			for (Opcion opcion : opcionesRespuestaPeticionAcceso.getOpcion()) {
			
				if (PDF_ACUSE_TYPE.equalsIgnoreCase(opcion.getTipo())) {
				
					LOGGER.info("El acuse se ha recibido en las opción pdfAcuse");
					result = Base64.getDecoder().decode(opcion.getValue());
					break;
				}
			}
		}		

		if (result == null) {

			ConsultaAcusePdf consultaAcusePdf = new ConsultaAcusePdf();
			consultaAcusePdf.setIdentificador(dehuRespuestaPeticionAcceso.getIdentificador());
			IdentificadorAcusePdf identificadorAcusePdf = new IdentificadorAcusePdf();
			
			if(StringUtils.isNotEmpty(dehuRespuestaPeticionAcceso.getDocumento().getReferenciaPdfAcuse())) {
				
				identificadorAcusePdf.setReferencia(dehuRespuestaPeticionAcceso.getDocumento().getReferenciaPdfAcuse().getBytes());
				LOGGER.info("Se va a consultar el acuse por la referencia '" + dehuRespuestaPeticionAcceso.getDocumento().getReferenciaPdfAcuse() + "'");
			} else if(StringUtils.isNotEmpty(dehuRespuestaPeticionAcceso.getDocumento().getCsvResguardo())) {
				
				LOGGER.info("Se va a consultar el acuse por el csv resguardo '" + dehuRespuestaPeticionAcceso.getDocumento().getCsvResguardo() + "'");
				identificadorAcusePdf.setCsvResguardo(dehuRespuestaPeticionAcceso.getDocumento().getCsvResguardo());	
			} else {
				
				LOGGER.warn("No se ha podido descargar el acuse, ya que no viene informado ni el csv ni la referencia");
				return null;
			}
			
			consultaAcusePdf.setIdentificadorAcusePdf(identificadorAcusePdf);
			consultaAcusePdf.setCodigoOrigen(dehuRespuestaPeticionAcceso.getCodigoOrigen());
			consultaAcusePdf.setNifReceptor(propertiesUtil.getProperty("dehu.data.receptor.nif"));

			ResponseDehuData<RespuestaConsultaAcusePdf> respuesta = dehuService.consultaAcusePdf(consultaAcusePdf,
					propertiesUtil.getProperty("service.environment"));
			if ("200".equals(respuesta.getCommonServiceData().getCode())
					&& respuesta.getSpecificStateData().getAcusePdf() != null
					&& respuesta.getSpecificStateData().getAcusePdf().getContenido() != null
					&& respuesta.getSpecificStateData().getAcusePdf().getContenido().getValue() != null
					&& respuesta.getSpecificStateData().getAcusePdf().getContenido().getValue().length > 0) {
				result = respuesta.getSpecificStateData().getAcusePdf().getContenido().getValue();
			} else {
				ObjectMapper objectMapper = new ObjectMapper();
				try {
					LOGGER.warn("No se ha podido descargar el acuse, el servicio de consulta de acuse ha devuelto: "
							+ objectMapper.writeValueAsString(respuesta));
				} catch (JsonProcessingException e) {

					LOGGER.warn("No se ha podido descargar el acuse", e);
				}
			}
		}

		return result;
	}
	
	
	@Override
	public byte[] getAcuseDocumentRealizadas(com.imatia.cividas.registro.lema.wsdl.consultarealizadas.Opciones opcionesRespuestaRealizadas, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso) {
		
		byte[] result = null;

		if (opcionesRespuestaRealizadas != null && opcionesRespuestaRealizadas.getOpcion() != null) {
		
			for (com.imatia.cividas.registro.lema.wsdl.consultarealizadas.Opcion opcion : opcionesRespuestaRealizadas.getOpcion()) {
			
				if (PDF_ACUSE_TYPE.equalsIgnoreCase(opcion.getTipo())) {
				
					LOGGER.info("El acuse se ha recibido en las opción pdfAcuse");
					result = Base64.getDecoder().decode(opcion.getValue());
					break;
				}
			}
		}		

		if (result == null) {

			ConsultaAcusePdf consultaAcusePdf = new ConsultaAcusePdf();
			consultaAcusePdf.setIdentificador(dehuRespuestaPeticionAcceso.getIdentificador());
			IdentificadorAcusePdf identificadorAcusePdf = new IdentificadorAcusePdf();
			
			if(StringUtils.isNotEmpty(dehuRespuestaPeticionAcceso.getDocumento().getReferenciaPdfAcuse())) {
				
				identificadorAcusePdf.setReferencia(dehuRespuestaPeticionAcceso.getDocumento().getReferenciaPdfAcuse().getBytes());
				LOGGER.info("Se va a consultar el acuse por la referencia '" + dehuRespuestaPeticionAcceso.getDocumento().getReferenciaPdfAcuse() + "'");
			} else if(StringUtils.isNotEmpty(dehuRespuestaPeticionAcceso.getDocumento().getCsvResguardo())) {
				
				LOGGER.info("Se va a consultar el acuse por el csv resguardo '" + dehuRespuestaPeticionAcceso.getDocumento().getCsvResguardo() + "'");
				identificadorAcusePdf.setCsvResguardo(dehuRespuestaPeticionAcceso.getDocumento().getCsvResguardo());	
			} else {
				
				LOGGER.warn("No se ha podido descargar el acuse, ya que no viene informado ni el csv ni la referencia");
				return null;
			}
			
			consultaAcusePdf.setIdentificadorAcusePdf(identificadorAcusePdf);
			consultaAcusePdf.setCodigoOrigen(dehuRespuestaPeticionAcceso.getCodigoOrigen());
			consultaAcusePdf.setNifReceptor(propertiesUtil.getProperty("dehu.data.receptor.nif"));

			ResponseDehuData<RespuestaConsultaAcusePdf> respuesta = dehuService.consultaAcusePdf(consultaAcusePdf,
					propertiesUtil.getProperty("service.environment"));
			if ("200".equals(respuesta.getCommonServiceData().getCode())
					&& respuesta.getSpecificStateData().getAcusePdf() != null
					&& respuesta.getSpecificStateData().getAcusePdf().getContenido() != null
					&& respuesta.getSpecificStateData().getAcusePdf().getContenido().getValue() != null
					&& respuesta.getSpecificStateData().getAcusePdf().getContenido().getValue().length > 0) {
				result = respuesta.getSpecificStateData().getAcusePdf().getContenido().getValue();
			} else {
				ObjectMapper objectMapper = new ObjectMapper();
				try {
					LOGGER.warn("No se ha podido descargar el acuse, el servicio de consulta de acuse ha devuelto: "
							+ objectMapper.writeValueAsString(respuesta));
				} catch (JsonProcessingException e) {

					LOGGER.warn("No se ha podido descargar el acuse", e);
				}
			}
		}

		return result;
	}

    @Override
    public DehuDocumentoAcuse create(byte[] acuse, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {
        DehuDocumentoAcuse dehuDocumentoAcuse = new DehuDocumentoAcuse();
        dehuDocumentoAcuse.setId(UUID.randomUUID().toString());

        String acuseName = "acuse_" + dehuRespuestaPeticionAcceso.getIdentificador() + ".pdf";

        String idAlfresco = cmisService.createFile(acuseName, acuse);
        dehuDocumentoAcuse.setIdAlfresco(idAlfresco);
        notificationExtraData.getIdsAlfresco().add(idAlfresco);


        xemService.createXemTramitAndXemTxtByFile(acuseName, idAlfresco, notificationExtraData);
        notificationExtraData.incrementCurrentTramitNumber();

        return dehuDocumentoAcuse;
    }
}
