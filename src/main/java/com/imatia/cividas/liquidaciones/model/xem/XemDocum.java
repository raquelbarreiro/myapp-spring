package com.imatia.cividas.liquidaciones.model.xem;


import org.springframework.beans.factory.annotation.Value;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "docum")
public class XemDocum {

    @Id
    @Column(name = "docum")
    private Integer docum;

    @Column(name = "nexp")
    private Integer nexp;

    @Column(name = "unr")
    private Short unr = 0;

    @Column(name = "serreg", length = 3)
    //Almacenamos en el campo serreg el valor 904 para distinguir el origen de los documentos 
    private String serreg = "904";

    @Column(name = "orden")
    private Short orden = 0;

    @Column(name = "dni", length = 15)
    private String dni;

    @Column(name = "ape_inter", length = 70)
    private String apeInter;

    @Column(name = "domicilio", length = 50)
    private String domicilio = "DESCONOCIDO";

    @Column(name = "num")
    private Short num = 0;

    @Column(name = "localidad", length = 100)
    private String localidad = "DESCONOCIDA";

    @Column(name = "asunto")
    private String asunto;

    @Column(name = "asun_num")
    private Short asunNum;

    @Column(name = "fecreg")
    @Temporal(TemporalType.DATE)
    private Date fecreg;

    @Column(name = "fecgrab")
    @Temporal(TemporalType.DATE)
    private Date fecgrab;

    @Column(name = "horgrab", length = 5)
    private String horgrab;

    @Column(name = "cod_postal")
    private Integer codPostal = 0;

    @Column(name = "decreto_servicio")
    @Value("${xem.servicioDestino}")
    private Short decretoServicio;

    @Column(name = "decreto_usuario")
    private String decretoUsuario;

    @Column(name = "asunto_extend")
    private String asuntoExtend;

    @Column(name = "numreg")
    private String numreg;

    public XemDocum() {
    }

    public Integer getDocum() {
        return docum;
    }

    public void setDocum(Integer docum) {
        this.docum = docum;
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

    public String getSerreg() {
        return serreg;
    }

    public void setSerreg(String serreg) {
        this.serreg = serreg;
    }

    public Short getOrden() {
        return orden;
    }

    public void setOrden(Short orden) {
        this.orden = orden;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getApeInter() {
        return apeInter;
    }

    public void setApeInter(String apeInter) {
        this.apeInter = apeInter;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public Short getNum() {
        return num;
    }

    public void setNum(Short num) {
        this.num = num;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public Short getAsunNum() {
        return asunNum;
    }

    public void setAsunNum(Short asunNum) {
        this.asunNum = asunNum;
    }

    public Date getFecreg() {
        return fecreg;
    }

    public void setFecreg(Date fecreg) {
        this.fecreg = fecreg;
    }

    public Date getFecgrab() {
        return fecgrab;
    }

    public void setFecgrab(Date fecgrab) {
        this.fecgrab = fecgrab;
    }

    public String getHorgrab() {
        return horgrab;
    }

    public void setHorgrab(String horgrab) {
        this.horgrab = horgrab;
    }

    public Integer getCodPostal() {
        return codPostal;
    }

    public void setCodPostal(Integer codPostal) {
        this.codPostal = codPostal;
    }

    public Short getDecretoServicio() {
        return decretoServicio;
    }

    public void setDecretoServicio(Short decretoServicio) {
        this.decretoServicio = decretoServicio;
    }

    public String getDecretoUsuario() {
        return decretoUsuario;
    }

    public void setDecretoUsuario(String decretoUsuario) {
        this.decretoUsuario = decretoUsuario;
    }

    public String getAsuntoExtend() {
        return asuntoExtend;
    }

    public void setAsuntoExtend(String asuntoExtend) {
        this.asuntoExtend = asuntoExtend;
    }

    public String getNumreg() {
        return numreg;
    }

    public void setNumreg(String numreg) {
        this.numreg = numreg;
    }
}
