package com.example.RegistroDePlantas.Service;

import com.example.RegistroDePlantas.Application.Ports.RiegoRepositoryPort;
import com.example.RegistroDePlantas.Application.Service.RiegoService;
import com.example.RegistroDePlantas.Domain.Excepciones.ConflictException;
import com.example.RegistroDePlantas.Domain.model.Riego;
import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Infrastructure.Repository.PlantaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RiegoServiceTest {

    @Mock
    private RiegoRepositoryPort riegoRepository;

    @Mock
    private PlantaRepository plantaRepository;

    @InjectMocks
    private RiegoService service;

    @Test
    void createRiego_duplicateSamePlantAndDate_throws() {
        Long plantaId = 1L;
        Riego r = new Riego();
        r.setMl(100);
        r.setDate(LocalDate.now());

        when(plantaRepository.findById(plantaId))
                .thenReturn(Optional.of(new PlantaEntity()));

        when(riegoRepository.existsByPlantaIdAndDate(plantaId, r.getDate()))
                .thenReturn(true);

        assertThrows(ConflictException.class,
                () -> service.createRiego(plantaId, r));
    }
}
