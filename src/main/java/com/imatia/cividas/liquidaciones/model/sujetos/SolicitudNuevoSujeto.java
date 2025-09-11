package com.imatia.cividas.liquidaciones.model.sujetos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SolicitudNuevoSujeto {

    private KeyValue kv;

    public static class KeyValue {
        private String dni;

        @JsonProperty("nom_suje")
        private String nomSuje;
        @JsonProperty("apellido1_suj")
        private String apellido1Suj;

        @JsonProperty("cod_sigl")
        private String codSigl = "CL";
        @JsonProperty("dec_call")
        private String decCall = "DESCONOCIDA";
        @JsonProperty("num_casa")
        private int numCasa = 0;
        @JsonProperty("dec_muni")
        private String decMuni = "DESCONOCIDO";
        @JsonProperty("dec_proi")
        private String decProi = "DESCONOCIDA";
        @JsonProperty("cod_proi_suj")
        private String codProiSuj = "98";
        @JsonProperty("cod_muni_suj")
        private String codMuniSuj = "98";
        @JsonProperty("cod_post")
        private String codPost = "00000";

        private String fuapor;
        @JsonProperty("aplicacionorigen")
        private String aplicacionOrigen;
        @JsonProperty("origendatos")
        private String origenDatos;

        public KeyValue() {
        }

        public String getDni() {
            return dni;
        }

        public void setDni(String dni) {
            this.dni = dni;
        }

        public String getNomSuje() {
            return nomSuje;
        }

        public void setNomSuje(String nomSuje) {
            this.nomSuje = nomSuje;
        }

        public String getApellido1Suj() {
            return apellido1Suj;
        }

        public void setApellido1Suj(String apellido1Suj) {
            this.apellido1Suj = apellido1Suj;
        }

        public String getCodSigl() {
            return codSigl;
        }

        public void setCodSigl(String codSigl) {
            this.codSigl = codSigl;
        }

        public String getDecCall() {
            return decCall;
        }

        public void setDecCall(String decCall) {
            this.decCall = decCall;
        }

        public int getNumCasa() {
            return numCasa;
        }

        public void setNumCasa(int numCasa) {
            this.numCasa = numCasa;
        }

        public String getDecMuni() {
            return decMuni;
        }

        public void setDecMuni(String decMuni) {
            this.decMuni = decMuni;
        }

        public String getDecProi() {
            return decProi;
        }

        public void setDecProi(String decProi) {
            this.decProi = decProi;
        }

        public String getCodProiSuj() {
            return codProiSuj;
        }

        public void setCodProiSuj(String codProiSuj) {
            this.codProiSuj = codProiSuj;
        }

        public String getCodMuniSuj() {
            return codMuniSuj;
        }

        public void setCodMuniSuj(String codMuniSuj) {
            this.codMuniSuj = codMuniSuj;
        }

        public String getCodPost() {
            return codPost;
        }

        public void setCodPost(String codPost) {
            this.codPost = codPost;
        }

        public String getFuapor() {
            return fuapor;
        }

        public void setFuapor(String fuapor) {
            this.fuapor = fuapor;
        }

        public String getAplicacionOrigen() {
            return aplicacionOrigen;
        }

        public void setAplicacionOrigen(String aplicacionOrigen) {
            this.aplicacionOrigen = aplicacionOrigen;
        }

        public String getOrigenDatos() {
            return origenDatos;
        }

        public void setOrigenDatos(String origenDatos) {
            this.origenDatos = origenDatos;
        }
    }

    public SolicitudNuevoSujeto() {
    }

    public KeyValue getKv() {
        return kv;
    }

    public void setKv(KeyValue kv) {
        this.kv = kv;
    }
}
