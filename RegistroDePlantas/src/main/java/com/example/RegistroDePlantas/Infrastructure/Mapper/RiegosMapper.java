package com.example.RegistroDePlantas.Infrastructure.Mapper;

import com.example.RegistroDePlantas.Domain.model.Riego;
import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Infrastructure.Entity.RiegoEntity;
import org.springframework.stereotype.Component;

@Component
public class RiegosMapper {
    public static RiegoEntity toEntity(Riego r, PlantaEntity planta) {
        RiegoEntity entity = new RiegoEntity();
        entity.setId(r.getId());
        entity.setPlanta(planta);
        entity.setDate(r.getDate());
        entity.setMl(r.getMl());
        entity.setCreatedAt(r.getCreatedAt());
        return entity;
    }
    public static Riego toDomain(RiegoEntity e) {
        Riego r = new Riego();
        r.setId(e.getId());
        r.setPlantaId(e.getPlanta().getId());
        r.setDate(e.getDate());
        r.setMl(e.getMl());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

}
