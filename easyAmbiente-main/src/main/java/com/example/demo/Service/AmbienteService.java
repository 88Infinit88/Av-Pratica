package com.example.demo.Service;

import com.example.demo.DTO.AmbienteDTO;
import com.example.demo.Entity.Ambiente;
import com.example.demo.Entity.Recursos;
import com.example.demo.Repository.AmbienteRepository;
import com.example.demo.Repository.RecursosRepository;
import org.springframework.stereotype.Service;

@Service
public class AmbienteService extends BaseService<Ambiente, AmbienteDTO> {

    private final AmbienteRepository repository;
    private final RecursosRepository recursosRepository;

    protected AmbienteService(AmbienteRepository repository, RecursosRepository recursosRepository) {
        super(repository);
        this.repository = repository;
        this.recursosRepository = recursosRepository;
    }

    public void vincularRecurso(Long ambienteId, Long recursoId) {
        Ambiente ambiente = repository.findById(ambienteId)
                .orElseThrow(() -> new IllegalStateException("Ambiente não encontrado."));
        Recursos recurso = recursosRepository.findById(recursoId)
                .orElseThrow(() -> new IllegalStateException("Recurso não encontrado."));

        ambiente.getRecursos().add(recurso);
        repository.save(ambiente);
    }

    @Override
    public AmbienteDTO recursos(AmbienteDTO dto) {
        return null;
    }
}