package com.imatia.cividas.liquidaciones.model;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "dehu_ultima_ejecucion")
public class DehuUltimaEjecucion {

	@Id
	private LocalDateTime ultimaEjecucion;

	public LocalDateTime getUltimaEjecucion() {
		return ultimaEjecucion;
	}

	public void setUltimaEjecucion(LocalDateTime ultimaEjecucion) {
		this.ultimaEjecucion = ultimaEjecucion;
	}
}
