package com.imatia.cividas.liquidaciones.service.utils;

import java.io.IOException;
import java.io.InputStream;

import javax.xml.soap.MimeHeaders;

import com.sun.xml.messaging.saaj.SOAPExceptionImpl;

public class MessageImplNotVerifyHeaderResponse extends com.sun.xml.messaging.saaj.soap.ver1_1.Message1_1Impl {

	public MessageImplNotVerifyHeaderResponse() {
		super();
	}

	public MessageImplNotVerifyHeaderResponse(boolean isFastInfoset, boolean acceptFastInfoset) {

		super(isFastInfoset, acceptFastInfoset);
	}

	public MessageImplNotVerifyHeaderResponse(MimeHeaders headers, InputStream in)
			throws IOException, SOAPExceptionImpl {
		super(headers, in);
	}

	protected boolean isCorrectSoapVersion(int contentTypeId) {
		return true;
	}
}
