package com.imatia.cividas.liquidaciones.model.exceptions;

public class CannotCreateAsientoException extends RuntimeException{

	private static final long serialVersionUID = 2432124920541007882L;

	public CannotCreateAsientoException(String msg) {
        super(msg);
    }

}
