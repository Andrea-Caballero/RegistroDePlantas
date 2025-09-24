package com.example.RegistroDePlantas.Service;

import com.example.RegistroDePlantas.Application.DTOs.PlantaResponse;
import com.example.RegistroDePlantas.Application.Service.PlantaService;
import com.example.RegistroDePlantas.Domain.model.Planta;
import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Application.Mapper.PlantaAppMapper;
import com.example.RegistroDePlantas.Infrastructure.Mapper.PlantaInfraMapper;
import com.example.RegistroDePlantas.Infrastructure.Repository.PlantaRepository;
import com.example.RegistroDePlantas.Infrastructure.Repository.RiegosRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PlantaServiceTest {

    @Mock
    private PlantaRepository plantaRepository;
    @Mock
    private RiegosRepository riegosRepository;
    @Mock
    private PlantaAppMapper plantaAppMapper;
    @Mock
    private PlantaInfraMapper plantaInfraMapper;

    @InjectMocks
    private PlantaService plantaService;

    @Test
    void getPlanta_success() {
        PlantaEntity entity = new PlantaEntity();
        entity.setId(1L);
        entity.setNickname("Planta1");
        entity.setSpecies("Especie1");

        Planta domain = new Planta(1L, "Planta1", "Especie1", Instant.now());

        PlantaResponse response = new PlantaResponse(1L, "Planta1", "Especie1", null);

        when(plantaRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(plantaInfraMapper.toDomain(entity)).thenReturn(domain);
        when(plantaAppMapper.toResponse(domain)).thenReturn(response);

        PlantaResponse result = plantaService.getPlanta(1L);

        assertEquals(1L, result.getId());
        assertEquals("Planta1", result.getNickname());
    }
    }

