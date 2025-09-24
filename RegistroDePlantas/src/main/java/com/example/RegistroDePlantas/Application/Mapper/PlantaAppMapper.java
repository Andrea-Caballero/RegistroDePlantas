package com.example.RegistroDePlantas.Application.Mapper;

import com.example.RegistroDePlantas.Application.DTOs.PlantaRequest;
import com.example.RegistroDePlantas.Application.DTOs.PlantaResponse;
import com.example.RegistroDePlantas.Domain.model.Planta;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.ZoneOffset;

@Component
public class PlantaAppMapper {
    public Planta toDomain(PlantaRequest request) {
        if (request == null) return null;
        return new Planta(
                null,
                request.getNickname(),
                request.getSpecies(),
                Instant.now()
        );
    }

    public PlantaResponse toResponse(Planta planta) {
        if (planta == null) return null;
        return new PlantaResponse(
                planta.getId(),
                planta.getNickname(),
                planta.getSpecies(),
                planta.getCreatedAt() != null
                        ? planta.getCreatedAt().atOffset(ZoneOffset.UTC)
                        : null
        );
    }
}

