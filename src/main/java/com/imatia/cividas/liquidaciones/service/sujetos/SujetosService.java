package com.imatia.cividas.liquidaciones.service.sujetos;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "SujetosService", configuration = SujetosServiceConfig.class)
public interface SujetosService {
}

