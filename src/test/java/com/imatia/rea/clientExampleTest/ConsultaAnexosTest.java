package com.imatia.rea.clientExampleTest;

import java.io.File;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.interfaces.IDehu;
import com.imatia.cividas.registro.lema.wsdl.common.EventoEnum;
import com.imatia.cividas.registro.lema.wsdl.common.TipoEnvioEnum;
import com.imatia.cividas.registro.lema.wsdl.common.VinculoEnum;
import com.imatia.cividas.registro.lema.wsdl.consultaanexos.ConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.localiza.Localiza;
import com.imatia.cividas.registro.lema.wsdl.peticionacceso.PeticionAcceso;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaanexos.RespuestaConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.RespuestaLocaliza;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.Opcion;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;

class ConsultaAnexosTest {

	private static final Logger LOGGER = LoggerFactory.getLogger(ConsultaAnexosTest.class);

	// Dirección Electrónica Habilitada Única (DEHú)
	private IDehu service;
	private final String CONCELLO_VIGO_NIF = "P3605700H";
	private final String CONCELLO_VIGO_NOMBRE = "Concello de Vigo";

	public ConsultaAnexosTest() {
		service = FeignHelper.buildService(IDehu.class, "http://localhost:11109/");
	}

	@Test
	@DisplayName("Anexos de CPF-100: Comparecer una notificación pendiente en calidad de titular")
	void testComparecerNotificacionPendienteTitular() {

		// Localiza titular P3605700H y tipo envio NOTIFICACION
		Localiza request = fillLocalizaNotificacionTitular();
		ResponseDehuData<RespuestaLocaliza> respuestaLocaliza = service.localiza(request);

		Assertions.assertEquals("200", respuestaLocaliza.getCommonServiceData().getCode());
		Assertions.assertTrue(respuestaLocaliza.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(VinculoEnum.TITULAR,
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getVinculo());
		Assertions.assertEquals(CONCELLO_VIGO_NIF,
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular());
		LOGGER.info(String.format("Localiza ha respondido con una lista de %s notificaciones para el titular %s-%s",
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().size(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNombreTitular()));

		PeticionAcceso peticionAcceso = new PeticionAcceso();
		peticionAcceso.setNifReceptor(respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular());
		peticionAcceso.setNombreReceptor(respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNombreTitular());
		peticionAcceso.setEvento(EventoEnum.ACEPTADA);
		fillPeticionAccesoWithRespuestaLocaliza(peticionAcceso, respuestaLocaliza.getSpecificStateData());

		tratamientoLlamadaNotificaciones(peticionAcceso, respuestaLocaliza);

	}

	@Test
	@DisplayName("Anexos de CPF-101: Comparecer una notificación pendiente en calidad de destinatario")
	void testComparecerNotificacionPendienteDestinatario() {

		// Localiza destinatario P3605700H y tipo envio NOTIFICACION
		Localiza request = fillLocalizaNotificacionDestinatario();
		ResponseDehuData<RespuestaLocaliza> respuestaLocaliza = service.localiza(request);

		Assertions.assertEquals("200", respuestaLocaliza.getCommonServiceData().getCode());
		Assertions.assertTrue(respuestaLocaliza.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(VinculoEnum.DESTINATARIO,
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getVinculo());
		LOGGER.info(String.format("Localiza ha respondido con una lista de %s notificaciones para el destinatario %s-%s",
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().size(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNombreTitular()));

		PeticionAcceso peticionAcceso = new PeticionAcceso();
		peticionAcceso.setNifReceptor(CONCELLO_VIGO_NIF);
		peticionAcceso.setNombreReceptor(CONCELLO_VIGO_NOMBRE);
		peticionAcceso.setEvento(EventoEnum.ACEPTADA);
		fillPeticionAccesoWithRespuestaLocaliza(peticionAcceso, respuestaLocaliza.getSpecificStateData());

		tratamientoLlamadaNotificaciones(peticionAcceso, respuestaLocaliza);
	}
	
	private void tratamientoLlamadaNotificaciones(PeticionAcceso peticionAcceso, ResponseDehuData<RespuestaLocaliza> respuestaLocaliza) {
		ResponseDehuData<RespuestaPeticionAcceso> respuestaPeticionAcceso = service.peticionAcceso(peticionAcceso);
		Assertions.assertEquals("200", respuestaPeticionAcceso.getCommonServiceData().getCode());
		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getFechaEvento());
		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento());
		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getNombre());
		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getCsvResguardo());
//		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getReferenciaDocumento());
//		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getReferenciaPdfAcuse());
		
		final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		int sizeOptions = 0;
		if (respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso()!=null) {
			sizeOptions = respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso().getOpcion().size();
		}
		LOGGER.info(String.format("PeticionAcceso ha respondido con una lista de %s Opciones para el titular %s-%s en el %s",
				sizeOptions,
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNombreTitular(),
				formatter.format(respuestaPeticionAcceso.getSpecificStateData().getFechaEvento())));
		LOGGER.info(String.format("PeticionAcceso ha respondido con el Documento %s con CSV=%s",
				respuestaPeticionAcceso.getSpecificStateData().getDocumento().getNombre(),
				respuestaPeticionAcceso.getSpecificStateData().getDocumento().getCsvResguardo()));
		
		if (respuestaPeticionAcceso.getSpecificStateData().getDocumento().getReferenciaDocumento()!=null) {
			try {
				String pathFile = "C:"+File.separator+"temp"+File.separator+"dhu_services"+File.separator+"peticionAcceso"+File.separator+respuestaPeticionAcceso.getSpecificStateData().getDocumento().getNombre();
				FileUtils.writeByteArrayToFile(new File(pathFile), respuestaPeticionAcceso.getSpecificStateData().getDocumento().getReferenciaDocumento());
				Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getCsvResguardo());
			}catch (Exception e) {
				LOGGER.error("Error guardando Documento de la respuesta: \n", e);
			}
		}

