package com.example.demo.Service;

import com.example.demo.DTO.RecursosDTO;
import com.example.demo.Entity.Recursos;
import com.example.demo.Repository.RecursosRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecursosServices extends BaseService<Recursos, RecursosDTO> {

    private final RecursosRepository repository;

    public RecursosServices(RecursosRepository repository) {
        super(repository);
        this.repository = repository;
    }

    // Método para buscar todos os recursos
    public List<Recursos> listarTodos() {
        return repository.findAll();
    }

    // Método para buscar um recurso por ID
    public Optional<Recursos> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // Método para criar um novo recurso
    public Recursos criarRecurso(Recursos recurso) {
        return repository.save(recurso);
    }

    // Método para atualizar um recurso existente
    public Recursos atualizarRecurso(Long id, Recursos recursoAtualizado) {
        Recursos recurso = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Recurso não encontrado."));
        recurso.setNome(recursoAtualizado.getNome());
        return repository.save(recurso);
    }

    // Método para deletar um recurso
    public void deletarRecurso(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalStateException("Recurso não encontrado.");
        }
        repository.deleteById(id);
    }

    @Override
    public RecursosDTO recursos(RecursosDTO dto) {
        return null;
    }
}