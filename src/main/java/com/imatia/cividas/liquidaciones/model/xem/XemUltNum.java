package com.imatia.cividas.liquidaciones.model.xem;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ult_num")
public class XemUltNum {

    private Integer nexp;

    @Id
    private Integer unr;

    public XemUltNum() {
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
}
