package com.imatia.cividas.liquidaciones.model;

import java.math.BigInteger;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "dehu_respuesta_peticion_acceso_reintentos")
public class DehuRespuestaPeticionAccesoReintentos {

	@Id
	private String identificador;

	@Column(name = "tipo")
	protected String tipo;
	
	@Column(name = "num_reintentos")
	private Integer numReintentos;

	
	@ManyToOne
	@JoinColumn(name = "localiza_response")
	private DehuRespuestaLocaliza dehuRespuestaLocalizaId;

	@Column(name = "codigo_origen")
	private BigInteger codigoOrigen;
	private String concepto;
	private String descripcion;
	@Column(name = "codigo_organismo_emisor")
	private String codigoOrganismoEmisor;
	@Column(name = "nombre_organismo_emisor")
	private String nombreOrganismoEmisor;
	@Column(name = "nif_organismo_emisor")
	private String nifOrganismoEmisor;
	@Column(name = "codigo_organismo_emisor_raiz")
	private String codigoOrganismoEmisorRaiz;
	@Column(name = "nombre_organismo_emisor_raiz")
	private String nombreOrganismoEmisorRaiz;
	@Column(name = "nif_organismo_emisor_raiz")
	private String nifOrganismoEmisorRaiz;
	@Column(name = "fecha_puesta_disposicion")
	private LocalDateTime fechaPuestaDisposicion;
	@Column(name = "tipo_de_envio")
	private String tipoDeEnvio;
	@Column(name = "nif_titular")
	private String nifTitular;
	@Column(name = "nombre_titular")
	private String nombreTitular;
	private String vinculo;

	public DehuRespuestaPeticionAccesoReintentos() {
	}

	public String getIdentificador() {
		return identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Integer getNumReintentos() {
		return numReintentos;
	}

	public void setNumReintentos(Integer numReintentos) {
		this.numReintentos = numReintentos;
	}

	public DehuRespuestaLocaliza getDehuRespuestaLocalizaId() {
		return dehuRespuestaLocalizaId;
	}

	public void setDehuRespuestaLocalizaId(DehuRespuestaLocaliza dehuRespuestaLocalizaId) {
		this.dehuRespuestaLocalizaId = dehuRespuestaLocalizaId;
	}

	public BigInteger getCodigoOrigen() {
		return codigoOrigen;
	}

	public void setCodigoOrigen(BigInteger codigoOrigen) {
		this.codigoOrigen = codigoOrigen;
	}

	public String getConcepto() {
		return concepto;
	}

	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCodigoOrganismoEmisor() {
		return codigoOrganismoEmisor;
	}

	public void setCodigoOrganismoEmisor(String codigoOrganismoEmisor) {
		this.codigoOrganismoEmisor = codigoOrganismoEmisor;
	}

	public String getNombreOrganismoEmisor() {
		return nombreOrganismoEmisor;
	}

	public void setNombreOrganismoEmisor(String nombreOrganismoEmisor) {
		this.nombreOrganismoEmisor = nombreOrganismoEmisor;
	}

	public String getNifOrganismoEmisor() {
		return nifOrganismoEmisor;
	}

	public void setNifOrganismoEmisor(String nifOrganismoEmisor) {
		this.nifOrganismoEmisor = nifOrganismoEmisor;
	}

	public String getCodigoOrganismoEmisorRaiz() {
		return codigoOrganismoEmisorRaiz;
	}

	public void setCodigoOrganismoEmisorRaiz(String codigoOrganismoEmisorRaiz) {
		this.codigoOrganismoEmisorRaiz = codigoOrganismoEmisorRaiz;
	}

	public String getNombreOrganismoEmisorRaiz() {
		return nombreOrganismoEmisorRaiz;
	}

	public void setNombreOrganismoEmisorRaiz(String nombreOrganismoEmisorRaiz) {
		this.nombreOrganismoEmisorRaiz = nombreOrganismoEmisorRaiz;
	}

	public String getNifOrganismoEmisorRaiz() {
		return nifOrganismoEmisorRaiz;
	}

	public void setNifOrganismoEmisorRaiz(String nifOrganismoEmisorRaiz) {
		this.nifOrganismoEmisorRaiz = nifOrganismoEmisorRaiz;
	}

	public LocalDateTime getFechaPuestaDisposicion() {
		return fechaPuestaDisposicion;
	}

	public void setFechaPuestaDisposicion(LocalDateTime fechaPuestaDisposicion) {
		this.fechaPuestaDisposicion = fechaPuestaDisposicion;
	}

	public String getTipoDeEnvio() {
		return tipoDeEnvio;
	}

	public void setTipoDeEnvio(String tipoDeEnvio) {
		this.tipoDeEnvio = tipoDeEnvio;
	}

	public String getNifTitular() {
		return nifTitular;
	}

	public void setNifTitular(String nifTitular) {
		this.nifTitular = nifTitular;
	}

	public String getNombreTitular() {
		return nombreTitular;
	}

	public void setNombreTitular(String nombreTitular) {
		this.nombreTitular = nombreTitular;
	}

	public String getVinculo() {
		return vinculo;
	}

	public void setVinculo(String vinculo) {
		this.vinculo = vinculo;
	}
	
}
