package com.imatia.cividas.liquidaciones.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "dehu_localiza_response")
public class DehuRespuestaLocaliza {

	public enum TipoRespuestaLocaliza { localiza, localizaRealizadas }; 
    @Id
    private String id;

    private int code;

    @Column(name = "descripcion_codigo")
    private String descripcionCodigo;

    @Column(name = "descripcion_respuesta")
    private String descripcionRespuesta;

    @Column(name = "nif_peticion")
    private String nifPeticion;

    @Column(name = "fecha_solicitud")
    protected LocalDateTime fechaSolicitud;
    
    @Column(name = "tipo")
    protected String tipo;


    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "dehuRespuestaLocalizaId")
    private Set<DehuRespuestaPeticionAcceso> dehuRespuestaPeticionAccesos;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void setDescripcionCodigo(String descripcionCodigo) {
        this.descripcionCodigo = descripcionCodigo;
    }

    public String getDescripcionRespuesta() {
        return descripcionRespuesta;
    }

    public void setDescripcionRespuesta(String descripcionRespuesta) {
        this.descripcionRespuesta = descripcionRespuesta;
    }

    public String getNifPeticion() {
        return nifPeticion;
    }

    public void setNifPeticion(String nifPeticion) {
        this.nifPeticion = nifPeticion;
    }

    public Set<DehuRespuestaPeticionAcceso> getDehuRespuestaPeticionAccesos() {
        return dehuRespuestaPeticionAccesos;
    }

    public void setDehuRespuestaPeticionAccesos(Set<DehuRespuestaPeticionAcceso> dehuRespuestaPeticionAccesos) {
        this.dehuRespuestaPeticionAccesos = dehuRespuestaPeticionAccesos;
    }

    public LocalDateTime getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDateTime fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
}
