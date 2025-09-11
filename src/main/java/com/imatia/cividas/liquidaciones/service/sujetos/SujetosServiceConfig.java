package com.imatia.cividas.liquidaciones.service.sujetos;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.imatia.cividas.liquidaciones.feign.interceptor.TokenAuthRequestInterceptor;
import com.imatia.cividas.liquidaciones.sujetos.ESBUtils;

import feign.RequestInterceptor;

@Configuration
public class SujetosServiceConfig {
    @Bean
    public RequestInterceptor requestInterceptor(ESBUtils esbUtils) {
        return new TokenAuthRequestInterceptor(esbUtils);
    }
}
