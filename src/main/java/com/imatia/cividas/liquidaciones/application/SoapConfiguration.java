package com.imatia.cividas.liquidaciones.application;

import java.io.IOException;

import org.apache.wss4j.dom.handler.WSHandlerConstants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.support.interceptor.ClientInterceptor;
import org.springframework.ws.soap.security.wss4j2.Wss4jSecurityInterceptor;
import org.springframework.ws.soap.security.wss4j2.support.CryptoFactoryBean;

import com.imatia.cividas.liquidaciones.service.liquidaciones.DehuService;

@Configuration
public class SoapConfiguration {

	@Value("${dehu.service.keystorePath:/config/certs}")
	private String keyStorePath;
	
	@Value("${dehu.service.keystorePassword}")
	private String keyStorePassword;
	
	@Value("${dehu.service.certificateAlias}")
	private String certificateAlias;
	
	@Value("${dehu.service.certificatePassword}")
	private String certificatePassword;

  @Bean
  public Jaxb2Marshaller marshaller() {
    Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
    // this package must match the package in the <generatePackage> specified in
    // pom.xml
		marshaller.setContextPaths("com.imatia.cividas.registro.lema.wsdl.consultaanexos",
				"com.imatia.cividas.registro.lema.wsdl.localiza",
				"com.imatia.cividas.registro.lema.wsdl.peticionacceso",
				"com.imatia.cividas.registro.lema.wsdl.consultaacusepdf",
				"com.imatia.cividas.registro.lema.wsdl.respuestaconsultaanexos",
				"com.imatia.cividas.registro.lema.wsdl.respuestalocaliza",
				"com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso",
				"com.imatia.cividas.registro.lema.wsdl.respuestaconsultaacusepdf",
				"com.imatia.cividas.registro.lema.wsdl.localizarealizadas",
				"com.imatia.cividas.registro.lema.wsdl.consultarealizadas");
    return marshaller;
  }

	@Bean
	public Wss4jSecurityInterceptor securityInterceptor() throws IOException, Exception {
		Wss4jSecurityInterceptor securityInterceptor = new Wss4jSecurityInterceptor();

		// set security actions
		securityInterceptor.setSecurementActions(WSHandlerConstants.SIGNATURE);

		// sign the request
		securityInterceptor.setSecurementSignatureKeyIdentifier("DirectReference");
		securityInterceptor.setSecurementMustUnderstand(false);
		securityInterceptor.setSecurementUsername(certificateAlias);
		securityInterceptor.setSecurementPassword(certificatePassword);
		securityInterceptor.setSecurementSignatureCrypto(getCryptoFactoryBean().getObject());

		return securityInterceptor;
	}

	@Bean
	public CryptoFactoryBean getCryptoFactoryBean() throws IOException {
		CryptoFactoryBean cryptoFactoryBean = new CryptoFactoryBean();
		cryptoFactoryBean.setKeyStorePassword(keyStorePassword);
		cryptoFactoryBean.setKeyStoreLocation(new FileSystemResource(keyStorePath));
		return cryptoFactoryBean;
	}

	@Bean
	public DehuService dehuService(Jaxb2Marshaller marshaller)
			throws IOException, Exception {

		DehuService dehuService = new DehuService();
		dehuService.setMarshaller(marshaller);
		dehuService.setUnmarshaller(marshaller);
		dehuService.setInterceptors(new ClientInterceptor[] { securityInterceptor() });
		return dehuService;
	}
	
}
