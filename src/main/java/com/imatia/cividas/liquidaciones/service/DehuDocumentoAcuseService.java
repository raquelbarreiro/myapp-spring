package com.imatia.cividas.liquidaciones.service;

import com.imatia.cividas.liquidaciones.model.DehuDocumentoAcuse;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.Opciones;

public interface DehuDocumentoAcuseService {

	byte[] getAcuseDocument(Opciones opcionesRespuestaPeticionAcceso, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso);
	
	byte[] getAcuseDocumentRealizadas(com.imatia.cividas.registro.lema.wsdl.consultarealizadas.Opciones opcionesRespuestaRealizadas, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso);

    DehuDocumentoAcuse create(byte[] acuse, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData);

}
