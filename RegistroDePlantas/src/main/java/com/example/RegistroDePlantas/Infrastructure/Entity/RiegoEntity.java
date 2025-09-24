package com.example.RegistroDePlantas.Infrastructure.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "riesgos",
        uniqueConstraints = @UniqueConstraint(columnNames = {"planta_id", "date"}))
@Data
public class RiegoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "planta_id", nullable = false)
    private PlantaEntity planta;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "ml", nullable = false)
    private int ml;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = OffsetDateTime.now();
    }
}
