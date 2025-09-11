package com.imatia.rea.clientExampleTest;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import feign.Feign;
import feign.Request.Options;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

public class FeignHelper {

	public static <T> T buildService(Class<T> apiType, String url) {

		ObjectMapper mapper = new ObjectMapper().setSerializationInclusion(JsonInclude.Include.NON_NULL)
				.configure(SerializationFeature.INDENT_OUTPUT, true)
				.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false).registerModules(new JavaTimeModule());

		JacksonEncoder jacksonEncoder = new JacksonEncoder(mapper);
		JacksonDecoder jacksonDecoder = new JacksonDecoder(mapper);
		return Feign.builder().encoder(jacksonEncoder).decoder(jacksonDecoder).options(new Options()).target(apiType, url);
	}
}
