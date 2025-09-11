package com.imatia.cividas.liquidaciones.application;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.net.ProxySelector;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ProxyConfiguration {
	// Host server proxy
	@Value("${proxy.host}")
	String host;

	// Port server proxy
	@Value("${proxy.port}")
	String port;
	
	// User proxy
	@Value("${proxy.user}")
	String user;
	
	// Pass user proxy
	@Value("${proxy.pass}")
	String pass;

	// cadena de texto que debe tener el dominio para determinar si se lanza la
	// petición a traves del proxy. Si el dominio no contiene esta cadena de texto,
	// no utilizará proxy alguno.
	@Value("${proxy.filter}")
	String filter;

	@PostConstruct
	public void setProperty() {
		if(checkIfProxyIsneeded()) {
			System.getProperties().put("http.proxyHost", host);
			System.getProperties().put("http.proxyPort", port);
			System.getProperties().put("https.proxyHost", host);
			System.getProperties().put("https.proxyPort", port);
			if(checkIfAuthIsneeded()) {
				Authenticator.setDefault(
						  new Authenticator() {
						    @Override
						    public PasswordAuthentication getPasswordAuthentication() {
						      return new PasswordAuthentication(user, pass.toCharArray());
						    }
						  }
						);
				System.getProperties().put("http.proxyUser", user);
				System.getProperties().put("http.proxyPassword", pass);
				// the parameter "jdk.http.auth.tunneling.disabledSchemes" is set in the dockerfile
			}
			ProxySelector.setDefault(new CustomProxySelector(host, Integer.parseInt(port), filter));
		}
	}

	// If we don't have this property defined, proy isn't necessary
	public boolean checkIfProxyIsneeded() {
		return !host.isEmpty();
	}
	
	private boolean checkIfAuthIsneeded() {
		return !user.isEmpty() && !pass.isEmpty();
	}
}
