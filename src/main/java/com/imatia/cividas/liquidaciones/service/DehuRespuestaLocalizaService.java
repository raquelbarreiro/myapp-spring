package com.imatia.cividas.liquidaciones.service;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaLocaliza;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.localizarealizadas.RespuestaLocalizaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.RespuestaLocaliza;

public interface DehuRespuestaLocalizaService {

    DehuRespuestaLocaliza create(ResponseDehuData<RespuestaLocaliza> peticionAcceso);
    DehuRespuestaLocaliza createRealizadas(ResponseDehuData<RespuestaLocalizaRealizadas> peticionAcceso);
    
    void createErrorCase(ResponseDehuData<? extends Object> peticionAcceso);

}
