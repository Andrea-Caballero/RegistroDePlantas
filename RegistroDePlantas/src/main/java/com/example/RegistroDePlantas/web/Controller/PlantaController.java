package com.example.RegistroDePlantas.web.Controller;

import com.example.RegistroDePlantas.Application.DTOs.PlantaRequest;
import com.example.RegistroDePlantas.Application.DTOs.PlantaResponse;
import com.example.RegistroDePlantas.Application.Service.PlantaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/plantas")
@RequiredArgsConstructor
public class PlantaController {

    private final PlantaService plantaService;

    @PostMapping
    public ResponseEntity<PlantaResponse> create(@Valid @RequestBody PlantaRequest req){
        return ResponseEntity.status(201).body(plantaService.createPlanta(req)); }

    @GetMapping
    public ResponseEntity<Page<PlantaResponse>> list(Pageable pageable){
        return ResponseEntity.ok(plantaService.listPlantas(pageable)); }

    @GetMapping("/{id}")
    public ResponseEntity<PlantaResponse> get(@PathVariable Long id){
        return ResponseEntity.ok(plantaService.getPlanta(id)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        plantaService.deletePlanta(id);
        return ResponseEntity.noContent().build(); }
}
