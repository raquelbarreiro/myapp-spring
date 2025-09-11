package com.imatia.cividas.liquidaciones.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.imatia.cividas.liquidaciones.model.sujetos.RespuestaBuscarSujetos;
import com.imatia.cividas.liquidaciones.model.sujetos.SolicitudBuscarSujetos;

@FeignClient(name = "buscarSujetoClient", url = "${sujetos.baseUrl}")
public interface BuscarSujetoClient {

    @PostMapping("/datosDNI")
    RespuestaBuscarSujetos buscarSujetos(@RequestBody SolicitudBuscarSujetos solicitud);

}
