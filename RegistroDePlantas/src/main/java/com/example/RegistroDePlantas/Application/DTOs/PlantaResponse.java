package com.example.RegistroDePlantas.Application.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlantaResponse {
    private Long id;
    private String nickname;
    private String species;
    private OffsetDateTime createdAt;
}
