package com.imatia.rea.clientExampleTest;

import java.time.LocalDateTime;
import java.time.Month;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.interfaces.IDehu;
import com.imatia.cividas.registro.lema.wsdl.common.TipoEnvioEnum;
import com.imatia.cividas.registro.lema.wsdl.common.VinculoEnum;
import com.imatia.cividas.registro.lema.wsdl.localiza.Localiza;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.RespuestaLocaliza;

class LocalizaTest {

	private IDehu service;

	public LocalizaTest() {
		service = FeignHelper.buildService(IDehu.class, "http://localhost:11109/");
	}

	@Test
	@DisplayName("Comprobamos que responde con notificaciones y comunicaciones pendientes en las que somos titular")
	void testTitularYDestinatario() {
		
		//Test titular
		Localiza request = fillLocalizaTitularOk();
		ResponseDehuData<RespuestaLocaliza> response = service.localiza(request);

		int numTitular = Integer.valueOf(response.getSpecificStateData().getOpcionesRespuestaLocaliza().getOpcion()
				.stream().filter(opcion -> opcion.getTipo().equals("dehu.paginador.totalResultados")).findFirst().get()
				.getValue());
		Assertions.assertEquals("200", response.getCommonServiceData().getCode());
		Assertions.assertTrue(response.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(VinculoEnum.TITULAR,
				response.getSpecificStateData().getEnvios().getItem().get(0).getVinculo());
		Assertions.assertEquals("P3605700H",
				response.getSpecificStateData().getEnvios().getItem().get(0).getTitular().getNifTitular());
		System.out.println("localiza ha respondido con una lista de "
				+ response.getSpecificStateData().getEnvios().getItem().size() + " notificaciones/comunicaciones para el titular");
		
		//Test destinatario
		request = fillLocalizaDestinatarioOk();
		response = service.localiza(request);

		int numDestinatario = Integer.valueOf(response.getSpecificStateData().getOpcionesRespuestaLocaliza().getOpcion()
				.stream().filter(opcion -> opcion.getTipo().equals("dehu.paginador.totalResultados")).findFirst().get()
				.getValue());
		Assertions.assertEquals("200", response.getCommonServiceData().getCode());
		Assertions.assertTrue(response.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(VinculoEnum.DESTINATARIO,
				response.getSpecificStateData().getEnvios().getItem().get(0).getVinculo());
		System.out.println("localiza ha respondido con una lista de "
				+ response.getSpecificStateData().getEnvios().getItem().size() + " notificaciones/comunicaciones para destinatario");
		
		// Test titular + destinatario
		request.setNifTitular("P3605700H");
		response = service.localiza(request);

		int totalResultados = Integer.valueOf(response.getSpecificStateData().getOpcionesRespuestaLocaliza().getOpcion()
				.stream().filter(opcion -> opcion.getTipo().equals("dehu.paginador.totalResultados")).findFirst().get()
				.getValue());
		Assertions.assertEquals("200", response.getCommonServiceData().getCode());
		Assertions.assertEquals(numTitular + numDestinatario, totalResultados);

		System.out.println("localiza ha respondido con una lista de "
				+ response.getSpecificStateData().getEnvios().getItem().size() + " notificaciones/comunicaciones de la primera página "
						+ "para el titular aunque hay " + totalResultados + " resultados que cumplen el criterio");

		request = fillLocalizaTitularKo();
		response = service.localiza(request);
		Assertions.assertEquals("406", response.getCommonServiceData().getCode());
		Assertions.assertNull(response.getSpecificStateData());
		System.out.println("localiza ha respondido con el error '" + response.getCommonServiceData().getDescription()
				+ "', para un nif de titular incorrecto");
		
		request = fillLocalizaDestinatarioKo();
		response = service.localiza(request);

		Assertions.assertEquals("406", response.getCommonServiceData().getCode());
		Assertions.assertNull(response.getSpecificStateData());
		System.out.println("localiza ha respondido con el error '" + response.getCommonServiceData().getDescription()
				+ "', para un nif de destinatario incorrecto");
	}
	
	@Test
	@DisplayName("Comprobamos que responde con comunicaciones pendientes en las que somos titular")
	void testComunicaciones() {
		
		//Comunicaciones como titular
		Localiza request = fillLocalizaTitularOk();
		request.setTipoEnvio(TipoEnvioEnum.COMUNICACION);
		ResponseDehuData<RespuestaLocaliza> response = service.localiza(request);

		Assertions.assertEquals("200", response.getCommonServiceData().getCode());
		Assertions.assertTrue(response.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(TipoEnvioEnum.COMUNICACION,
				response.getSpecificStateData().getEnvios().getItem().get(0).getTipoEnvio());
		int numTitular = response.getSpecificStateData().getEnvios().getItem().size();
		System.out.println("localiza ha respondido con una lista de "
				+ response.getSpecificStateData().getEnvios().getItem().size() + " comunicaciones como titular");
		
		// Comunicaciones como destinatario
		request = fillLocalizaDestinatarioOk();
		request.setTipoEnvio(TipoEnvioEnum.COMUNICACION);
		response = service.localiza(request);

		Assertions.assertEquals("200", response.getCommonServiceData().getCode());
		Assertions.assertTrue(response.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(TipoEnvioEnum.COMUNICACION,
				response.getSpecificStateData().getEnvios().getItem().get(0).getTipoEnvio());
		int numDestinatario = response.getSpecificStateData().getEnvios().getItem().size();
		System.out.println("localiza ha respondido con una lista de "
				+ response.getSpecificStateData().getEnvios().getItem().size() + " comunicaciones como destinatario");

		// Test titular + destinatario
		request.setNifTitular("P3605700H");
		response = service.localiza(request);

		Assertions.assertEquals("200", response.getCommonServiceData().getCode());
		Assertions.assertEquals(numTitular + numDestinatario,
				response.getSpecificStateData().getEnvios().getItem().size());

		System.out.println("localiza ha respondido con una lista de "
				+ response.getSpecificStateData().getEnvios().getItem().size()
				+ " notificaciones/comunicaciones para titular o destinatario");
	}
	
	@Test
	@DisplayName("Comprobamos que responde con notificaciones pendientes en las que somos titular")
	void testNotificaciones() {
		Localiza request = fillLocalizaTitularOk();
		request.setTipoEnvio(TipoEnvioEnum.NOTIFICACION);
		ResponseDehuData<RespuestaLocaliza> response = service.localiza(request);

		Assertions.assertEquals("200", response.getCommonServiceData().getCode());
		Assertions.assertTrue(response.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(TipoEnvioEnum.NOTIFICACION,
				response.getSpecificStateData().getEnvios().getItem().get(0).getTipoEnvio());
		System.out.println("localiza ha respondido con una lista de "
				+ response.getSpecificStateData().getEnvios().getItem().size() + " notificaciones como titular");

		// Comunicaciones como destinatario
		request = fillLocalizaDestinatarioOk();
		request.setTipoEnvio(TipoEnvioEnum.NOTIFICACION);
		response = service.localiza(request);

		Assertions.assertEquals("200", response.getCommonServiceData().getCode());
		Assertions.assertTrue(response.getSpecificStateData().getEnvios().getItem().size() > 0);
		Assertions.assertEquals(TipoEnvioEnum.NOTIFICACION,
				response.getSpecificStateData().getEnvios().getItem().get(0).getTipoEnvio());
		System.out.println("localiza ha respondido con una lista de "
				+ response.getSpecificStateData().getEnvios().getItem().size() + " notificaciones como destinatario");
	}
	
	

	@Test
	@DisplayName("Comprobamos que responde con un envío buscando por parámetros especificos de dicho envio")
	void testEnvioEspecífico() {
		
		//Petición que devuelve un resultado
		Localiza request = fillLocalizaTitularOk();
		request.setTipoEnvio(TipoEnvioEnum.NOTIFICACION);
		//Según la documentación del servicio "los códigos DIRe no se encuentran disponibles en el momento actual"
//		request.setCodigoDestino("2");
		request.setFechaDesde(LocalDateTime.of(2021, Month.JANUARY, 12, 15, 45, 15));
		request.setFechaHasta(LocalDateTime.of(2025, Month.JANUARY, 12, 15, 45, 16));
		//Según la documentación del servicio "Sin uso actual, permiten la posibilidad de añadir en el futuro atributos optativos"
		//request.setOpcionesLocaliza(value);
		ResponseDehuData<RespuestaLocaliza> response = service.localiza(request);
		
		Assertions.assertEquals(5, response.getSpecificStateData().getEnvios().getItem().size());
		Assertions.assertEquals("685525765e9a24eb6303", response.getSpecificStateData().getEnvios().getItem().get(0).getIdentificador());
		System.out.println("localiza ha respondido con el envío con id '"
				+ response.getSpecificStateData().getEnvios().getItem().get(0).getIdentificador() + "'");
		
		
		//Petición que no devuelve resultados
		request.setFechaDesde(LocalDateTime.of(1990, Month.JANUARY, 1, 1, 1, 1));
		request.setFechaHasta(LocalDateTime.of(1990, Month.JANUARY, 1, 1, 1, 1));
		response = service.localiza(request);
		Assertions.assertEquals(0, response.getSpecificStateData().getEnvios().getItem().size());
		System.out.println("localiza ha respondido con una lista vacía");
		
	}

	private Localiza fillLocalizaTitularOk() {

		Localiza peticionLocaliza = new Localiza();
		peticionLocaliza.setNifTitular("P3605700H");
		return peticionLocaliza;
	}

	private Localiza fillLocalizaTitularKo() {

		Localiza peticionLocaliza = new Localiza();
		peticionLocaliza.setNifTitular("12345678Z");
		return peticionLocaliza;
	}
	
	private Localiza fillLocalizaDestinatarioOk() {

		Localiza peticionLocaliza = new Localiza();
		peticionLocaliza.setNifDestinatario("P3605700H");
		return peticionLocaliza;
	}

	private Localiza fillLocalizaDestinatarioKo() {

		Localiza peticionLocaliza = new Localiza();
		peticionLocaliza.setNifDestinatario("12345678Z");
		return peticionLocaliza;
	}

}