		// Recorremos las opciones de la respuesta
		if (respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso()!=null &&
			respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso().getOpcion()!=null &&
			respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso().getOpcion().size()>0) {
			for (Opcion currOpcion: respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso().getOpcion()) {
				if (StringUtils.equalsIgnoreCase(currOpcion.getTipo(), "pdfAcuse")) {
					try {
						String nameFileAcuse = FilenameUtils.getBaseName(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getNombre())+"__ACUSE";
						String extensionFileAcuse = FilenameUtils.getExtension(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getNombre());
						String pathFileAcuse = "C:"+File.separator+"temp"+File.separator+"dhu_services"+File.separator+"peticionAcceso"+File.separator+nameFileAcuse+"."+extensionFileAcuse;
						FileUtils.writeByteArrayToFile(new File(pathFileAcuse), Base64.getDecoder().decode(currOpcion.getValue().getBytes("UTF-8")));
					}catch (Exception e) {
						LOGGER.error("Error guardando Acuse recibido de la respuesta: \n", e);
					}
				}
			}
		}
		
		//metadatos privados de una notificacion:
		if (respuestaPeticionAcceso.getSpecificStateData().getDocumento()!=null &&
			StringUtils.isNotEmpty(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getMetadatos())) {
			LOGGER.info(String.format("El Documento de la notificacion viene con metadatos privados (Base 64)=%s ", respuestaPeticionAcceso.getSpecificStateData().getDocumento().getMetadatos()));
		}
		
