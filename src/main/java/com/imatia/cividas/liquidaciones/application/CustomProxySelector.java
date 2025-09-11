package com.imatia.cividas.liquidaciones.application;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

public class CustomProxySelector extends ProxySelector {

	private final String host;
	private final Integer port;
	private final String filter;

	public CustomProxySelector(String host, Integer port, String filter) {
		this.host = host;
		this.port = port;
		this.filter = filter;
	}

	@Override
	public List<Proxy> select(URI uri) {
		List<Proxy> proxyList = new ArrayList<>();
		if (uri == null) {
			throw new IllegalArgumentException("URI can't be null.");
		}
		// Si la uri que se quiere utilizar tiene el filtro como parte de ella, utiliza
		// el proxy
		if (uri.getHost().contains(filter)) {
			Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(host, port));
			proxyList.add(proxy);

		} else { // Por defecto, no cargamos proxy
			proxyList.add(Proxy.NO_PROXY);
		}

		return proxyList;
	}

	@Override
	public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
		if (uri == null || sa == null || ioe == null) {
			throw new IllegalArgumentException("Arguments can't be null.");
		}
	}
}
