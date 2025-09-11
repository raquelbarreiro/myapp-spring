package com.imatia.cividas.liquidaciones.model;

import com.imatia.cividas.registro.lema.wsdl.common.TipoEnvioEnum;

/**
 * Clase que contiene los datos para mostrar en el email de una
 * notificación/comunicación recibida correctamente
 * 
 * @author jaime.pineiro
 *
 */
public class SuccessfullNotificationForEmail {

	private TipoEnvioEnum tipoDeEnvio;
	private String identificadorDehu;
	private Integer identificadorXem;

	public SuccessfullNotificationForEmail(TipoEnvioEnum tipoDeEnvio, String identificadorDehu,
			Integer identificadorXem) {
		super();
		this.tipoDeEnvio = tipoDeEnvio;
		this.identificadorDehu = identificadorDehu;
		this.identificadorXem = identificadorXem;
	}

	public TipoEnvioEnum getTipoDeEnvio() {
		return tipoDeEnvio;
	}

	public void setTipoDeEnvio(TipoEnvioEnum tipoDeEnvio) {
		this.tipoDeEnvio = tipoDeEnvio;
	}

	public String getIdentificadorDehu() {
		return identificadorDehu;
	}

	public void setIdentificadorDehu(String identificadorDehu) {
		this.identificadorDehu = identificadorDehu;
	}

	public Integer getIdentificadorXem() {
		return identificadorXem;
	}

	public void setIdentificadorXem(Integer identificadorXem) {
		this.identificadorXem = identificadorXem;
	}

}
