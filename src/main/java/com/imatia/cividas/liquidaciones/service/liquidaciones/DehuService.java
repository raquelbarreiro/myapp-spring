package com.imatia.cividas.liquidaciones.service.liquidaciones;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;

import javax.annotation.PostConstruct;
import javax.xml.bind.JAXBElement;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;
import javax.xml.transform.TransformerException;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.client.core.WebServiceMessageCallback;
import org.springframework.ws.client.core.WebServiceMessageExtractor;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.mime.Attachment;
import org.springframework.ws.soap.SoapVersion;
import org.springframework.ws.soap.client.SoapFaultClientException;
import org.springframework.ws.soap.saaj.SaajSoapMessage;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.support.MarshallingUtils;
import org.springframework.ws.transport.http.HttpUrlConnectionMessageSender;

import com.imatia.cividas.liquidaciones.service.utils.SOAPMessageFactoryNotVerifyHeaderImpl;
import com.imatia.cividas.registro.lema.common.response.CommonServiceData;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.consultaacusepdf.ConsultaAcusePdf;
import com.imatia.cividas.registro.lema.wsdl.consultaanexos.ConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.ConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.RespuestaConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.localiza.Localiza;
import com.imatia.cividas.registro.lema.wsdl.localizarealizadas.LocalizaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.localizarealizadas.RespuestaLocalizaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.peticionacceso.PeticionAcceso;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaacusepdf.RespuestaConsultaAcusePdf;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaanexos.RespuestaConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.RespuestaLocaliza;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;

/**
 * 
 * SERVICE: THIS SERVICE INCLUDE CALL TO REA SERVICE
 *
 */

public class DehuService extends WebServiceGatewaySupport {

	private Logger log = LoggerFactory.getLogger(DehuService.class);
	private final static String PRE_DOMAIN_REA = "https://se-gd-dehuws.redsara.es";
	private final static String PRO_DOMAIN_REA = "https://gd-dehuws.redsara.es";
	private final static String DEHU_SERVICE_PATH = "/ws/v2/lema";
	private final static String REALIZADAS_SERVICE_PATH = "/ws/v1/realizadas";
	
	@Value("${dehu.service.readTimeoutMinutes:5}")
	private int readTimeoutMinutes;  
	
	private SaajSoapMessageFactory messageFactoryConsultaRealizadas;
	private SaajSoapMessageFactory messageFactory;
	
