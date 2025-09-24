package com.example.RegistroDePlantas.Infrastructure.Adapter;

import com.example.RegistroDePlantas.Application.Ports.RiegoRepositoryPort;
import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Infrastructure.Entity.RiegoEntity;
import com.example.RegistroDePlantas.Infrastructure.Mapper.RiegosMapper;
import com.example.RegistroDePlantas.Infrastructure.Repository.RiegosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class RiegoRepositoryAdapter implements RiegoRepositoryPort {
    private final RiegosRepository riegosRepository;
    private final RiegosMapper riegosMapper;

    @Override
    public boolean existsByPlantaAndDate(PlantaEntity planta, LocalDate date) {
        return riegosRepository.existsByPlantaAndDate(planta, date);
    }

    @Override
    public boolean existsByPlantaIdAndDate(Long plantaId, LocalDate date) {
        return riegosRepository.existsByPlanta_IdAndDate(plantaId, date);
    }

    @Override
    public List<RiegoEntity> findByPlantaAndDateBetween(PlantaEntity planta, LocalDate from, LocalDate to, Pageable pageable) {
        return riegosRepository.findByPlantaAndDateBetween(planta, from, to, pageable);
    }

    @Override
    public List<RiegoEntity> findByPlanta(PlantaEntity planta, Pageable pageable) {
        return riegosRepository.findByPlanta(planta, pageable);
    }

    @Override
    public RiegoEntity save(RiegoEntity entity) {
        return riegosRepository.save(entity);
    }
}
