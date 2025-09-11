package com.imatia.cividas.liquidaciones.model.exceptions;

public class ESBLoginException extends RuntimeException {

    public ESBLoginException() {
        super();
    }

    public ESBLoginException(Exception e) {
        super(e.getMessage());
    }
}
