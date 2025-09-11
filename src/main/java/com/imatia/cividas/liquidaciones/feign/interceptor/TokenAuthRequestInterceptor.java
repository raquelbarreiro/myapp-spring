package com.imatia.cividas.liquidaciones.feign.interceptor;

import org.springframework.stereotype.Component;

import com.imatia.cividas.liquidaciones.sujetos.ESBUtils;

import feign.RequestInterceptor;
import feign.RequestTemplate;

@Component
public class TokenAuthRequestInterceptor implements RequestInterceptor {

    private final ESBUtils esbUtils;

    public TokenAuthRequestInterceptor(ESBUtils esbUtils) {
        this.esbUtils = esbUtils;
    }

    @Override
    public void apply(RequestTemplate template) {
        try {
            String token = esbUtils.getToken();
            template.header("Authorization", "Bearer " + token);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo obtener el token de autenticación", e);
        }
    }
}
