package com.imatia.cividas.liquidaciones.service.registro;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.imatia.cividas.registro.rest.interfaces.IAuthRestClient;
import com.imatia.cividas.registro.rest.interfaces.IRegistroRestClient;

import feign.Feign;
import feign.Request;
import feign.form.FormEncoder;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

@Configuration
public class RegistroServiceConfig {

    @Value("${registro.api.loginUrl}")
    private String registroLoginUrl;
    @Value("${registro.api.registroUrl}")
    private String registroUrl;

    @Bean
    public IAuthRestClient iAuthRestClient() {
        return Feign.builder()
            .encoder(new FormEncoder(new JacksonEncoder()))
            .decoder(new JacksonDecoder())
            .options(new Request.Options())
            .target(IAuthRestClient.class, registroLoginUrl);
    }

    @Bean
    public IRegistroRestClient iRegistroRestClient() {
        return Feign.builder()
            .encoder(new FormEncoder(new JacksonEncoder()))
            .decoder(new JacksonDecoder())
            .options(new Request.Options())
            .target(IRegistroRestClient.class, registroUrl);
    }
}