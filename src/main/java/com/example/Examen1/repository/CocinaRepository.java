package com.example.Examen1.repository;

import com.example.Examen1.models.Cocina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CocinaRepository extends JpaRepository<Cocina, Long> {
}
