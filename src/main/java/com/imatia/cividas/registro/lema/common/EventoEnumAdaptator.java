package com.imatia.cividas.registro.lema.common;

import java.math.BigInteger;

import javax.xml.bind.annotation.adapters.XmlAdapter;

import com.imatia.cividas.registro.lema.wsdl.common.EventoEnum;

public class EventoEnumAdaptator extends XmlAdapter<BigInteger, EventoEnum> {

	public EventoEnum unmarshal(BigInteger val) throws Exception {

		return val == null ? null : EventoEnum.fromValue(val);
	}

	public BigInteger marshal(EventoEnum val) throws Exception {

		return val == null ? null : val.getValue();
	}
}
