package com.example.Examen1.services;

import com.example.Examen1.models.Cocina;
import com.example.Examen1.models.Cuchillo;
import com.example.Examen1.repository.CocinaRepository;
import com.example.Examen1.repository.CuchilloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CocinaService {

    @Autowired
    private CocinaRepository cocinaRepository;

    @Autowired
    private CuchilloRepository cuchilloRepository;

    public List<Cocina> getCocinas() {
        return cocinaRepository.findAll();
    }

    public Cocina getCocinaById(Long id) {
        return cocinaRepository.findById(id).orElse(null);
    }

    public Cocina createCocina(Cocina cocina) {

        // Si vienen cuchillos, asignarlos a esta cocina
        if (cocina.getCuchillos() != null) {
            for (Cuchillo c : cocina.getCuchillos()) {
                c.setCocina(cocina);
            }
        }

        return cocinaRepository.save(cocina);
    }

    public boolean updateCocina(Long id, Cocina cocina) {

        if (!cocinaRepository.existsById(id)) return false;

        cocina.setCocinaId(id);

        if (cocina.getCuchillos() != null) {
            for (Cuchillo c : cocina.getCuchillos()) {
                c.setCocina(cocina);
            }
        }

        cocinaRepository.save(cocina);
        return true;
    }

    public Optional<Cocina> partiallyUpdateCocina(Long id, Cocina patch) {

        return cocinaRepository.findById(id).map(actual -> {

            if (patch.getMaterial() != null)
                actual.setMaterial(patch.getMaterial());

            if (patch.getColor() != null)
                actual.setColor(patch.getColor());

            if (patch.getCosto() != null)
                actual.setCosto(patch.getCosto());

            if (patch.getAncho() != 0)
                actual.setAncho(patch.getAncho());

            // PATCH para lista de cuchillos
            if (patch.getCuchillos() != null) {
                // Limpia la lista y asigna nuevamente
                for (Cuchillo c : patch.getCuchillos()) {
                    c.setCocina(actual);
                }
                actual.setCuchillos(patch.getCuchillos());
            }

            return cocinaRepository.save(actual);
        });
    }

    public boolean deleteCocina(Long id) {
        if (!cocinaRepository.existsById(id)) return false;
        cocinaRepository.deleteById(id);
        return true;
    }
}
