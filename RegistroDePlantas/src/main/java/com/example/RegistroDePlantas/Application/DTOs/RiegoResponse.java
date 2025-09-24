package com.example.RegistroDePlantas.Application.DTOs;

import lombok.Data;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Data
public class RiegoResponse {
    private Long id;
    private Long plantaId;
    private Integer ml;
    private LocalDate date;
    private OffsetDateTime createdAt;
}