		// anexos a la notificacion
		tratamientoLlamadaConsultarAnexos(respuestaLocaliza.getSpecificStateData(), respuestaPeticionAcceso.getSpecificStateData());
		
	}
	
	
	private void tratamientoLlamadaConsultarAnexos(RespuestaLocaliza respuestaLocaliza, RespuestaPeticionAcceso respuestaPeticionAcceso) {
		
		ConsultaAnexos consultaAnexos = new ConsultaAnexos();
		consultaAnexos.setNifReceptor(CONCELLO_VIGO_NIF);
		fillConsultaAnexosWithRespuestaPeticionAcceso(consultaAnexos, respuestaLocaliza, respuestaPeticionAcceso);
		
		ResponseDehuData<RespuestaConsultaAnexos> respuestaConsultaAnexos = 
				service.consultaAnexos(consultaAnexos);
		
		Assertions.assertEquals("200", respuestaConsultaAnexos.getCommonServiceData().getCode());

	}

	@Test
	@DisplayName("Anexos de CPF-102: Acceder una comunicación no leída en calidad de titular")
	void testAccederComunicacionNoLeidaTitular() {

		// Localiza titular P3605700H y tipo envio COMUNICACION
		Localiza request = fillLocalizaComunicacionTitular();
		ResponseDehuData<RespuestaLocaliza> respuestaLocaliza = service.localiza(request);

		Assertions.assertEquals("200", respuestaLocaliza.getCommonServiceData().getCode());
		Assertions.assertTrue(respuestaLocaliza.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(VinculoEnum.TITULAR,
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getVinculo());
		Assertions.assertEquals(CONCELLO_VIGO_NIF,
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular());
		LOGGER.info(String.format("Localiza ha respondido con una lista de %s comunicaciones para el titular %s-%s",
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().size(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNombreTitular()));

		PeticionAcceso peticionAcceso = new PeticionAcceso();
		peticionAcceso.setNifReceptor(respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular());
		peticionAcceso.setNombreReceptor(respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNombreTitular());
		peticionAcceso.setEvento(EventoEnum.ACEPTADA);
		fillPeticionAccesoWithRespuestaLocaliza(peticionAcceso, respuestaLocaliza.getSpecificStateData());

		tratamientoLlamadaComunicaciones(peticionAcceso, respuestaLocaliza);
	}

	@Test
	@DisplayName("Anexos de CPF-103: Acceder una comunicación no leída en calidad de destinatario")
	void testAccederComunicacionNoLeidaDestinatario() {
		// Localiza destinatario P3605700H y tipo envio NOTIFICACION
		Localiza request = fillLocalizaComunicacionDestinatario();
		ResponseDehuData<RespuestaLocaliza> respuestaLocaliza = service.localiza(request);

		Assertions.assertEquals("200", respuestaLocaliza.getCommonServiceData().getCode());
		Assertions.assertTrue(respuestaLocaliza.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(VinculoEnum.DESTINATARIO,
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getVinculo());
		LOGGER.info(String.format("Localiza ha respondido con una lista de %s comunicaciones para el destinatario %s-%s",
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().size(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNombreTitular()));

		PeticionAcceso peticionAcceso = new PeticionAcceso();
		peticionAcceso.setNifReceptor(CONCELLO_VIGO_NIF);
		peticionAcceso.setNombreReceptor(CONCELLO_VIGO_NOMBRE);
		peticionAcceso.setEvento(EventoEnum.ACEPTADA);
		fillPeticionAccesoWithRespuestaLocaliza(peticionAcceso, respuestaLocaliza.getSpecificStateData());

		tratamientoLlamadaComunicaciones(peticionAcceso, respuestaLocaliza);
		
	}
	
	private void tratamientoLlamadaComunicaciones(PeticionAcceso peticionAcceso, ResponseDehuData<RespuestaLocaliza> respuestaLocaliza) {
		ResponseDehuData<RespuestaPeticionAcceso> respuestaPeticionAcceso = service.peticionAcceso(peticionAcceso);
		Assertions.assertEquals("200", respuestaPeticionAcceso.getCommonServiceData().getCode());
		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getFechaEvento());
		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento());
		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getNombre());
		Assertions.assertNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getCsvResguardo());
		Assertions.assertNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getReferenciaPdfAcuse());
