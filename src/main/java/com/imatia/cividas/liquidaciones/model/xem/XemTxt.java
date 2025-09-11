package com.imatia.cividas.liquidaciones.model.xem;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "txt")
public class XemTxt {

    @Id
    @Column(name = "id_txt")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTxt;
    private Integer nexp;
    private Integer unr = 0;
    private Integer tram;
    private String firma;
    private Date fecha;
    @Column(name = "id_doc")
    private String idDoc;

    @Column(name = "id_doc_firmado")
    private String idDocFirmado;


    public XemTxt() {
    }

    public Long getIdTxt() {
        return idTxt;
    }

    public void setIdTxt(Long idTxt) {
        this.idTxt = idTxt;
    }

    public Integer getNexp() {
        return nexp;
    }

    public void setNexp(Integer nexp) {
        this.nexp = nexp;
    }

    public Integer getUnr() {
        return unr;
    }

    public void setUnr(Integer unr) {
        this.unr = unr;
    }

    public Integer getTram() {
        return tram;
    }

    public void setTram(Integer tram) {
        this.tram = tram;
    }

    public String getFirma() {
        return firma;
    }

    public void setFirma(String firma) {
        this.firma = firma;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getIdDoc() {
        return idDoc;
    }

    public void setIdDoc(String idDoc) {
        this.idDoc = idDoc;
    }

    public String getIdDocFirmado() {
        return idDocFirmado;
    }

    public void setIdDocFirmado(String idDocFirmado) {
        this.idDocFirmado = idDocFirmado;
    }
}
