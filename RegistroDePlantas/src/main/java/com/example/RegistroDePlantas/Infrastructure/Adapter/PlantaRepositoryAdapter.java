package com.example.RegistroDePlantas.Infrastructure.Adapter;

import com.example.RegistroDePlantas.Application.Ports.PlantaRepositoryPort;
import com.example.RegistroDePlantas.Domain.model.Planta;
import com.example.RegistroDePlantas.Infrastructure.Entity.PlantaEntity;
import com.example.RegistroDePlantas.Infrastructure.Mapper.PlantaInfraMapper;
import com.example.RegistroDePlantas.Infrastructure.Repository.PlantaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PlantaRepositoryAdapter  implements PlantaRepositoryPort {
    private final PlantaRepository plantaRepository;
    private final PlantaInfraMapper plantaInfraMapper;

    @Override
    public Planta save(Planta planta) {
        PlantaEntity entity = plantaInfraMapper.toEntity(planta);
        PlantaEntity saved = plantaRepository.save(entity);

        return plantaInfraMapper.toDomain(saved);
    }

    @Override
    public boolean existsByNickname(String nickname) {
        return plantaRepository.existsByNickname(nickname);
    }

    @Override
    public Optional<Planta> findById(Long id) {
        return plantaRepository.findById(id)
                .map(plantaInfraMapper::toDomain);
    }

    @Override
    public Page<Planta> findAll(Pageable pageable) {
        return plantaRepository.findAll(pageable)
                .map(plantaInfraMapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        plantaRepository.deleteById(id);
    }
}
