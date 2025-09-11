package com.imatia.cividas.liquidaciones.model.xem;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "tramit")
public class XemTramit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer nexp;
    private Short unr = 0;
    private int numtram;
    private Date fectram;
    private String seract;
    private String servicio;
    private String tipo = "RXE";
    private String subtipo;

    private Long idTxt;
    private Date hora;

    public XemTramit() {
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

    public int getNumtram() {
        return numtram;
    }

    public void setNumtram(int numtram) {
        this.numtram = numtram;
    }

    public Date getFectram() {
        return fectram;
    }

    public void setFectram(Date fectram) {
        this.fectram = fectram;
    }

    public String getSeract() {
        return seract;
    }

    public void setSeract(String seract) {
        this.seract = seract;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getSubtipo() {
        return subtipo;
    }

    public void setSubtipo(String subtipo) {
        this.subtipo = subtipo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdTxt() {
        return idTxt;
    }

    public void setIdTxt(Long id_txt) {
        this.idTxt = id_txt;
    }

    public Date getHora() {
        return hora;
    }

    public void setHora(Date hora) {
        this.hora = hora;
    }
}
