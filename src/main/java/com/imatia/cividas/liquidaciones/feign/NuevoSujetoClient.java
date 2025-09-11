package com.imatia.cividas.liquidaciones.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.imatia.cividas.liquidaciones.model.sujetos.RespuestaNuevoSujeto;
import com.imatia.cividas.liquidaciones.model.sujetos.SolicitudNuevoSujeto;

@FeignClient(name = "nuevoSujetoClient", url = "${sujetos.baseUrl}")
public interface NuevoSujetoClient {

    @PostMapping("/nuevoSujeto")
    RespuestaNuevoSujeto nuevoSujeto(@RequestBody SolicitudNuevoSujeto solicitud);

}
