package com.imatia.cividas.liquidaciones.application;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.jaxb.JaxbAnnotationModule;
import com.imatia.cividas.liquidaciones.service.liquidaciones.DehuCronService;

@ComponentScan("com.imatia.cividas.liquidaciones")
@EntityScan("com.imatia.cividas.liquidaciones.model")
@EnableJpaRepositories("com.imatia.cividas.liquidaciones.repository")
@EnableScheduling
@EnableTransactionManagement
@EnableFeignClients(basePackages = "com.imatia.cividas.liquidaciones.feign")
@SpringBootApplication
public class Application {

	@Autowired
	private ObjectMapper objectMapper;

	public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication.run(Application.class, args);

//	 	DehuCronService dehuCronService = ctx.getBean(DehuCronService.class);
//	 	dehuCronService.executeScheduledTask();
//		System.exit(0);
	}

	@PostConstruct
	public void setUp() {
		// IGES-269 :
		// https://github.com/swagger-api/swagger-core/issues/960
		// (comentario de webron - 9 May 2015)
		objectMapper.registerModule(new JaxbAnnotationModule().setPriority(JaxbAnnotationModule.Priority.SECONDARY));
		objectMapper.registerModule(new JavaTimeModule());
	}

}
