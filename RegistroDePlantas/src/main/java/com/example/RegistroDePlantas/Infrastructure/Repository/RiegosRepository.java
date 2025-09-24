package com.example.RegistroDePlantas.Infrastructure.Repository;

import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Infrastructure.Entity.RiegoEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;


public interface RiegosRepository extends JpaRepository<RiegoEntity, Long> {
    boolean existsByPlantaAndDate(PlantaEntity planta, LocalDate date);
    boolean existsByPlanta_IdAndDate(Long plantaId, LocalDate date);
    boolean existsByPlanta(PlantaEntity planta);

    List<RiegoEntity> findByPlantaAndDateBetween(
            PlantaEntity planta, LocalDate from, LocalDate to, Pageable pageable);

    List<RiegoEntity> findByPlanta(
            PlantaEntity planta, Pageable pageable);
}
