package com.example.demo.Controller;


import com.example.demo.DTO.RecursosDTO;
import com.example.demo.Service.AmbienteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/recursos")
public class RecursosController extends BaseController<RecursosDTO>{

    protected RecursosController(AmbienteService service){
        super(service);
    }

    @PostMapping
    public RecursosDTO create(@RequestBody RecursosDTO dto){
        return service.create(dto);
    }

    @GetMapping("/recursos/{id}")
    public RecursosDTO read(@PathVariable long id){
        return service.read(id);
    }

    @PutMapping("/recursos/{id}")
    public RecursosDTO update(@PathVariable long id, @RequestBody RecursosDTO dto){
        return service.update(id, dto);
    }

    @DeleteMapping("/recursos/{id}")
    public void delete(@PathVariable long id){
        service.delete(id);
    }
}
