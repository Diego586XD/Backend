package com.example.Examen1.controller;

import com.example.Examen1.models.Cocina;
import com.example.Examen1.services.CocinaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.ExceptionHandler;


import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cocinas")

@CrossOrigin(origins = "https://diego586xd.github.io/final/")
public class CocinaController {

    @Autowired
    private CocinaService cocinaService;

    @GetMapping
    public ResponseEntity<List<Cocina>> getCocinas() {
        return ResponseEntity.ok(cocinaService.getCocinas());
    }

    @GetMapping("/{id}")
    ResponseEntity<Cocina> getCocinaById(@PathVariable Long id) {
        Cocina cocina = cocinaService.getCocinaById(id);
        if (cocina == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(cocina);
    }

    @PostMapping
    ResponseEntity<?> postCocina(@Valid @RequestBody Cocina cocina) {
        Cocina saved = cocinaService.createCocina(cocina);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getCocinaId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    ResponseEntity<?> putCocina(@PathVariable Long id, @Valid @RequestBody Cocina cocina) {
        boolean updated = cocinaService.updateCocina(id, cocina);
        if (!updated) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> patchCocina(@PathVariable Long id, @RequestBody Cocina cocina) {
        return cocinaService.partiallyUpdateCocina(id, cocina)
                .map(updated -> ResponseEntity.noContent().build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    ResponseEntity<?> deleteCocina(@PathVariable Long id) {
        boolean result = cocinaService.deleteCocina(id);
        if (!result) return ResponseEntity.badRequest().build();
        return ResponseEntity.noContent().build();
    }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handle(ResponseStatusException ex) {
        return ResponseEntity.status(ex.getStatusCode()).body(ex.getReason());
    }

}
