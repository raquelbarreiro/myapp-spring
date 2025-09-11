package com.imatia.cividas.liquidaciones.model;

import javax.persistence.*;

@Entity
@Table(name = "dehu_anexos")
public class DehuAnexos {

    @Id
    private String id;
    private String idAlfresco;

    @Transient
    private byte[] contenido;

    private int code;
    private String descripcionCodigo;

    private String mimeType;
    private String metadatos;

    @ManyToOne()
    @JoinColumn(name = "dehu_respuesta_peticion_acceso_id")
    private DehuRespuestaPeticionAcceso dehuRespuestaPeticionAccesoId;

    public DehuAnexos() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdAlfresco() {
        return idAlfresco;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDescripcionCodigo() {
        return descripcionCodigo;
    }

    public void setDescripcionCodigo(String descripcionCodigo) {
        this.descripcionCodigo = descripcionCodigo;
    }

    public void setIdAlfresco(String idAlfresco) {
        this.idAlfresco = idAlfresco;
    }

    public String getMimeType() {
        return mimeType;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public String getMetadatos() {
        return metadatos;
    }

    public void setMetadatos(String metadatos) {
        this.metadatos = metadatos;
    }

    public DehuRespuestaPeticionAcceso getDehuRespuestaPeticionAccesoId() {
        return dehuRespuestaPeticionAccesoId;
    }

    public void setDehuRespuestaPeticionAccesoId(DehuRespuestaPeticionAcceso dehuRespuestaPeticionAccesoId) {
        this.dehuRespuestaPeticionAccesoId = dehuRespuestaPeticionAccesoId;
    }

    public byte[] getContenido() {
        return contenido;
    }

    public void setContenido(byte[] contenido) {
        this.contenido = contenido;
    }
}
