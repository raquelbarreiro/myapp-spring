
package com.imatia.cividas.registro.lema.wsdl.respuestalocaliza;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaLocaliza complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RespuestaLocaliza"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="codigoRespuesta" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="descripcionRespuesta" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="nifPeticion"&gt;
 *           &lt;simpleType&gt;
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *               &lt;maxLength value="9"/&gt;
 *             &lt;/restriction&gt;
 *           &lt;/simpleType&gt;
 *         &lt;/element&gt;
 *         &lt;element name="envios" type="{http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza}Envios" minOccurs="0"/&gt;
 *         &lt;element name="hayMasResultados" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="opcionesRespuestaLocaliza" type="{http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza}Opciones" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaLocaliza", propOrder = {
    "codigoRespuesta",
    "descripcionRespuesta",
    "nifPeticion",
    "envios",
    "hayMasResultados",
    "opcionesRespuestaLocaliza"
})
@XmlRootElement(name = "RespuestaLocaliza")
public class RespuestaLocaliza {

    @XmlElement(required = true)
    protected String codigoRespuesta;
    @XmlElement(required = true)
    protected String descripcionRespuesta;
    @XmlElement(required = true)
    protected String nifPeticion;
    protected Envios envios;
    protected boolean hayMasResultados;
    protected Opciones opcionesRespuestaLocaliza;

    /**
     * Obtiene el valor de la propiedad codigoRespuesta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoRespuesta() {
        return codigoRespuesta;
    }

    /**
     * Define el valor de la propiedad codigoRespuesta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoRespuesta(String value) {
        this.codigoRespuesta = value;
    }

    /**
     * Obtiene el valor de la propiedad descripcionRespuesta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionRespuesta() {
        return descripcionRespuesta;
    }

    /**
     * Define el valor de la propiedad descripcionRespuesta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcionRespuesta(String value) {
        this.descripcionRespuesta = value;
    }

    /**
     * Obtiene el valor de la propiedad nifPeticion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNifPeticion() {
        return nifPeticion;
    }

    /**
     * Define el valor de la propiedad nifPeticion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNifPeticion(String value) {
        this.nifPeticion = value;
    }

    /**
     * Obtiene el valor de la propiedad envios.
     * 
     * @return
     *     possible object is
     *     {@link Envios }
     *     
     */
    public Envios getEnvios() {
        return envios;
    }

    /**
     * Define el valor de la propiedad envios.
     * 
     * @param value
     *     allowed object is
     *     {@link Envios }
     *     
     */
    public void setEnvios(Envios value) {
        this.envios = value;
    }

    /**
     * Obtiene el valor de la propiedad hayMasResultados.
     * 
     */
    public boolean isHayMasResultados() {
        return hayMasResultados;
    }

    /**
     * Define el valor de la propiedad hayMasResultados.
     * 
     */
    public void setHayMasResultados(boolean value) {
        this.hayMasResultados = value;
    }

    /**
     * Obtiene el valor de la propiedad opcionesRespuestaLocaliza.
     * 
     * @return
     *     possible object is
     *     {@link Opciones }
     *     
     */
    public Opciones getOpcionesRespuestaLocaliza() {
        return opcionesRespuestaLocaliza;
    }

    /**
     * Define el valor de la propiedad opcionesRespuestaLocaliza.
     * 
     * @param value
     *     allowed object is
     *     {@link Opciones }
     *     
     */
    public void setOpcionesRespuestaLocaliza(Opciones value) {
        this.opcionesRespuestaLocaliza = value;
    }

}
