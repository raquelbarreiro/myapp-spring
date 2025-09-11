package com.imatia.cividas.registro.lema.wsdl.common;

import java.math.BigInteger;

public enum EventoEnum {

	ACEPTADA(BigInteger.ONE);
	
	private final BigInteger value;
		
	EventoEnum(BigInteger value) {
		
		this.value = value;
	}
	
	public static EventoEnum fromValue(BigInteger value) {
        for (EventoEnum tipoEnvioEnum: EventoEnum.values()) {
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
