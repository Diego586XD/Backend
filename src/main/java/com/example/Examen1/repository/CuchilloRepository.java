package com.example.Examen1.repository;

import com.example.Examen1.models.Cuchillo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuchilloRepository extends JpaRepository<Cuchillo, Long> {
}

