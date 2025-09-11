package com.imatia.cividas.liquidaciones.service.xem;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.sujetos.RespuestaBuscarSujetos;
import com.imatia.cividas.liquidaciones.model.xem.XemDocum;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;

public interface XemDocumService {

    XemDocum create(DehuRespuestaPeticionAcceso peticionAcceso, RespuestaBuscarSujetos respuestaBuscarSujetos, NotificationExtraData notificationExtraData);

    XemDocum update(XemDocum xemDocum);

}
