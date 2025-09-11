package com.imatia.cividas.liquidaciones.model;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "dehu_detalle_documento")
public class DehuDetalleDocumento {

    @Id
    private String id;

    @OneToOne(mappedBy = "documento")
    private DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso;

    private int code;

    private String descripcionCodigo;

    private String nombre;

    @Column(name = "alfresco_id")
    private String alfrescoId;
    @Column(name = "hash_documento")
    private String hashDocumento;
    @Column(name = "algoritmo_hash_documento")
    private String algoritmoHashDocumento;
    private String mimeType;
    private String metadatos;
    @Column(name = "enlace_documento")
    private String enlaceDocumento;
    @Column(name = "referencia_documento")
    private String referenciaDocumento;
    @Column(name = "referencia_pdf_acuse")
    private String referenciaPdfAcuse;
    @Column(name = "csv_resguardo")
    private String csvResguardo;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "dehuDetalleDocumentoId")
    private Set<DehuDocumentoZip> dehuDocumentoZips;

    public DehuDetalleDocumento() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public DehuRespuestaPeticionAcceso getDehuRespuestaPeticionAcceso() {
        return dehuRespuestaPeticionAcceso;
    }

    public void setDehuRespuestaPeticionAcceso(DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso) {
        this.dehuRespuestaPeticionAcceso = dehuRespuestaPeticionAcceso;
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

    public void setDescripcionCodigo(String codeDescription) {
        this.descripcionCodigo = codeDescription;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAlfrescoId() {
        return alfrescoId;
    }

    public void setAlfrescoId(String alfrescoUrl) {
        this.alfrescoId = alfrescoUrl;
    }

    public String getHashDocumento() {
        return hashDocumento;
    }

    public void setHashDocumento(String hashDocumento) {
        this.hashDocumento = hashDocumento;
    }

    public String getAlgoritmoHashDocumento() {
        return algoritmoHashDocumento;
    }

    public void setAlgoritmoHashDocumento(String algoritmoHashDocumento) {
        this.algoritmoHashDocumento = algoritmoHashDocumento;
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

    public String getEnlaceDocumento() {
        return enlaceDocumento;
    }

    public void setEnlaceDocumento(String enlaceDocumento) {
        this.enlaceDocumento = enlaceDocumento;
    }

    public String getReferenciaDocumento() {
        return referenciaDocumento;
    }

    public void setReferenciaDocumento(String referenciaDocumento) {
        this.referenciaDocumento = referenciaDocumento;
    }

    public String getReferenciaPdfAcuse() {
        return referenciaPdfAcuse;
    }

    public void setReferenciaPdfAcuse(String referenciaPdfAcuse) {
        this.referenciaPdfAcuse = referenciaPdfAcuse;
    }

    public String getCsvResguardo() {
        return csvResguardo;
    }

    public void setCsvResguardo(String csvResguardo) {
        this.csvResguardo = csvResguardo;
    }

    public Set<DehuDocumentoZip> getDehuDocumentoZips() {
        if (dehuDocumentoZips == null) {
            return new HashSet<DehuDocumentoZip>();
        }
        return dehuDocumentoZips;
    }

    public void setDehuDocumentoZips(Set<DehuDocumentoZip> dehuDocumentoZips) {
        this.dehuDocumentoZips = dehuDocumentoZips;
    }
}
