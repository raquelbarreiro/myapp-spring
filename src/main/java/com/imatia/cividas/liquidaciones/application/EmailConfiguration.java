package com.imatia.cividas.liquidaciones.application;

import java.util.Properties;

import javax.mail.PasswordAuthentication;
import javax.mail.Session;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

@Configuration
public class EmailConfiguration {

	@Value("${spring.mail.host}")
    private String mailHost;
	
	@Value("${spring.mail.username}")
	private String mailUserName;

	@Value("${spring.mail.password}")
	private String mailPassword;
	
	@Value("${spring.mail.properties.mail.smtp.auth}")
    private String mailAuth;
	
	@Value("${spring.mail.properties.mail.smtp.starttls.enable}")
	private String mailStartTls;
	
	@Value("${spring.mail.port}")
	private String mailPort;

	@Bean
	JavaMailSender createJavaMailSender() {
		JavaMailSenderImpl jms = new JavaMailSenderImpl();
		jms.setSession(createMailSession());
		return jms;
	}


	private Session createMailSession() {
		
		Properties properties = new Properties();
		properties.put("mail.smtp.auth", mailAuth);
		properties.put("mail.smtp.starttls.enable", mailStartTls);
		properties.put("mail.smtp.host", mailHost);
		properties.put("mail.smtp.port", mailPort);
		
		return Session.getInstance(properties, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(mailUserName, mailPassword);
			}
		});
	}
}
