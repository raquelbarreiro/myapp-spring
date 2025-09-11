package com.imatia.cividas.liquidaciones.swagger;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
public class SwaggerConfig {
	
	@Value("${build.version:1.0.0}")
    protected String buildVersion;

    @Value("${registro.swagger.tos-url:http://terms-of-service.url}")
    protected String termsOfServiceUrl;

    @Value("${registro.swagger.license:LICENSE}")
    protected String license;

    @Value("${registro.swagger.license-url:http://url-to-license.com}")
    protected String licenseUrl;

	@Bean
	public Docket api() {
		return new Docket(DocumentationType.SWAGGER_2).groupName("DEHU").select()
				.apis(RequestHandlerSelectors.basePackage("com.imatia.cividas.registro.dehu.controller"))
				.paths(PathSelectors.any()).build()
				.apiInfo(apiInfo("Servicio web para Grandes Destinatarios (LEMA)", "Descripción"));
	}

	protected ApiInfo apiInfo(String subtitle, String description) {
		return new ApiInfoBuilder()
				.title("REGISTRO > DEHU")
				.description(
				"Este servicio es un contenedor que permite acceder al servicio web para consulta de comunicaciones y notificaciones para grandes destinatarios de la DEHU <br>"
						+ "via json para consultar el detalle especifico del servicio al que se invoca así como un detalle de cada uno de los campos,<br>"
						+ "consultar el pdf con las <a href='PUNotificaciones-Especificaciones-LEMA-v1-9.pdf'>especificaciónes</a> o en la web de la <a href='https://administracionelectronica.gob.es/ctt/lema#.YAhDLOhKhhE'>Administración electrónica</a><br/><br/>"
						+ "<mark><i><b>Nota importante:</b></i></mark> El proceso <b><i>consultaAnexos</b></i> no se muestra, ya que nos informan de que  tanto Notifica como demás PUC de momento no están haciendo uso de esta opción. "
						+ "Por lo tanto, seremos informados cuando se empiece a utilizar este servicio.<br/>"
						+ "<b>Para más info:</b> acceder a <a href='https://ssweb.seap.minhap.es/ayuda/seguimiento'>https://ssweb.seap.minhap.es/ayuda/seguimiento</a> e introducir: "
						+ "<ul>"
						+ "<li><b>Email:</b> raquel.barreiro@imatia.com</li>"
						+ "<li><b>Número de Incidencia:</b> 869525</li>"
						+ "<li><b>Número de Seguimiento:</b> 34697820210302</li>"
						+ "</ul>")
				.termsOfServiceUrl(termsOfServiceUrl)
                .contact(new Contact("Imatia Innovations S.L.", "http://www.imatia.com", "contact@imatia.com"))
                .license(license)
                .licenseUrl(licenseUrl)
                .version(buildVersion)
				.build();
	}
}
