package com.imatia.cividas.liquidaciones.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAccesoReintentos;
import com.imatia.cividas.liquidaciones.repository.DehuRespuestaPeticionAccesoReintentosRepository;
import com.imatia.cividas.liquidaciones.service.DehuRespuestaPeticionAccesoReintentosService;

@Service
public class DehuRespuestaPeticionAccesoReintentosServiceImpl implements DehuRespuestaPeticionAccesoReintentosService {

    private final DehuRespuestaPeticionAccesoReintentosRepository repository;

//    @Autowired
    public DehuRespuestaPeticionAccesoReintentosServiceImpl(DehuRespuestaPeticionAccesoReintentosRepository repository) {
        this.repository = repository;
    }

    /**
     * Obtener todos los registros ordenado por tipo 'peticionAcceso'
     */
    @Override
    public List<DehuRespuestaPeticionAccesoReintentos> findAllTipoPeticionAcceso() {
        return repository.findAllByTipo(DehuRespuestaPeticionAcceso.TipoRespuestaPeticionAcceso.peticionAcceso.name());
    }
    
    /**
     * Obtener todos los registros ordenado por tipo 'consultaRealizadas'
     */
    @Override
    public List<DehuRespuestaPeticionAccesoReintentos> findAllTipoConsultaRealizadas() {
        return repository.findAllByTipo(DehuRespuestaPeticionAcceso.TipoRespuestaPeticionAcceso.consultaRealizadas.name());
    }
    
    /**
     * Obtener registro por identificador
     */
    @Override
    public Optional<DehuRespuestaPeticionAccesoReintentos> findByIdentificador(String identificador) {
        return repository.findByIdentificador(identificador);
    }
    
    /**
     * Crear nuevo registro 
     */
    @Override
    @Transactional
    public void save(DehuRespuestaPeticionAccesoReintentos entrada) {
    	Optional<DehuRespuestaPeticionAccesoReintentos> optional = repository.findByIdentificador(entrada.getIdentificador());
    	
    	if (!optional.isPresent()) {
    		
    		entrada.setNumReintentos(1);
    		repository.save(entrada);
    	}
    }

    /**
     * Actualizar el número de reintentos para un identificador 
     */
    @Override
    @Transactional
    public void updateNumReintentos(DehuRespuestaPeticionAccesoReintentos entrada) {
    	Optional<DehuRespuestaPeticionAccesoReintentos> optional = repository.findByIdentificador(entrada.getIdentificador());
    	
    	if (optional.isPresent()) {
    		
    		int nuevoNumReintentos = optional.get().getNumReintentos()+1;
    		repository.updateNumReintentosByIdentificador(entrada.getIdentificador(), nuevoNumReintentos);
    	}
    }

    /**
     * Eliminar registro por identificador 
     */
    @Override
    @Transactional
    public void deleteByIdentificador(String identificador) {
        repository.deleteByIdentificador(identificador);
    }
	
}