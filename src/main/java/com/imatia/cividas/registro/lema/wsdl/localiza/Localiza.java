
package com.imatia.cividas.registro.lema.wsdl.localiza;

import java.math.BigInteger;
import java.time.LocalDateTime;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import javax.xml.datatype.XMLGregorianCalendar;

import com.imatia.cividas.registro.lema.common.LocalDateTimeAdaptator;
import com.imatia.cividas.registro.lema.common.TipoEnvioEnumAdaptator;
import com.imatia.cividas.registro.lema.wsdl.common.TipoEnvioEnum;


/**
 * <p>Clase Java para Localiza complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="Localiza"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="nifTitular" type="{http://administracion.gob.es/punto-unico-notificaciones/localiza}Nif" minOccurs="0"/&gt;
 *         &lt;element name="nifDestinatario" type="{http://administracion.gob.es/punto-unico-notificaciones/localiza}Nif" minOccurs="0"/&gt;
 *         &lt;element name="codigoDestino" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="fechaDesde" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="fechaHasta" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="tipoEnvio" type="{http://administracion.gob.es/punto-unico-notificaciones/localiza}TipoEnvio" minOccurs="0"/&gt;
 *         &lt;element name="opcionesLocaliza" type="{http://administracion.gob.es/punto-unico-notificaciones/localiza}Opciones" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Localiza", propOrder = {
    "nifTitular",
    "nifDestinatario",
    "codigoDestino",
    "fechaDesde",
    "fechaHasta",
    "tipoEnvio",
    "opcionesLocaliza"
})
@XmlRootElement(name = "Localiza")
public class Localiza {

    protected String nifTitular;
    protected String nifDestinatario;
    protected String codigoDestino;
	@XmlSchemaType(name = "dateTime")
    @XmlJavaTypeAdapter(type=XMLGregorianCalendar.class,value = LocalDateTimeAdaptator.class)
    protected LocalDateTime fechaDesde;
    @XmlSchemaType(name = "dateTime")
    @XmlJavaTypeAdapter(type=XMLGregorianCalendar.class,value = LocalDateTimeAdaptator.class)
    protected LocalDateTime fechaHasta;
    @XmlJavaTypeAdapter(type=BigInteger.class,value = TipoEnvioEnumAdaptator.class)
    protected TipoEnvioEnum tipoEnvio;
    protected Opciones opcionesLocaliza;

    /**
     * Obtiene el valor de la propiedad nifTitular.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNifTitular() {
        return nifTitular;
    }

    /**
     * Define el valor de la propiedad nifTitular.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNifTitular(String value) {
        this.nifTitular = value;
    }

    /**
     * Obtiene el valor de la propiedad nifDestinatario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNifDestinatario() {
        return nifDestinatario;
    }

    /**
     * Define el valor de la propiedad nifDestinatario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNifDestinatario(String value) {
        this.nifDestinatario = value;
    }

    /**
     * Obtiene el valor de la propiedad codigoDestino.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoDestino() {
        return codigoDestino;
    }

    /**
     * Define el valor de la propiedad codigoDestino.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoDestino(String value) {
        this.codigoDestino = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaDesde.
     * 
     * @return
     *     possible object is
     *     {@link LocalDateTime }
     *     
     */
    public LocalDateTime getFechaDesde() {
        return fechaDesde;
    }

    /**
     * Define el valor de la propiedad fechaDesde.
     * 
     * @param value
     *     allowed object is
     *     {@link LocalDateTime }
     *     
     */
    public void setFechaDesde(LocalDateTime value) {
        this.fechaDesde = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaHasta.
     * 
     * @return
     *     possible object is
     *     {@link LocalDateTime }
     *     
     */
    public LocalDateTime getFechaHasta() {
        return fechaHasta;
    }

    /**
     * Define el valor de la propiedad fechaHasta.
     * 
     * @param value
     *     allowed object is
     *     {@link LocalDateTime }
     *     
     */
    public void setFechaHasta(LocalDateTime value) {
        this.fechaHasta = value;
    }

    /**
     * Obtiene el valor de la propiedad tipoEnvio.
     * 
     * @return
     *     possible object is
     *     {@link TipoEnvioEnum }
     *     
     */
    public TipoEnvioEnum getTipoEnvio() {
        return tipoEnvio;
    }

    /**
     * Define el valor de la propiedad tipoEnvio.
     * 
     * @param value
     *     allowed object is
     *     {@link TipoEnvioEnum }
     *     
     */
    public void setTipoEnvio(TipoEnvioEnum value) {
        this.tipoEnvio = value;
    }

    /**
     * Obtiene el valor de la propiedad opcionesLocaliza.
     * 
     * @return
     *     possible object is
     *     {@link Opciones }
     *     
     */
    public Opciones getOpcionesLocaliza() {
        return opcionesLocaliza;
    }

    /**
     * Define el valor de la propiedad opcionesLocaliza.
     * 
     * @param value
     *     allowed object is
     *     {@link Opciones }
     *     
     */
    public void setOpcionesLocaliza(Opciones value) {
        this.opcionesLocaliza = value;
    }

}
