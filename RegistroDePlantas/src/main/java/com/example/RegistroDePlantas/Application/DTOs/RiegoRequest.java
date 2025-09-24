package com.example.RegistroDePlantas.Application.DTOs;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RiegoRequest {

    @NotNull private LocalDate date;
    @Min(10) @Max(2000) private int ml;
}
