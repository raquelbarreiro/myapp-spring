package com.imatia.cividas.liquidaciones.model.sujetos;

public class RespuestaNuevoSujeto {

    private int resultado;
    private Integer idsujeto;
    private String error;

    public RespuestaNuevoSujeto() {
    }

    public int getResultado() {
        return resultado;
    }

    public void setResultado(Integer resultado) {
        this.resultado = resultado;
    }

    public Integer getIdsujeto() {
        return idsujeto;
    }

    public void setIdsujeto(int idsujeto) {
        this.idsujeto = idsujeto;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
