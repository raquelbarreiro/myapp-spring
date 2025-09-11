package com.imatia.cividas.liquidaciones.service;

import com.imatia.cividas.liquidaciones.model.DehuDetalleDocumento;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.DetalleDocumento;

import java.io.IOException;

public interface DehuDetalleDocumentoService {

	void manageDocument(DehuDetalleDocumento dehuDetalleDocumento, DetalleDocumento documento,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData)
			throws IOException;

	void manageDocumentRealizadas(DehuDetalleDocumento dehuDetalleDocumento,
			com.imatia.cividas.registro.lema.wsdl.consultarealizadas.DetalleDocumento documento,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData)
			throws IOException;

}
