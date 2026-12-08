package br.com.infnet.missioncontrol.controller;

import br.com.infnet.missioncontrol.model.*;
import br.com.infnet.missioncontrol.service.AstronautaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/astronautas")
public class AstronautaController {
    private final AstronautaService astronautaService;

    public AstronautaController(AstronautaService astronautaService) {
        this.astronautaService = astronautaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity buscarPeloId(@PathVariable Long id) {
        Optional<Astronauta> astronauta = astronautaService.buscarPeloId(id);
        if(astronauta.isPresent()) {
            return ResponseEntity.ok().body(astronauta);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public List<Astronauta> listar(@RequestParam(required = false) StatusAstronauta status) {
        if(status == null) {
            return  astronautaService.listarTodos();
        }
        return astronautaService.filtrarPorStatus(status);
    }

    @PostMapping
    public ResponseEntity salvar(@Valid @RequestBody Astronauta astronauta) {
        if (!astronautaService.adicionar(astronauta)) {
            return ResponseEntity
                    .badRequest()
                    .body(new ErrorResponse("Já existe um astronauta cadastrado com esse nome"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(astronauta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id){
        if(id <= 0) {
            return ResponseEntity.badRequest().body(new ErrorResponse("ID invalido"));
        }
        boolean removeu = astronautaService.remover(id);
        if(removeu) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("Id nao localizado"));
    }

    @PutMapping("/{id}")
    public ResponseEntity atualizar(@PathVariable Long  id, @RequestBody Astronauta entrada) {
        if(id <= 0) {
            return ResponseEntity.badRequest().body(new ErrorResponse("Id invalido"));
        }
        Astronauta existente = null;
        for(Astronauta astronauta : astronautaService.listarTodos()) {
            if(astronauta.getId().equals(id)) {
                existente = astronauta;
                break;
            }
        }
        if(existente == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Missao nao localizada"));
        }
        existente.setNome(entrada.getNome());
        existente.setPais(entrada.getPais());
        existente.setIdade(entrada.getIdade());
        existente.setAnosExperiencia(entrada.getAnosExperiencia());
        existente.setStatus(entrada.getStatus());
        return ResponseEntity.ok().body(existente);
    }
}
