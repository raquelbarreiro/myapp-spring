package com.imatia.cividas.liquidaciones.model;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.imatia.cividas.liquidaciones.service.utils.ReplaceUtils;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.Envio;

@Entity
@Table(name = "dehu_respuesta_peticion_acceso")
public class DehuRespuestaPeticionAcceso {

	public enum TipoRespuestaPeticionAcceso {
		peticionAcceso, consultaRealizadas
	};

	@Id
	private String id;

	@ManyToOne
	@JoinColumn(name = "localiza_response")
	private DehuRespuestaLocaliza dehuRespuestaLocalizaId;

	private int code;

	@JoinColumn(name = "code_description")

	private String codeDescription;

	private String identificador;
	@Column(name = "codigo_origen")
	private BigInteger codigoOrigen;

	@Column(name = "fecha_evento")
	private LocalDateTime fechaEvento;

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

	@Column(name = "tipo")
	protected String tipo;

	@Column(name = "num_doc_xem")
	private Integer numDocXem;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "documento", referencedColumnName = "id")
	private DehuDetalleDocumento documento;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dehu_documento_acuse", referencedColumnName = "id")
	private DehuDocumentoAcuse dehuDocumentoAcuse;

	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "dehuRespuestaPeticionAccesoId")
	private Set<DehuAnexos> anexos;

	public DehuRespuestaPeticionAcceso() {
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public DehuRespuestaLocaliza getDehuRespuestaLocalizaId() {
		return dehuRespuestaLocalizaId;
	}

	public void setDehuRespuestaLocalizaId(DehuRespuestaLocaliza dehuRespuestaLocalizaId) {
		this.dehuRespuestaLocalizaId = dehuRespuestaLocalizaId;
	}

	public String getIdentificador() {
		return identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getCodeDescription() {
		return codeDescription;
	}

	public void setCodeDescription(String codeDescription) {
		this.codeDescription = codeDescription;
	}

	public BigInteger getCodigoOrigen() {
		return codigoOrigen;
	}

	public void setCodigoOrigen(BigInteger codigoOrigen) {
		this.codigoOrigen = codigoOrigen;
	}

	public LocalDateTime getFechaEvento() {
		return fechaEvento;
	}

	public void setFechaEvento(LocalDateTime fechaEvento) {
		this.fechaEvento = fechaEvento;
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

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public DehuDetalleDocumento getDocumento() {
		return documento;
	}

	public void setDocumento(DehuDetalleDocumento documento) {
		this.documento = documento;
	}

	public Set<DehuAnexos> getAnexos() {
		if (anexos == null) {
			return new HashSet<>();
		}
		return anexos;
	}

	public void setAnexos(Set<DehuAnexos> anexos) {
		this.anexos = anexos;
	}

	public DehuDocumentoAcuse getDehuDocumentoAcuse() {
		return dehuDocumentoAcuse;
	}

	public void setDehuDocumentoAcuse(DehuDocumentoAcuse dehuDocumentoAcuse) {
		this.dehuDocumentoAcuse = dehuDocumentoAcuse;
	}

	public Integer getNumDocXem() {
		return numDocXem;
	}

	public void setNumDocXem(Integer numDocXem) {
		this.numDocXem = numDocXem;
	}

	public static void updateRequestResponseWithDataFromEnvio(DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso,
			Envio envio) {
		dehuRespuestaPeticionAcceso.setConcepto(ReplaceUtils.normalizarComillas(envio.getConcepto()));
		dehuRespuestaPeticionAcceso.setDescripcion(ReplaceUtils.normalizarComillas(envio.getDescripcion()));
		dehuRespuestaPeticionAcceso.setCodigoOrganismoEmisor(envio.getOrganismoEmisor().getCodigoOrganismo());
		dehuRespuestaPeticionAcceso.setNombreOrganismoEmisor(envio.getOrganismoEmisor().getNombreOrganismo());
		dehuRespuestaPeticionAcceso.setNifOrganismoEmisor(envio.getOrganismoEmisor().getNifOrganismo());
		dehuRespuestaPeticionAcceso.setCodigoOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getCodigoOrganismo());
		dehuRespuestaPeticionAcceso.setNombreOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getNombreOrganismo());
		dehuRespuestaPeticionAcceso.setNifOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getNifOrganismo());
		dehuRespuestaPeticionAcceso.setFechaPuestaDisposicion(envio.getFechaPuestaDisposicion());
		dehuRespuestaPeticionAcceso.setTipoDeEnvio(envio.getTipoEnvio().name());
		dehuRespuestaPeticionAcceso.setNifTitular(envio.getTitular().getNifTitular());
		dehuRespuestaPeticionAcceso.setNombreTitular(envio.getTitular().getNombreTitular());
		dehuRespuestaPeticionAcceso.setVinculo(envio.getVinculo().name());		
	}

	public static void updateRequestResponseWithDataFromEnvioRealizadas(
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso,
			com.imatia.cividas.registro.lema.wsdl.localizarealizadas.Envio envio) {
		dehuRespuestaPeticionAcceso.setConcepto(ReplaceUtils.normalizarComillas(envio.getConcepto()));
		dehuRespuestaPeticionAcceso.setDescripcion(ReplaceUtils.normalizarComillas(envio.getDescripcion()));
		dehuRespuestaPeticionAcceso.setCodigoOrganismoEmisor(envio.getOrganismoEmisor().getCodigoOrganismo());
		dehuRespuestaPeticionAcceso.setNombreOrganismoEmisor(envio.getOrganismoEmisor().getNombreOrganismo());
		dehuRespuestaPeticionAcceso.setNifOrganismoEmisor(envio.getOrganismoEmisor().getNifOrganismo());
		dehuRespuestaPeticionAcceso.setCodigoOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getCodigoOrganismo());
		dehuRespuestaPeticionAcceso.setNombreOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getNombreOrganismo());
		dehuRespuestaPeticionAcceso.setNifOrganismoEmisorRaiz(envio.getOrganismoEmisorRaiz().getNifOrganismo());
		dehuRespuestaPeticionAcceso.setFechaPuestaDisposicion(envio.getFechaPuestaDisposicion());
		dehuRespuestaPeticionAcceso.setTipoDeEnvio(envio.getTipoEnvio().name());
		dehuRespuestaPeticionAcceso.setNifTitular(envio.getTitular().getNifTitular());
		dehuRespuestaPeticionAcceso.setNombreTitular(envio.getTitular().getNombreTitular());
		dehuRespuestaPeticionAcceso.setVinculo(envio.getVinculo().name());
	}
}
