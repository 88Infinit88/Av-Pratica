package com.example.demo.Controller;

import com.example.demo.DTO.AmbienteDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Service.AmbienteService;

@RestController
@RequestMapping("/ambientes")
public class AmbienteController extends BaseController<AmbienteDTO> {

    private final AmbienteService service;

    protected AmbienteController(AmbienteService service) {
        super(service);
        this.service = service;
    }

    @PostMapping("/recursos/{ambienteId}/{recursoId}")
    public ResponseEntity<Void> vincularRecurso(
            @PathVariable Long ambienteId,
            @PathVariable Long recursoId) {
        service.vincularRecurso(ambienteId, recursoId);
        return ResponseEntity.noContent().build();
    }
}