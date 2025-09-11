package com.imatia.cividas.liquidaciones.service.impl;

import com.imatia.cividas.liquidaciones.service.DehuRespuestaLocalizaService;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaLocaliza;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaLocaliza.TipoRespuestaLocaliza;
import com.imatia.cividas.liquidaciones.repository.DehuRespuestaLocalizaRepository;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.localizarealizadas.RespuestaLocalizaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.RespuestaLocaliza;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.UUID;

@Service
public class DehuRespuestaLocalizaServiceImpl implements DehuRespuestaLocalizaService {

    private DehuRespuestaLocalizaRepository repository;

    @Autowired
    public DehuRespuestaLocalizaServiceImpl(DehuRespuestaLocalizaRepository repository) {
        this.repository = repository;
    }

    @Override
    public DehuRespuestaLocaliza create(ResponseDehuData<RespuestaLocaliza> localiza) {
        DehuRespuestaLocaliza dehuRespuestaLocaliza = new DehuRespuestaLocaliza();
        RespuestaLocaliza respuestaLocaliza = localiza.getSpecificStateData();

        dehuRespuestaLocaliza.setId(UUID.randomUUID().toString());
        dehuRespuestaLocaliza.setCode(Integer.parseInt(localiza.getCommonServiceData().getCode()));
        dehuRespuestaLocaliza.setDescripcionCodigo(localiza.getCommonServiceData().getDescription());
        dehuRespuestaLocaliza.setDescripcionRespuesta(respuestaLocaliza.getDescripcionRespuesta());
        dehuRespuestaLocaliza.setNifPeticion(respuestaLocaliza.getNifPeticion());
        dehuRespuestaLocaliza.setDehuRespuestaPeticionAccesos(new HashSet<>());
        dehuRespuestaLocaliza.setFechaSolicitud(LocalDateTime.now());
        dehuRespuestaLocaliza.setTipo(TipoRespuestaLocaliza.localiza.toString());

        return repository.save(dehuRespuestaLocaliza);
    }

    @Override
    public void createErrorCase(ResponseDehuData<? extends Object> localiza) {
        DehuRespuestaLocaliza dehuRespuestaLocaliza = new DehuRespuestaLocaliza();

        dehuRespuestaLocaliza.setId(UUID.randomUUID().toString());

        dehuRespuestaLocaliza.setCode(Integer.parseInt(localiza.getCommonServiceData().getCode()));
        dehuRespuestaLocaliza.setDescripcionCodigo(localiza.getCommonServiceData().getDescription());
        dehuRespuestaLocaliza.setFechaSolicitud(LocalDateTime.now());
        
        dehuRespuestaLocaliza.setTipo(TipoRespuestaLocaliza.localiza.toString());
        if(localiza.getSpecificStateData() instanceof RespuestaLocalizaRealizadas) {

        	dehuRespuestaLocaliza.setTipo(TipoRespuestaLocaliza.localizaRealizadas.toString());
        }
        repository.save(dehuRespuestaLocaliza);
    }

	@Override
	public DehuRespuestaLocaliza createRealizadas(ResponseDehuData<RespuestaLocalizaRealizadas> localizaRealizadas) {
		
		DehuRespuestaLocaliza dehuRespuestaLocaliza = new DehuRespuestaLocaliza();
		RespuestaLocalizaRealizadas respuestaLocalizaRealizadas = localizaRealizadas.getSpecificStateData();

        dehuRespuestaLocaliza.setId(UUID.randomUUID().toString());
        dehuRespuestaLocaliza.setCode(Integer.parseInt(localizaRealizadas.getCommonServiceData().getCode()));
        dehuRespuestaLocaliza.setDescripcionCodigo(localizaRealizadas.getCommonServiceData().getDescription());
        dehuRespuestaLocaliza.setDescripcionRespuesta(respuestaLocalizaRealizadas.getDescripcionRespuesta());
        dehuRespuestaLocaliza.setNifPeticion(respuestaLocalizaRealizadas.getNifPeticion());
        dehuRespuestaLocaliza.setDehuRespuestaPeticionAccesos(new HashSet<>());
        dehuRespuestaLocaliza.setFechaSolicitud(LocalDateTime.now());
        dehuRespuestaLocaliza.setTipo(TipoRespuestaLocaliza.localizaRealizadas.toString());

        return repository.save(dehuRespuestaLocaliza);
	}

}
