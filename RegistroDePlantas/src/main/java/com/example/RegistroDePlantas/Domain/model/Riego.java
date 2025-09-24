package com.example.RegistroDePlantas.Domain.model;

import lombok.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Riego {
    private Long id;

    private Long plantaId;

    private LocalDate date;

    private int ml;

    private OffsetDateTime createdAt;
}