	public DehuService() throws SOAPException {
	
		messageFactoryConsultaRealizadas = new SaajSoapMessageFactory( MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL));
		messageFactory = new SaajSoapMessageFactory(new SOAPMessageFactoryNotVerifyHeaderImpl());
		messageFactory.setSoapVersion(SoapVersion.SOAP_11);
	}
	

	public ResponseDehuData<RespuestaLocaliza> localiza(Localiza localiza, String env) {
		ResponseDehuData<RespuestaLocaliza> wrapperResponse = new ResponseDehuData<>();
		try {
			String urlService = buildDehuUrl(env);
			getWebServiceTemplate().setMessageFactory(messageFactory);
			@SuppressWarnings("unchecked")
			JAXBElement<RespuestaLocaliza> response = (JAXBElement<RespuestaLocaliza>) getWebServiceTemplate()
					.marshalSendAndReceive(urlService, localiza);
			wrapperResponse.setSpecificStateData(response.getValue());
		} catch (Exception e) {
			wrapperResponse.setCommonServiceData(fillCommonError(e));
		}
		return wrapperResponse;
	}
	
	public ResponseDehuData<RespuestaLocalizaRealizadas> localizaRealizadas(LocalizaRealizadas localizaRealizadas, String env) {
		ResponseDehuData<RespuestaLocalizaRealizadas> wrapperResponse = new ResponseDehuData<>();
		try {
			String urlService = buildRealizadasUrl(env);
			getWebServiceTemplate().setMessageFactory(messageFactory);
			@SuppressWarnings("unchecked")
			JAXBElement<RespuestaLocalizaRealizadas> response = (JAXBElement<RespuestaLocalizaRealizadas>) getWebServiceTemplate()
					.marshalSendAndReceive(urlService, localizaRealizadas);
			wrapperResponse.setSpecificStateData(response.getValue());
		} catch (Exception e) {
			wrapperResponse.setCommonServiceData(fillCommonError(e));
		}
		return wrapperResponse;
	}
	
	public ResponseDehuData<RespuestaConsultaRealizadas> consultaRealizadas(ConsultaRealizadas consultaRealizadas, String env) {
		ResponseDehuData<RespuestaConsultaRealizadas> wrapperResponse = new ResponseDehuData<>();
		try {
			String urlService = buildRealizadasUrl(env);
			
			
			WebServiceTemplate wst = getWebServiceTemplate();
			wst.setMessageFactory(messageFactoryConsultaRealizadas);
			RespuestaConsultaRealizadas respuestaConsultaRealizadas = wst.sendAndReceive(urlService, new WebServiceMessageCallback() {

				public void doWithMessage(WebServiceMessage request) throws IOException, TransformerException {
					
					MarshallingUtils.marshal(getMarshaller(), consultaRealizadas, request);
				}
			}, new WebServiceMessageExtractor<RespuestaConsultaRealizadas>() {

				public RespuestaConsultaRealizadas extractData(WebServiceMessage response) throws IOException {
			
					return extractConsultaRealizadasFromResponse(response);
				}
			});

			
			wrapperResponse.setSpecificStateData(respuestaConsultaRealizadas);
		} catch (Exception e) {
			wrapperResponse.setCommonServiceData(fillCommonError(e));
		}
		return wrapperResponse;
	}

	public ResponseDehuData<RespuestaPeticionAcceso> peticionAcceso(PeticionAcceso peticionAcceso, String env) {
		ResponseDehuData<RespuestaPeticionAcceso> wrapperResponse = new ResponseDehuData<RespuestaPeticionAcceso>();
		try {
			String urlService = buildDehuUrl(env);
			
			WebServiceTemplate wst = getWebServiceTemplate();
			wst.setMessageFactory(messageFactory);
			
			RespuestaPeticionAcceso respuestaPeticionAcceso = wst.sendAndReceive(urlService, new WebServiceMessageCallback() {

				public void doWithMessage(WebServiceMessage request) throws IOException, TransformerException {
					
					MarshallingUtils.marshal(getMarshaller(), peticionAcceso, request);
				}
			}, new WebServiceMessageExtractor<RespuestaPeticionAcceso>() {

				public RespuestaPeticionAcceso extractData(WebServiceMessage response) throws IOException {
			
					return extractPeticionAccesoFromResponse(response);
				}
			});

			wrapperResponse.setSpecificStateData(respuestaPeticionAcceso);
		} catch (Exception e) {
			wrapperResponse.setCommonServiceData(fillCommonError(e));
		}
		return wrapperResponse;
	}

	public ResponseDehuData<RespuestaConsultaAnexos> consultaAnexos(ConsultaAnexos consultaAnexos, String env) {
		ResponseDehuData<RespuestaConsultaAnexos> wrapperResponse = new ResponseDehuData<RespuestaConsultaAnexos>();
		try {
			String urlService = buildDehuUrl(env);
			WebServiceTemplate wst = getWebServiceTemplate();
			wst.setMessageFactory(messageFactory);
			
			RespuestaConsultaAnexos respuestaConsultaAnexos = wst.sendAndReceive(urlService, new WebServiceMessageCallback() {

				public void doWithMessage(WebServiceMessage request) throws IOException, TransformerException {
					
					MarshallingUtils.marshal(getMarshaller(), consultaAnexos, request);
				}
			}, new WebServiceMessageExtractor<RespuestaConsultaAnexos>() {

				public RespuestaConsultaAnexos extractData(WebServiceMessage response) throws IOException {
			
					return extractConsultaAnexosFromResponse(response);
				}
			});
			wrapperResponse.setSpecificStateData(respuestaConsultaAnexos);
		} catch (Exception e) {
			wrapperResponse.setCommonServiceData(fillCommonError(e));
		}
		return wrapperResponse;
	}
	
	public ResponseDehuData<RespuestaConsultaAcusePdf> consultaAcusePdf(ConsultaAcusePdf consultaAcusePdf, String env) {
		ResponseDehuData<RespuestaConsultaAcusePdf> wrapperResponse = new ResponseDehuData<RespuestaConsultaAcusePdf>();
		try {
			String urlService = buildDehuUrl(env);
			WebServiceTemplate wst = getWebServiceTemplate();
			wst.setMessageFactory(messageFactory);
			
			RespuestaConsultaAcusePdf respuestaConsultaAcusePdf = wst.sendAndReceive(urlService, new WebServiceMessageCallback() {

				public void doWithMessage(WebServiceMessage request) throws IOException, TransformerException {
					
					MarshallingUtils.marshal(getMarshaller(), consultaAcusePdf, request);
				}
			}, new WebServiceMessageExtractor<RespuestaConsultaAcusePdf>() {

				public RespuestaConsultaAcusePdf extractData(WebServiceMessage response) throws IOException {
			
					return extractConsultaAcusePdfFromResponse(response);
				}
			});
			wrapperResponse.setSpecificStateData(respuestaConsultaAcusePdf);
		} catch (Exception e) {
			wrapperResponse.setCommonServiceData(fillCommonError(e));
		}
		return wrapperResponse;
	}

	private CommonServiceData fillCommonError(Exception e) {
		CommonServiceData commonReaData = new CommonServiceData();
		// Error en los datos de la petición
		if (e instanceof SoapFaultClientException) {
			commonReaData.setCode("406");
			commonReaData.setDescription(((SoapFaultClientException) e).getFaultStringOrReason());
		} else {
			log.error("Se ha producido un error inesperado invocando el servicio", e);
			commonReaData.setCode("500");
			commonReaData.setDescription(e.getMessage());
		}
		return commonReaData;
	}

	private String buildDehuUrl(String env) {
		if ("pro".equalsIgnoreCase(env)) {
			return PRO_DOMAIN_REA + DEHU_SERVICE_PATH;
		}
		return PRE_DOMAIN_REA + DEHU_SERVICE_PATH;
	}
	
	private String buildRealizadasUrl(String env) {
		if ("pro".equalsIgnoreCase(env)) {
			return PRO_DOMAIN_REA + REALIZADAS_SERVICE_PATH;
		}
		return PRE_DOMAIN_REA + REALIZADAS_SERVICE_PATH;
	}
	
	private RespuestaPeticionAcceso extractPeticionAccesoFromResponse(WebServiceMessage response)
			throws IOException {
		//Los anexos vienen como attachment (Soap with attachments) por lo que tenemos que obtenerlos del attachment y meterlos en el objeto
		@SuppressWarnings("unchecked")
		JAXBElement<RespuestaPeticionAcceso> respuesta = (JAXBElement<RespuestaPeticionAcceso>)MarshallingUtils.unmarshal(getUnmarshaller(), response);
		RespuestaPeticionAcceso respuestaPeticionAcceso = respuesta.getValue();
		
		Iterator<Attachment> attachments = ((SaajSoapMessage)response).getAttachments();
		while(attachments.hasNext()) {
			Attachment attachment = attachments.next();
			//Quitamos el prefijo cid:
			String documentId = respuestaPeticionAcceso.getDocumento().getContenido().getHref().substring(4);
			if(attachment.getContentId().contains(documentId)) {
				byte[] attachmentBytes = IOUtils.toByteArray(attachment.getInputStream());
				respuestaPeticionAcceso.getDocumento().getContenido().setValue(attachmentBytes);	
			} else {
				log.warn("Se ha encontrado el anexo con el contenidoId '" + attachment.getContentId() +"' que no se corresponde con el identificador del contenido del documento" );
			}
				
		}
		return respuestaPeticionAcceso;
	}
	
	private RespuestaConsultaAcusePdf extractConsultaAcusePdfFromResponse(WebServiceMessage response)
			throws IOException {
		//Los anexos vienen como attachment (Soap with attachments) por lo que tenemos que obtenerlos del attachment y meterlos en el objeto
		@SuppressWarnings("unchecked")
		JAXBElement<RespuestaConsultaAcusePdf> respuesta = (JAXBElement<RespuestaConsultaAcusePdf>)MarshallingUtils.unmarshal(getUnmarshaller(), response);
		RespuestaConsultaAcusePdf respuestaConsultaAcusePdf = respuesta.getValue();
		
		Iterator<Attachment> attachments = ((SaajSoapMessage)response).getAttachments();
		while(attachments.hasNext()) {
			Attachment attachment = attachments.next();
			//Quitamos el prefijo cid:
			String documentId = respuestaConsultaAcusePdf.getAcusePdf().getContenido().getHref().substring(4);
			if(attachment.getContentId().contains(documentId)) {
				byte[] attachmentBytes = IOUtils.toByteArray(attachment.getInputStream());
				respuestaConsultaAcusePdf.getAcusePdf().getContenido().setValue(attachmentBytes);	
			} else {
				log.warn("Se ha encontrado el anexo con el contenidoId '" + attachment.getContentId() +"' que no se corresponde con el identificador del contenido del documento" );
			}
				
		}
		return respuestaConsultaAcusePdf;
	}
	
	private RespuestaConsultaAnexos extractConsultaAnexosFromResponse(WebServiceMessage response)
			throws IOException {
		//Los anexos vienen como attachment (Soap with attachments) por lo que tenemos que obtenerlos del attachment y meterlos en el objeto
		@SuppressWarnings("unchecked")
		JAXBElement<RespuestaConsultaAnexos> respuesta = (JAXBElement<RespuestaConsultaAnexos>)MarshallingUtils.unmarshal(getUnmarshaller(), response);
		RespuestaConsultaAnexos respuestaConsultaAnexos = respuesta.getValue();
		
		Iterator<Attachment> attachments = ((SaajSoapMessage)response).getAttachments();
		while(attachments.hasNext()) {
			Attachment attachment = attachments.next();
			//Quitamos el prefijo cid:
			String documentId = respuestaConsultaAnexos.getDocumento().getContenido().getHref().substring(4);
			if(attachment.getContentId().contains(documentId)) {
				byte[] attachmentBytes = IOUtils.toByteArray(attachment.getInputStream());
				respuestaConsultaAnexos.getDocumento().getContenido().setValue(attachmentBytes);	
			} else {
				log.warn("Se ha encontrado el anexo con el contenidoId '" + attachment.getContentId() +"' que no se corresponde con el identificador del contenido del documento" );
			}
				
		}
		return respuestaConsultaAnexos;
	}
	
	private RespuestaConsultaRealizadas extractConsultaRealizadasFromResponse(WebServiceMessage response)
			throws IOException {
		//Los anexos vienen como attachment (Soap with attachments) por lo que tenemos que obtenerlos del attachment y meterlos en el objeto
		@SuppressWarnings("unchecked")
		JAXBElement<RespuestaConsultaRealizadas> respuesta = (JAXBElement<RespuestaConsultaRealizadas>)MarshallingUtils.unmarshal(getUnmarshaller(), response);
		RespuestaConsultaRealizadas respuestaPeticionAcceso = respuesta.getValue();
		
		Iterator<Attachment> attachments = ((SaajSoapMessage)response).getAttachments();
		while(attachments.hasNext()) {
			Attachment attachment = attachments.next();

			byte[] attachmentBytes = IOUtils.toByteArray(attachment.getInputStream());
			respuestaPeticionAcceso.getDocumento().getContenido().getContenido().setValue(attachmentBytes);	
		}
		return respuestaPeticionAcceso;
	}
	
	@PostConstruct
	public void postConstruct() {
		((HttpUrlConnectionMessageSender)getMessageSenders()[0]).setReadTimeout(Duration.ofMinutes(readTimeoutMinutes));
	}

}
