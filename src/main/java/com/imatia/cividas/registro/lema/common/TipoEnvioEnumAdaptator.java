package com.imatia.cividas.registro.lema.common;

import java.math.BigInteger;

import javax.xml.bind.annotation.adapters.XmlAdapter;

import com.imatia.cividas.registro.lema.wsdl.common.TipoEnvioEnum;

public class TipoEnvioEnumAdaptator extends XmlAdapter<BigInteger, TipoEnvioEnum> {

	public TipoEnvioEnum unmarshal(BigInteger val) throws Exception {

		return val == null ? null : TipoEnvioEnum.fromValue(val);
	}

	public BigInteger marshal(TipoEnvioEnum val) throws Exception {

		return val == null ? null : val.getValue();
	}
}
