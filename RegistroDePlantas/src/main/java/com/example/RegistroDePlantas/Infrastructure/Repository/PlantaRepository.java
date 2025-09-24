package com.example.RegistroDePlantas.Infrastructure.Repository;

import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PlantaRepository extends JpaRepository<PlantaEntity,Long> {
boolean  existsByNickname(String nickname);
}
