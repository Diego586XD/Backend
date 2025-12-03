package com.example.Examen1.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "cuchillo")
public class Cuchillo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "material")
    private String fabricante;

    @Column(name = "color")
    private String tipoHoja;

    @Column(name = "price")
    private Double costo;

    @Column(name = "disponible")
    private Boolean enStock;

    @Column(name = "imagen_url")
    private String imagenUrl;

    @ManyToOne
    @JoinColumn(name = "cocina_id")
    @JsonBackReference
    private Cocina cocina;

    public Cuchillo() {}

    public Cuchillo(Long id, String fabricante, String tipoHoja, Double costo, Boolean enStock, String imagenUrl) {
        this.id = id;
        this.fabricante = fabricante;
        this.tipoHoja = tipoHoja;
        this.costo = costo;
        this.enStock = enStock;
        this.imagenUrl = imagenUrl;
    }

    @PrePersist @PreUpdate
    void defaults() {
        if (costo == null) costo = 0.0;
        if (enStock == null) enStock = false;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    public String getTipoHoja() { return tipoHoja; }
    public void setTipoHoja(String tipoHoja) { this.tipoHoja = tipoHoja; }

    public Double getCosto() { return costo; }
    public void setCosto(Double costo) { this.costo = costo; }

    public Boolean getEnStock() { return enStock; }
    public void setEnStock(Boolean enStock) { this.enStock = enStock; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public Cocina getCocina() { return cocina; }
    public void setCocina(Cocina cocina) { this.cocina = cocina; }
}
