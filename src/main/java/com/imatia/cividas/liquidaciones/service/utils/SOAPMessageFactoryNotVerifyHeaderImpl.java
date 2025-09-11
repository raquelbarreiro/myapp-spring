package com.imatia.cividas.liquidaciones.service.utils;

import java.io.IOException;
import java.io.InputStream;

import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

import com.sun.xml.messaging.saaj.SOAPExceptionImpl;
import com.sun.xml.messaging.saaj.soap.MessageImpl;
import com.sun.xml.messaging.saaj.soap.ver1_1.Message1_1Impl;
import com.sun.xml.messaging.saaj.soap.ver1_1.SOAPMessageFactory1_1Impl;

public class SOAPMessageFactoryNotVerifyHeaderImpl extends SOAPMessageFactory1_1Impl {

	@Override
	public SOAPMessage createMessage() throws SOAPException {
		return new MessageImplNotVerifyHeaderResponse();
	}

	@Override
	public SOAPMessage createMessage(boolean isFastInfoset, boolean acceptFastInfoset) throws SOAPException {
		return new MessageImplNotVerifyHeaderResponse(isFastInfoset, acceptFastInfoset);
	}

	@Override
	public SOAPMessage createMessage(MimeHeaders headers, InputStream in) throws IOException, SOAPExceptionImpl {

		if (headers == null) {
			headers = new MimeHeaders();
		}

		if (getContentType(headers) == null) {
			headers.setHeader("Content-Type", SOAPConstants.SOAP_1_1_CONTENT_TYPE);
		}

		MessageImplNotVerifyHeaderResponse msg = new MessageImplNotVerifyHeaderResponse(headers, in);
		msg.setLazyAttachments(lazyAttachments);
		return msg;
	}

}