//		Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getReferenciaDocumento());
		
		final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		int sizeOptions = 0;
		if (respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso()!=null) {
			sizeOptions = respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso().getOpcion().size();
		}
		LOGGER.info(String.format("PeticionAcceso ha respondido con una lista de %s Opciones para el titular %s-%s en el %s",
				sizeOptions,
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular(),
				respuestaLocaliza.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNombreTitular(),
				formatter.format(respuestaPeticionAcceso.getSpecificStateData().getFechaEvento())));
		LOGGER.info(String.format("PeticionAcceso ha respondido con el Documento %s (sin CSV ni acuse)",
				respuestaPeticionAcceso.getSpecificStateData().getDocumento().getNombre()));
		
		if (respuestaPeticionAcceso.getSpecificStateData().getDocumento().getReferenciaDocumento()!=null) {
			try {
				String pathFile = "C:"+File.separator+"temp"+File.separator+"dhu_services"+File.separator+"peticionAcceso"+File.separator+respuestaPeticionAcceso.getSpecificStateData().getDocumento().getNombre();
				FileUtils.writeByteArrayToFile(new File(pathFile), respuestaPeticionAcceso.getSpecificStateData().getDocumento().getReferenciaDocumento());
				Assertions.assertNotNull(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getCsvResguardo());
			}catch (Exception e) {
				LOGGER.error("Error guardando Documento de la respuesta: \n", e);
			}
		}
		
		if (respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso()!=null &&
			respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso().getOpcion()!=null &&
			respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso().getOpcion().size()>0) {
			String opcionesTrace = "Opciones :";
			for (Opcion currOpcion: respuestaPeticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso().getOpcion()) {
				opcionesTrace=opcionesTrace+String.format("%s=%s", currOpcion.getTipo(), currOpcion.getValue());
			}
			LOGGER.info(opcionesTrace);
		}
		
		//metadatos privados de una comunicacion:
		if (respuestaPeticionAcceso.getSpecificStateData().getDocumento()!=null &&
			StringUtils.isNotEmpty(respuestaPeticionAcceso.getSpecificStateData().getDocumento().getMetadatos())) {
			LOGGER.info(String.format("El Documento de la comunicacion viene con metadatos privados (Base 64)=%s ", respuestaPeticionAcceso.getSpecificStateData().getDocumento().getMetadatos()));
		}
		
		// anexos a la comunicacion
		tratamientoLlamadaConsultarAnexos(respuestaLocaliza.getSpecificStateData(), respuestaPeticionAcceso.getSpecificStateData());
		
	}

	private Localiza fillLocalizaNotificacionTitular() {

		Localiza peticionLocaliza = new Localiza();
		peticionLocaliza.setNifTitular(CONCELLO_VIGO_NIF);
		peticionLocaliza.setTipoEnvio(TipoEnvioEnum.NOTIFICACION);
		return peticionLocaliza;
	}
	
	private Localiza fillLocalizaNotificacionDestinatario() {

		Localiza peticionLocaliza = new Localiza();
		peticionLocaliza.setNifDestinatario(CONCELLO_VIGO_NIF);
		peticionLocaliza.setTipoEnvio(TipoEnvioEnum.NOTIFICACION);
		return peticionLocaliza;
	}
	
	private Localiza fillLocalizaComunicacionTitular() {

		Localiza peticionLocaliza = new Localiza();
		peticionLocaliza.setNifTitular(CONCELLO_VIGO_NIF);
		peticionLocaliza.setTipoEnvio(TipoEnvioEnum.COMUNICACION);
		return peticionLocaliza;
	}
	
	private Localiza fillLocalizaComunicacionDestinatario() {

		Localiza peticionLocaliza = new Localiza();
		peticionLocaliza.setNifDestinatario(CONCELLO_VIGO_NIF);
		peticionLocaliza.setTipoEnvio(TipoEnvioEnum.COMUNICACION);
		return peticionLocaliza;
	}

	private void fillPeticionAccesoWithRespuestaLocaliza(PeticionAcceso peticionAcceso,
			RespuestaLocaliza respuestaLocaliza) {
		peticionAcceso.setIdentificador(respuestaLocaliza.getEnvios().getItem().get(0).getIdentificador());
		peticionAcceso.setCodigoOrigen(respuestaLocaliza.getEnvios().getItem().get(0).getCodigoOrigen());
		peticionAcceso.setConcepto(respuestaLocaliza.getEnvios().getItem().get(0).getConcepto());
	}


	private void fillConsultaAnexosWithRespuestaPeticionAcceso(ConsultaAnexos consultaAnexos,
			RespuestaLocaliza respuestaLocaliza,
			RespuestaPeticionAcceso respuestaPeticionAcceso) {
		consultaAnexos.setIdentificador(respuestaLocaliza.getEnvios().getItem().get(0).getIdentificador());
		consultaAnexos.setCodigoOrigen(respuestaLocaliza.getEnvios().getItem().get(0).getCodigoOrigen());
		// El campo 'referencia' que hay que especificar para el servicio 'ConsultaAnexos', 
		// es un valor que se devuelve por el PUC en la respuesta sobre el método peticionAcceso, 
		// en el campo referenciaDocumento del objeto AnexoReferencia
		consultaAnexos.setReferencia(respuestaPeticionAcceso.getDocumento().getReferenciaDocumento());
		//TODO: cuando consigamos el contenido del fichero, lo metemos aqui:
		byte[] arrayBytes =  Base64.getEncoder().encode("array de bytes".getBytes());
		consultaAnexos.setReferencia(arrayBytes);
		
	}
}
