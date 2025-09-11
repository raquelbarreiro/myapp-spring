package com.imatia.cividas.liquidaciones.model.xem;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "ahora_en")
public class XemAhoraEn {

    private String alias;

    @Id
    private Integer nexp;
    private Short unr = 0;
    private Date enviado;

    public XemAhoraEn() {
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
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

    public Date getEnviado() {
        return enviado;
    }

    public void setEnviado(Date enviado) {
        this.enviado = enviado;
    }
}
