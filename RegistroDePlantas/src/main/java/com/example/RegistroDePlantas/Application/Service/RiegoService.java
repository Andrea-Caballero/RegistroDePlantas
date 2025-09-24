package com.example.RegistroDePlantas.Application.Service;

import com.example.RegistroDePlantas.Application.Ports.RiegoRepositoryPort;
import com.example.RegistroDePlantas.Domain.Excepciones.BadRequestException;
import com.example.RegistroDePlantas.Domain.Excepciones.ConflictException;
import com.example.RegistroDePlantas.Domain.Excepciones.NotFoundException;
import com.example.RegistroDePlantas.Domain.model.Riego;
import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Infrastructure.Entity.RiegoEntity;
import com.example.RegistroDePlantas.Infrastructure.Mapper.RiegosMapper;
import com.example.RegistroDePlantas.Infrastructure.Repository.PlantaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RiegoService {

    private final PlantaRepository plantaRepository;
    private final RiegoRepositoryPort riegoRepository;
    private final RiegosMapper riegosMapper;

    public Riego createRiego(Long plantaId, Riego riego) {
        PlantaEntity planta = plantaRepository.findById(plantaId)
                .orElseThrow(() -> new NotFoundException("Planta no encontrada"));

        if (riego.getMl() < 10 || riego.getMl() > 2000) {
            throw new BadRequestException("ml fuera de rango (10-2000)");
        }

        if (riegoRepository.existsByPlantaAndDate(planta, riego.getDate())) {
            throw new ConflictException("Ya existe un riego para esta planta en esta fecha");
        }

        RiegoEntity entity = RiegosMapper.toEntity(riego, planta);

        RiegoEntity saved = riegoRepository.save(entity);

        return RiegosMapper.toDomain(saved);
    }

    public List<Riego> getRiegos(Long plantaId, LocalDate from, LocalDate to, Pageable pageable) {
        PlantaEntity planta = plantaRepository.findById(plantaId)
                .orElseThrow(() -> new NotFoundException("Planta no encontrada"));

        List<RiegoEntity> entities;
        if (from != null && to != null) {
            entities = riegoRepository.findByPlantaAndDateBetween(planta, from, to, pageable);
        } else {
            entities = riegoRepository.findByPlanta(planta, pageable);
        }

        return entities.stream()
                .map(RiegosMapper::toDomain)
                .toList();
    }
}
