package com.imatia.cividas.liquidaciones.model.xem;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "docum_interesados")
public class XemDocumInteresados {

    @Id
    private Integer docum;

    @Column(name = "id_sujeto")
    private String idSujeto;

    public XemDocumInteresados() {
    }

    public Integer getDocum() {
        return docum;
    }

    public void setDocum(Integer docum) {
        this.docum = docum;
    }

    public String getIdSujeto() {
        return idSujeto;
    }

    public void setIdSujeto(String id_sujeto) {
        this.idSujeto = id_sujeto;
    }
}
