package com.imatia.cividas.liquidaciones.model.xem;

import org.springframework.beans.factory.annotation.Value;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "exped")
public class XemExped {

    @Id
    private Integer nexp;
    private Short unr = 0;
    private Date fecexp;
    private String tipexp = "DOC";

    @Value("${xem.servicioDestino}")
    private String ahoraEn;

    private Date desde;

    public XemExped() {
    }

    public Integer getNexp() {
        return nexp;
    }

    public void setNexp(Integer nexp) {
        this.nexp = nexp;
    }

    public Short getUnr() {
        return unr;
    }

    public void setUnr(Short unr) {
        this.unr = unr;
    }

    public Date getFecexp() {
        return fecexp;
    }

    public void setFecexp(Date fecexp) {
        this.fecexp = fecexp;
    }

    public String getTipexp() {
        return tipexp;
    }

    public void setTipexp(String tipexp) {
        this.tipexp = tipexp;
    }

    public String getAhoraEn() {
        return ahoraEn;
    }

    public void setAhoraEn(String ahoraEn) {
        this.ahoraEn = ahoraEn;
    }

    public Date getDesde() {
        return desde;
    }

    public void setDesde(Date desde) {
        this.desde = desde;
    }
}
