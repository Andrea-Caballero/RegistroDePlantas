package com.example.RegistroDePlantas.web.Controller;

import com.example.RegistroDePlantas.Application.DTOs.RiegoRequest;
import com.example.RegistroDePlantas.Application.DTOs.RiegoResponse;
import com.example.RegistroDePlantas.Application.Service.RiegoService;
import com.example.RegistroDePlantas.Domain.model.Riego;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/plantas/{plantaId}/riegos")
@RequiredArgsConstructor
public class RiegoController {

    private final RiegoService riegoService;

    @PostMapping
    public ResponseEntity<RiegoResponse> crearRiesgo(
            @PathVariable Long plantaId,
            @Valid @RequestBody RiegoRequest req) {
        Riego riego = new Riego();
        riego.setDate(req.getDate());
        riego.setMl(req.getMl());

        Riego saved = riegoService.createRiego(plantaId, riego);
        RiegoResponse resp = new RiegoResponse();
        resp.setId(saved.getId());
        resp.setPlantaId(saved.getPlantaId());
        resp.setMl(saved.getMl());
        resp.setDate(saved.getDate());
        resp.setCreatedAt(saved.getCreatedAt());

        return ResponseEntity.status(201).body(resp);
    }

    @GetMapping
    public ResponseEntity<List<RiegoResponse>> list(
            @PathVariable Long plantaId,
            @RequestParam(required = false) LocalDate from,
            @RequestParam(required = false) LocalDate to,
            Pageable pageable) {

        List<Riego> riegos = riegoService.getRiegos(plantaId, from, to, pageable);

        List<RiegoResponse> resp = riegos.stream().map(r -> {
            RiegoResponse dto = new RiegoResponse();
            dto.setId(r.getId());
            dto.setPlantaId(r.getPlantaId());
            dto.setMl(r.getMl());
            dto.setDate(r.getDate());
            dto.setCreatedAt(r.getCreatedAt());
            return dto;
        }).toList();

        return ResponseEntity.ok(resp);
    }
}

