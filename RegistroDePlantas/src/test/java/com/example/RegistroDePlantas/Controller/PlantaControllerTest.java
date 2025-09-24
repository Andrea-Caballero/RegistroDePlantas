package com.example.RegistroDePlantas.Controller;

import com.example.RegistroDePlantas.Application.DTOs.PlantaRequest;
import com.example.RegistroDePlantas.Application.DTOs.PlantaResponse;
import com.example.RegistroDePlantas.Application.Service.PlantaService;
import com.example.RegistroDePlantas.Domain.Excepciones.ConflictException;
import com.example.RegistroDePlantas.Domain.Excepciones.NotFoundException;
import com.example.RegistroDePlantas.web.Controller.PlantaController;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.OffsetDateTime;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ExtendWith(MockitoExtension.class)
class PlantaControllerTest {
    private MockMvc mockMvc;

    private final ObjectMapper mapper = new ObjectMapper();

    @Mock
    private PlantaService plantaService;

    @InjectMocks
    private PlantaController plantaController;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(plantaController).build();
    }

    @Test
    void shouldCreatePlanta() throws Exception {
        PlantaRequest req = new PlantaRequest();
        req.setNickname("Rosa");
        req.setSpecies("Flor");

        String plantaJson = mapper.writeValueAsString(req);

        PlantaResponse saved = new PlantaResponse();
        saved.setId(1L);
        saved.setNickname("Rosa");
        saved.setSpecies("Flor");
        saved.setCreatedAt(OffsetDateTime.now());

        Mockito.when(plantaService.createPlanta(Mockito.any(PlantaRequest.class)))
                .thenReturn(saved);

        mockMvc.perform(post("/plantas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(plantaJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nickname").value("Rosa"))
                .andExpect(jsonPath("$.species").value("Flor"));
    }

    @Test
    void shouldListPlantas() throws Exception {
        PlantaResponse p1 = new PlantaResponse(1L, "Rosa", "Flor", OffsetDateTime.now());
        PlantaResponse p2 = new PlantaResponse(2L, "Tulipán", "Flor", OffsetDateTime.now());

        List<PlantaResponse> plantas = List.of(p1, p2);

        Mockito.when(plantaService.listPlantas(Mockito.any()))
                .thenReturn(new PageImpl<>(plantas));

        mockMvc.perform(get("/plantas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].nickname").value("Rosa"))
                .andExpect(jsonPath("$.content[1].nickname").value("Tulipán"));
    }

    @Test
    void shouldGetPlantaById() throws Exception {
        PlantaResponse response = new PlantaResponse(1L, "Rosa", "Flor", OffsetDateTime.now());

        Mockito.when(plantaService.getPlanta(1L)).thenReturn(response);

        mockMvc.perform(get("/plantas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nickname").value("Rosa"))
                .andExpect(jsonPath("$.species").value("Flor"));
    }

    @Test
    void shouldDeletePlanta() throws Exception {
        mockMvc.perform(delete("/plantas/1"))
                .andExpect(status().isNoContent());

        Mockito.verify(plantaService).deletePlanta(1L);
    }

    @Test
    void getPlanta_notFound_returns404() throws Exception {
        Mockito.when(plantaService.getPlanta(99L))
                .thenThrow(new NotFoundException("Planta no encontrada"));

        mockMvc.perform(get("/plantas/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deletePlanta_withRiegos_returns409() throws Exception {
        Mockito.doThrow(new ConflictException("No se puede eliminar una planta con riegos"))
                .when(plantaService).deletePlanta(1L);

        mockMvc.perform(delete("/plantas/1"))
                .andExpect(status().isConflict());
    }
}
