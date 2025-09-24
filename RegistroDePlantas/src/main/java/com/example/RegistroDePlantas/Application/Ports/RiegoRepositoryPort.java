package com.example.RegistroDePlantas.Application.Ports;

import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Infrastructure.Entity.RiegoEntity;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface RiegoRepositoryPort {
    boolean existsByPlantaIdAndDate(Long plantaId, LocalDate date);
    boolean existsByPlantaAndDate(PlantaEntity planta, LocalDate date);

    List<RiegoEntity> findByPlantaAndDateBetween(
            PlantaEntity planta, LocalDate from, LocalDate to, Pageable pageable);

    List<RiegoEntity> findByPlanta(
            PlantaEntity planta, Pageable pageable);

    RiegoEntity save(RiegoEntity entity);

}

