package com.example.RegistroDePlantas.Application.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlantaRequest {
    @NotBlank
    @Size(max = 50)
    private String nickname;

    @NotBlank
    @Size(max = 100)
    private  String species;
}
