package com.imatia.cividas.liquidaciones.model.sujetos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RespuestaBuscarSujetos {
    private int resultado;
    private String error;
    @JsonProperty("idsujeto")
    private String idSujeto;

    @JsonProperty("dec_muni")
    private String decMuni;

    @JsonProperty("num_casa")
    private String numCasa;

    @JsonProperty("cod_post")
    private String codPost;

    @JsonProperty("dec_call")
    private String decCalle;

    public RespuestaBuscarSujetos() {
    }

    public int getResultado() {
        return resultado;
    }

    public void setResultado(int resultado) {
        this.resultado = resultado;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getIdSujeto() {
        return idSujeto;
    }

    public void setIdSujeto(String idSujeto) {
        this.idSujeto = idSujeto;
    }

    public String getDecMuni() {
        return decMuni;
    }

    public void setDecMuni(String decMuni) {
        this.decMuni = decMuni;
    }

    public String getNumCasa() {
        return numCasa;
    }

    public void setNumCasa(String numCasa) {
        this.numCasa = numCasa;
    }

    public String getCodPost() {
        return codPost;
    }

    public void setCodPost(String codPost) {
        this.codPost = codPost;
    }

    public String getDecCalle() {
        return decCalle;
    }

    public void setDecCalle(String decCalle) {
        this.decCalle = decCalle;
    }
}

