package com.example.Examen1.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "cocina")
public class Cocina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cocinaId;

    private String material;
    private String color;
    private Double costo;

    @Column(name = "ancho", nullable = false)
    private double ancho;

    @Column(name = "profundidad", nullable = false)
    private double profundidad = 0.0;

    @OneToMany(mappedBy = "cocina", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Cuchillo> cuchillos;

    public Cocina() {}

    public Cocina(Long cocinaId, String material, String color, Double costo, double ancho) {
        this.cocinaId = cocinaId;
        this.material = material;
        this.color = color;
        this.costo = costo;
        this.ancho = ancho;
        this.profundidad = 0.0;
    }

    public Long getCocinaId() { return cocinaId; }
    public void setCocinaId(Long cocinaId) { this.cocinaId = cocinaId; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Double getCosto() { return costo; }
    public void setCosto(Double costo) { this.costo = costo; }

    public double getAncho() { return ancho; }
    public void setAncho(double ancho) { this.ancho = ancho; }

    public double getProfundidad() { return profundidad; }
    public void setProfundidad(double profundidad) { this.profundidad = profundidad; }

    public List<Cuchillo> getCuchillos() {
        return cuchillos;
    }

    public void setCuchillos(List<Cuchillo> cuchillos) {
        this.cuchillos = cuchillos;
    }
}
