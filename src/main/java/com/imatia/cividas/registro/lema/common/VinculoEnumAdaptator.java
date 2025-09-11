package com.imatia.cividas.registro.lema.common;

import java.math.BigInteger;

import javax.xml.bind.annotation.adapters.XmlAdapter;

import com.imatia.cividas.registro.lema.wsdl.common.VinculoEnum;

public class VinculoEnumAdaptator extends XmlAdapter<BigInteger, VinculoEnum> {

	public VinculoEnum unmarshal(BigInteger val) throws Exception {

		return val == null ? null : VinculoEnum.fromValue(val);
	}

	public BigInteger marshal(VinculoEnum val) throws Exception {

		return val == null ? null : val.getValue();
	}
}
