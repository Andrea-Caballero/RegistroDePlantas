package com.example.RegistroDePlantas.Infrastructure.Mapper;

import com.example.RegistroDePlantas.Domain.model.Planta;
import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import org.springframework.stereotype.Component;

@Component
public class PlantaInfraMapper {
    public Planta toDomain(PlantaEntity entity) {
        if (entity == null) return null;
        return new Planta(
                entity.getId(),
                entity.getNickname(),
                entity.getSpecies(),
                entity.getCreatedAt()!= null ? entity.getCreatedAt().toInstant() : null
        );
    }

    public PlantaEntity toEntity(Planta planta) {
        if (planta == null) return null;
        PlantaEntity entity = new PlantaEntity();
        entity.setId(planta.getId());
        entity.setNickname(planta.getNickname());
        entity.setSpecies(planta.getSpecies());
        entity.setCreatedAt(planta.getCreatedAt()!= null ? planta.getCreatedAt().atOffset(java.time.ZoneOffset.UTC) : null);
        return entity;
    }
}
