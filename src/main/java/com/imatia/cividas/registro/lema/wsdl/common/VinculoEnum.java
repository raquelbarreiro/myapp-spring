package com.imatia.cividas.registro.lema.wsdl.common;

import java.math.BigInteger;

public enum VinculoEnum {

	TITULAR(BigInteger.ONE), DESTINATARIO(BigInteger.valueOf(2)), APODERADO(BigInteger.valueOf(3));
	
	private final BigInteger value;
		
	VinculoEnum(BigInteger value) {
		
		this.value = value;
	}
	
	public static VinculoEnum fromValue(BigInteger value) {
        for (VinculoEnum tipoEnvioEnum: VinculoEnum.values()) {
            if (tipoEnvioEnum.value.equals(value)) {
                return tipoEnvioEnum;
            }
        }
        return null;
    }
	
	public BigInteger getValue() {
		return value;
	}
	
}
