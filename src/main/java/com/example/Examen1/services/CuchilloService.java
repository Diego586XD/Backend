package com.example.Examen1.services;

import com.example.Examen1.models.Cuchillo;
import com.example.Examen1.repository.CuchilloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CuchilloService {

    @Autowired
    private CuchilloRepository cuchilloRepository;

    public List<Cuchillo> getCuchillos() {
        return cuchilloRepository.findAll();
    }

    public Cuchillo getCuchilloById(Long id) {
        return cuchilloRepository.findById(id).orElse(null);
    }

    public Cuchillo createCuchillo(Cuchillo cuchillo) {
        return cuchilloRepository.save(cuchillo);
    }

    public boolean updateCuchillo(Long id, Cuchillo cuchillo) {
        if (cuchilloRepository.existsById(id)) {
            cuchillo.setId(id);
            cuchilloRepository.save(cuchillo);
            return true;
        }
        return false;
    }

    public Optional<Cuchillo> partiallyUpdateCuchillo(Long id, Cuchillo patch) {
        return cuchilloRepository.findById(id).map(actual -> {
            if (patch.getFabricante() != null) actual.setFabricante(patch.getFabricante());
            if (patch.getTipoHoja() != null)   actual.setTipoHoja(patch.getTipoHoja());
            if (patch.getCosto() != null)      actual.setCosto(patch.getCosto());
            if (patch.getEnStock() != null)    actual.setEnStock(patch.getEnStock());
            if (patch.getImagenUrl() != null)  actual.setImagenUrl(patch.getImagenUrl()); // 🔹 Nuevo campo
            return cuchilloRepository.save(actual);
        });
    }

    public boolean deleteCuchillo(Long id) {
        if (!cuchilloRepository.existsById(id)) return false;
        cuchilloRepository.deleteById(id);
        return true;
    }
}

