package com.example.RegistroDePlantas.Application.Service;

import com.example.RegistroDePlantas.Application.DTOs.PlantaRequest;
import com.example.RegistroDePlantas.Application.DTOs.PlantaResponse;
import com.example.RegistroDePlantas.Domain.Excepciones.ConflictException;
import com.example.RegistroDePlantas.Domain.Excepciones.NotFoundException;
import com.example.RegistroDePlantas.Domain.model.Planta;
import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Application.Mapper.PlantaAppMapper;
import com.example.RegistroDePlantas.Infrastructure.Mapper.PlantaInfraMapper;
import com.example.RegistroDePlantas.Infrastructure.Repository.PlantaRepository;
import com.example.RegistroDePlantas.Infrastructure.Repository.RiegosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class PlantaService {
    private final PlantaRepository plantaRepository;
    private final RiegosRepository riegosRepository;
    private final PlantaAppMapper plantaAppMapper;
    private final PlantaInfraMapper plantaInfraMapper;

    public PlantaResponse createPlanta(PlantaRequest request) {
        if (plantaRepository.existsByNickname(request.getNickname())) {
            throw new ConflictException("La planta con este nombre ya existe");
        }

        Planta planta = plantaAppMapper.toDomain(request);

        PlantaEntity entity = plantaInfraMapper.toEntity(planta);
        entity.setCreatedAt(OffsetDateTime.now());

        PlantaEntity saved = plantaRepository.save(entity);

        Planta savedDomain = plantaInfraMapper.toDomain(saved);

        return plantaAppMapper.toResponse(savedDomain);
    }

    public void deletePlanta(Long id) {
        PlantaEntity planta = plantaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Planta no encontrada"));

        if (riegosRepository.existsByPlanta(planta)) {
            throw new ConflictException("No se puede eliminar una planta con riegos registrados");
        }

        plantaRepository.delete(planta);
    }

    public PlantaResponse getPlanta(Long id) {
        PlantaEntity entity = plantaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Planta no encontrada"));

        Planta domain = plantaInfraMapper.toDomain(entity);
        return plantaAppMapper.toResponse(domain);
    }

    public Page<PlantaResponse> listPlantas(Pageable pageable) {
        return plantaRepository.findAll(pageable)
                .map(plantaInfraMapper::toDomain)
                .map(plantaAppMapper::toResponse);
    }
}