package com.imatia.cividas.registro.lema.wsdl.common;

import java.math.BigInteger;

public enum TipoEnvioEnum {

	COMUNICACION(BigInteger.ONE), NOTIFICACION(BigInteger.valueOf(2));
	
	private final BigInteger value;
		
	TipoEnvioEnum(BigInteger value) {
		
		this.value = value;
	}
	
	public static TipoEnvioEnum fromValue(BigInteger value) {
        for (TipoEnvioEnum tipoEnvioEnum: TipoEnvioEnum.values()) {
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
