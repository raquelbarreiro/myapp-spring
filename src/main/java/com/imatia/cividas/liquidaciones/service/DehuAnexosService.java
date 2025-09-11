package com.imatia.cividas.liquidaciones.service;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.RespuestaConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaanexos.RespuestaConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.AnexoUrl;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;

public interface DehuAnexosService {

	void create(ResponseDehuData<RespuestaConsultaAnexos> response, RespuestaPeticionAcceso respuestaPeticionAcceso,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData);

	void createAnexoWithUrl(AnexoUrl anexos, RespuestaPeticionAcceso respuestaPeticionAcceso,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData);
    
	void createAnexoWithUrl(com.imatia.cividas.registro.lema.wsdl.consultarealizadas.AnexoUrl anexos,
			RespuestaConsultaRealizadas respuestaConsultaRealizadas,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData);


}
