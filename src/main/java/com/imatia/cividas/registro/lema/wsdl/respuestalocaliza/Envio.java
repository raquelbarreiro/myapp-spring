
package com.imatia.cividas.registro.lema.wsdl.respuestalocaliza;

import java.math.BigInteger;
import java.time.LocalDateTime;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import javax.xml.datatype.XMLGregorianCalendar;

import com.imatia.cividas.registro.lema.common.LocalDateTimeAdaptator;
import com.imatia.cividas.registro.lema.common.TipoEnvioEnumAdaptator;
import com.imatia.cividas.registro.lema.common.VinculoEnumAdaptator;
import com.imatia.cividas.registro.lema.wsdl.common.TipoEnvioEnum;
import com.imatia.cividas.registro.lema.wsdl.common.VinculoEnum;


/**
 * <p>Clase Java para Envio complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="Envio"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="identificador" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="codigoOrigen" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *         &lt;element name="concepto"&gt;
 *           &lt;simpleType&gt;
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *               &lt;whiteSpace value="preserve"/&gt;
 *               &lt;maxLength value="255"/&gt;
 *             &lt;/restriction&gt;
 *           &lt;/simpleType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="descripcion" minOccurs="0"&gt;
 *           &lt;simpleType&gt;
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *               &lt;whiteSpace value="preserve"/&gt;
 *               &lt;maxLength value="1000"/&gt;
 *             &lt;/restriction&gt;
 *           &lt;/simpleType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="organismoEmisor" type="{http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza}Organismo"/&gt;
 *         &lt;element name="organismoEmisorRaiz" type="{http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza}Organismo"/&gt;
 *         &lt;element name="fechaPuestaDisposicion" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="tipoEnvio" type="{http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza}TipoEnvio"/&gt;
 *         &lt;element name="vinculo" type="{http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza}Vinculo"/&gt;
 *         &lt;element name="titular" type="{http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza}Persona"/&gt;
 *         &lt;element name="metadatosPublicos" minOccurs="0"&gt;
 *           &lt;simpleType&gt;
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *               &lt;whiteSpace value="preserve"/&gt;
 *               &lt;maxLength value="255"/&gt;
 *             &lt;/restriction&gt;
 *           &lt;/simpleType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="opcionesEnvio" type="{http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza}Opciones" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Envio", propOrder = {
    "identificador",
    "codigoOrigen",
    "concepto",
    "descripcion",
    "organismoEmisor",
    "organismoEmisorRaiz",
    "fechaPuestaDisposicion",
    "tipoEnvio",
    "vinculo",
    "titular",
    "metadatosPublicos",
    "opcionesEnvio"
})
public class Envio {

    @XmlElement(required = true)
    protected String identificador;
    @XmlElement(required = true)
    protected BigInteger codigoOrigen;
    @XmlElement(required = true)
    protected String concepto;
    protected String descripcion;
    @XmlElement(required = true)
    protected Organismo organismoEmisor;
    @XmlElement(required = true)
    protected Organismo organismoEmisorRaiz;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    @XmlJavaTypeAdapter(type=XMLGregorianCalendar.class,value = LocalDateTimeAdaptator.class)
    protected LocalDateTime fechaPuestaDisposicion;
    @XmlElement(required = true)
    @XmlJavaTypeAdapter(type=BigInteger.class,value = TipoEnvioEnumAdaptator.class)
    protected TipoEnvioEnum tipoEnvio;
    @XmlElement(required = true)
    @XmlJavaTypeAdapter(type=BigInteger.class,value = VinculoEnumAdaptator.class)
    protected VinculoEnum vinculo;
    @XmlElement(required = true)
    protected Persona titular;
    protected String metadatosPublicos;
    protected Opciones opcionesEnvio;

    /**
     * Obtiene el valor de la propiedad identificador.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Define el valor de la propiedad identificador.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentificador(String value) {
        this.identificador = value;
    }

    /**
     * Obtiene el valor de la propiedad codigoOrigen.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCodigoOrigen() {
        return codigoOrigen;
    }

    /**
     * Define el valor de la propiedad codigoOrigen.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCodigoOrigen(BigInteger value) {
        this.codigoOrigen = value;
    }

    /**
     * Obtiene el valor de la propiedad concepto.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConcepto() {
        return concepto;
    }

    /**
     * Define el valor de la propiedad concepto.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConcepto(String value) {
        this.concepto = value;
    }

    /**
     * Obtiene el valor de la propiedad descripcion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Define el valor de la propiedad descripcion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcion(String value) {
        this.descripcion = value;
    }

    /**
     * Obtiene el valor de la propiedad organismoEmisor.
     * 
     * @return
     *     possible object is
     *     {@link Organismo }
     *     
     */
    public Organismo getOrganismoEmisor() {
        return organismoEmisor;
    }

    /**
     * Define el valor de la propiedad organismoEmisor.
     * 
     * @param value
     *     allowed object is
     *     {@link Organismo }
     *     
     */
    public void setOrganismoEmisor(Organismo value) {
        this.organismoEmisor = value;
    }

    /**
     * Obtiene el valor de la propiedad organismoEmisorRaiz.
     * 
     * @return
     *     possible object is
     *     {@link Organismo }
     *     
     */
    public Organismo getOrganismoEmisorRaiz() {
        return organismoEmisorRaiz;
    }

    /**
     * Define el valor de la propiedad organismoEmisorRaiz.
     * 
     * @param value
     *     allowed object is
     *     {@link Organismo }
     *     
     */
    public void setOrganismoEmisorRaiz(Organismo value) {
        this.organismoEmisorRaiz = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaPuestaDisposicion.
     * 
     * @return
     *     possible object is
     *     {@link LocalDateTime }
     *     
     */
    public LocalDateTime getFechaPuestaDisposicion() {
        return fechaPuestaDisposicion;
    }

    /**
     * Define el valor de la propiedad fechaPuestaDisposicion.
     * 
     * @param value
     *     allowed object is
     *     {@link LocalDateTime }
     *     
     */
    public void setFechaPuestaDisposicion(LocalDateTime value) {
        this.fechaPuestaDisposicion = value;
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
     * Obtiene el valor de la propiedad vinculo.
     * 
     * @return
     *     possible object is
     *     {@link VinculoEnum }
     *     
     */
    public VinculoEnum getVinculo() {
        return vinculo;
    }

    /**
     * Define el valor de la propiedad vinculo.
     * 
     * @param value
     *     allowed object is
     *     {@link VinculoEnum }
     *     
     */
    public void setVinculo(VinculoEnum value) {
        this.vinculo = value;
    }

    /**
     * Obtiene el valor de la propiedad titular.
     * 
     * @return
     *     possible object is
     *     {@link Persona }
     *     
     */
    public Persona getTitular() {
        return titular;
    }

    /**
     * Define el valor de la propiedad titular.
     * 
     * @param value
     *     allowed object is
     *     {@link Persona }
     *     
     */
    public void setTitular(Persona value) {
        this.titular = value;
    }

    /**
     * Obtiene el valor de la propiedad metadatosPublicos.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMetadatosPublicos() {
        return metadatosPublicos;
    }

    /**
     * Define el valor de la propiedad metadatosPublicos.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMetadatosPublicos(String value) {
        this.metadatosPublicos = value;
    }

    /**
     * Obtiene el valor de la propiedad opcionesEnvio.
     * 
     * @return
     *     possible object is
     *     {@link Opciones }
     *     
     */
    public Opciones getOpcionesEnvio() {
        return opcionesEnvio;
    }

    /**
     * Define el valor de la propiedad opcionesEnvio.
     * 
     * @param value
     *     allowed object is
     *     {@link Opciones }
     *     
     */
    public void setOpcionesEnvio(Opciones value) {
        this.opcionesEnvio = value;
    }

}
