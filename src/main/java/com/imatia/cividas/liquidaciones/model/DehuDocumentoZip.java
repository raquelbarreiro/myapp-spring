package com.imatia.cividas.liquidaciones.model;

import javax.persistence.*;

@Entity
@Table(name = "dehu_documento_zip")
public class DehuDocumentoZip {

    @Id
    private String id;
    private String alfrescoId;

    private String nombre;
    @Transient
    private byte[] contenido;
    private String mimeType;

    @ManyToOne()
    @JoinColumn(name = "dehu_detalle_documento_id")
    private DehuDetalleDocumento dehuDetalleDocumentoId;

    public DehuDocumentoZip() {
    }

    public DehuDocumentoZip(String id, String nombre, byte[] contenido, String mimeType) {
        this.id = id;
        this.nombre = nombre;
        this.contenido = contenido;
        this.mimeType = mimeType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAlfrescoId() {
        return alfrescoId;
    }

    public void setAlfrescoId(String alfrescoId) {
        this.alfrescoId = alfrescoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public byte[] getContenido() {
        return contenido;
    }

    public void setContenido(byte[] contenido) {
        this.contenido = contenido;
    }

    public String getMimeType() {
        return mimeType;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public DehuDetalleDocumento getDehuDetalleDocumentoId() {
        return dehuDetalleDocumentoId;
    }

    public void setDehuDetalleDocumentoId(DehuDetalleDocumento dehuDetalleDocumentoId) {
        this.dehuDetalleDocumentoId = dehuDetalleDocumentoId;
    }
}
