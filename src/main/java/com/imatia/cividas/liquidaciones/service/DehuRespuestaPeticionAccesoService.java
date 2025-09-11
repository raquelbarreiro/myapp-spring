package com.imatia.cividas.liquidaciones.service;

import java.io.IOException;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaLocaliza;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.ConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.RespuestaConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.peticionacceso.PeticionAcceso;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;

public interface DehuRespuestaPeticionAccesoService {

	DehuRespuestaPeticionAcceso create(ResponseDehuData<RespuestaPeticionAcceso> peticionAcceso,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, DehuRespuestaLocaliza dehuRespuestaLocaliza,
			NotificationExtraData notificationExtraData) throws IOException;
	
	DehuRespuestaPeticionAcceso createRealizadas(ResponseDehuData<RespuestaConsultaRealizadas> consultaRealizadas,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, DehuRespuestaLocaliza dehuRespuestaLocaliza,
			NotificationExtraData notificationExtraData) throws IOException;

	void createErrorCase(ResponseDehuData<RespuestaPeticionAcceso> respuestaPeticionAcceso,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, DehuRespuestaLocaliza dehuRespuestaLocaliza,
			PeticionAcceso peticionAcceso);
	
	void createErrorCaseRealizadas(ResponseDehuData<RespuestaConsultaRealizadas> respuestaConsultaRealizadas,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, DehuRespuestaLocaliza dehuRespuestaLocaliza,
			ConsultaRealizadas consultaRealizadas);
	
	boolean existsRespuestaPeticionAccesoOk(String identificador);

	DehuRespuestaPeticionAcceso findFirstByIdentificadorAndTipoOrderByFechaEventoDesc(String identificador, String tipo);

	void updateNumDocXem(String id, Integer numDocXemNuevo);

}
