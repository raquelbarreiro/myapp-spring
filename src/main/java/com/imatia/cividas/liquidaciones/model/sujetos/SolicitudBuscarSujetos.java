package com.imatia.cividas.liquidaciones.model.sujetos;

public class SolicitudBuscarSujetos {
    private KeyValue kv;

    public SolicitudBuscarSujetos(String dni, String aplicacionOrigen, String origenDatos) {
        this.kv = new KeyValue(dni, aplicacionOrigen, origenDatos);
    }

    public static class KeyValue {
        private String dni;
        private String aplicacionorigen;
        private String origendatos;

        public KeyValue(String dni, String aplicacionorigen, String origendatos) {
            this.dni = dni;
            this.aplicacionorigen = aplicacionorigen;
            this.origendatos = origendatos;
        }

        public String getDni() {
            return dni;
        }

        public void setDni(String dni) {
            this.dni = dni;
        }

        public String getAplicacionorigen() {
            return aplicacionorigen;
        }

        public void setAplicacionorigen(String aplicacionorigen) {
            this.aplicacionorigen = aplicacionorigen;
        }

        public String getOrigendatos() {
            return origendatos;
        }

        public void setOrigendatos(String origendatos) {
            this.origendatos = origendatos;
        }
    }

    public KeyValue getKv() {
        return kv;
    }

    public void setKv(KeyValue kv) {
        this.kv = kv;
    }

}

