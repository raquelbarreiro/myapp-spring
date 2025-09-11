package com.imatia.cividas.liquidaciones.sujetos;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import com.imatia.cividas.liquidaciones.model.exceptions.ESBLoginException;
import org.apache.commons.httpclient.DefaultHttpMethodRetryHandler;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.methods.StringRequestEntity;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

@Component
public class ESBUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(ESBUtils.class);


    @Value("${sujetos.esbLoginUrl}")
    private String esbLoginUrl;
    @Value("${sujetos.esbApp}")
    private String esbApp;
    @Value("${sujetos.esbUser}")
    private String esbUser;
    @Value("${sujetos.esbPassword}")
    private String esbPassword;
    private final static String REQUEST_TEMPLATE = "<?xml version=\"1.0\" encoding=\"utf-8\"?>"
            + "<soap12:Envelope xmlns:soap12=\"http://www.w3.org/2003/05/soap-envelope\">"
            + "<soap12:Body><login>"
            + "<app xmlns=\"\">${app}</app><usuario xmlns=\"\">${user}</usuario><clave xmlns=\"\">${password}</clave></login></soap12:Body>"
            + "</soap12:Envelope>";

    public String getToken() throws ESBLoginException {
        try {
            HttpClient client = new HttpClient();

            PostMethod method = new PostMethod(esbLoginUrl);
            method.setRequestHeader("Content-Type", "application/soap+xml");
            method.setRequestHeader("SOAPAction", "http://esb.ayto.vigo:8080/cvigoauth/login");

            String request = StringUtils.replace(
                    StringUtils.replace(StringUtils.replace(REQUEST_TEMPLATE, "${app}", esbApp), "${user}", esbUser),
                    "${password}", esbPassword);

			method.setRequestEntity(
					new StringRequestEntity(request, MediaType.APPLICATION_XML_VALUE, StandardCharsets.UTF_8.name()));
            method.getParams().setParameter(HttpMethodParams.RETRY_HANDLER,
                    new DefaultHttpMethodRetryHandler(3, false));

            client.executeMethod(method);
            String response = method.getResponseBodyAsString();

            return parseTokenFromResponse(response);
        } catch (IOException | SAXException | XPathExpressionException | ParserConfigurationException e) {
            LOGGER.error("Error inesperado al obtener el token del API de sujetos.", e);
            throw new ESBLoginException(e);
        }
    }

    private String parseTokenFromResponse(String response) throws ParserConfigurationException, SAXException, IOException, XPathExpressionException {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = null;
        builder = factory.newDocumentBuilder();

        Document doc = builder.parse(new InputSource(new StringReader(response)));
        XPathExpression xp = XPathFactory.newInstance().newXPath().compile("//Envelope/Body/loginResponse/token");
        return xp.evaluate(doc);
    }


}