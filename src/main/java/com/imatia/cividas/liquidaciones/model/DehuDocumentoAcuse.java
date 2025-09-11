package com.imatia.cividas.liquidaciones.model;

import javax.persistence.*;

@Entity
@Table(name = "dehu_documento_acuse")
public class DehuDocumentoAcuse {

    @Id
    private String id;

    private String idAlfresco;

    public DehuDocumentoAcuse() {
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

    public void setIdAlfresco(String idAlfresco) {
        this.idAlfresco = idAlfresco;
    }

}
