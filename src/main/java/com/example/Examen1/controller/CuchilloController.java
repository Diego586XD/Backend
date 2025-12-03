package com.example.Examen1.controller;

import com.example.Examen1.models.Cuchillo;
import com.example.Examen1.services.CuchilloService;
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
@RequestMapping("/cuchillos")
public class CuchilloController {

    @Autowired
    private CuchilloService cuchilloService;

    @GetMapping
    public ResponseEntity<List<Cuchillo>> getCuchillos() {
        return ResponseEntity.ok(cuchilloService.getCuchillos());
    }

    @GetMapping("/{id}")
    ResponseEntity<Cuchillo> getCuchilloById(@PathVariable Long id) {
        Cuchillo cuchillo = cuchilloService.getCuchilloById(id);
        if (cuchillo == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(cuchillo);
    }

    @PostMapping
    ResponseEntity<?> postCuchillo(@Valid @RequestBody Cuchillo cuchillo) {
        Cuchillo saved = cuchilloService.createCuchillo(cuchillo);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    ResponseEntity<?> putCuchillo(@PathVariable Long id, @Valid @RequestBody Cuchillo cuchillo) {
        boolean updated = cuchilloService.updateCuchillo(id, cuchillo);
        if (!updated) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> patchCuchillo(@PathVariable Long id, @RequestBody Cuchillo cuchillo) {
        return cuchilloService.partiallyUpdateCuchillo(id, cuchillo)
                .map(updated -> ResponseEntity.noContent().build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    ResponseEntity<?> deleteCuchillo(@PathVariable Long id) {
        boolean result = cuchilloService.deleteCuchillo(id);
        if (!result) return ResponseEntity.badRequest().build();
        return ResponseEntity.noContent().build();
    }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handle(ResponseStatusException ex) {
        return ResponseEntity.status(ex.getStatusCode()).body(ex.getReason());
    }

}
