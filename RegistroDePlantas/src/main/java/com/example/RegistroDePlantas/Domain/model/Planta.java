package com.example.RegistroDePlantas.Domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Planta {
    private Long id;

    private String nickname;

    private String species;

    private Instant createdAt;
}
