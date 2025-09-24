package com.example.RegistroDePlantas.Application.Ports;

import com.example.RegistroDePlantas.Domain.model.Planta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface PlantaRepositoryPort {
    Planta save(Planta planta);
    boolean existsByNickname(String nickname);
    Optional<Planta> findById(Long id);
    Page<Planta> findAll(Pageable pageable);
    void deleteById(Long id);
}
