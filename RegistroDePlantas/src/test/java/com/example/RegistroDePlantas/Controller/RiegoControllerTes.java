package com.example.RegistroDePlantas.Controller;

import com.example.RegistroDePlantas.Application.Service.RiegoService;
import com.example.RegistroDePlantas.Domain.Excepciones.BadRequestException;
import com.example.RegistroDePlantas.Domain.Excepciones.ConflictException;
import com.example.RegistroDePlantas.Domain.Excepciones.NotFoundException;
import com.example.RegistroDePlantas.Domain.model.Riego;
import com.example.RegistroDePlantas.web.Controller.RiegoController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class RiegoControllerTest {

    private MockMvc mockMvc;

    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    @Mock
    private RiegoService riegoService;

    @InjectMocks
    private RiegoController riegoController;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(riegoController).build();
    }

    @Test
    void shouldCreateRiego() throws Exception {
        String riegoJson = """
            {
                "date": "2025-09-23",
                "ml": 500
            }
        """;

        Riego saved = new Riego();
        saved.setId(1L);
        saved.setPlantaId(1L);
        saved.setDate(LocalDate.parse("2025-09-23"));
        saved.setMl(500);
        saved.setCreatedAt(OffsetDateTime.now());
        Mockito.when(riegoService.createRiego(Mockito.anyLong(), Mockito.any(Riego.class)))
                .thenReturn(saved);


        mockMvc.perform(post("/plantas/1/riegos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(riegoJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.ml").value(500))
                .andExpect(jsonPath("$.plantaId").value(1));
    }

    @Test
    void shouldListRiegos() throws Exception {
        Riego riego1 = new Riego(1L, 1L, LocalDate.parse("2025-09-23"), 500, OffsetDateTime.now());
        Riego riego2 = new Riego(2L, 1L, LocalDate.parse("2025-09-24"), 600, OffsetDateTime.now());

        List<Riego> riegos = List.of(riego1, riego2);

        Mockito.when(riegoService.getRiegos(Mockito.eq(1L), Mockito.any(), Mockito.any(), Mockito.any()))
                .thenReturn(riegos);

        mockMvc.perform(get("/plantas/1/riegos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].ml").value(500))
                .andExpect(jsonPath("$[1].ml").value(600));
    }

    @Test
    void createRiego_conflict_returns409() throws Exception {
        String riegoJson = """
            {
                "date": "2025-09-23",
                "ml": 500
            }
        """;

        Mockito.when(riegoService.createRiego(Mockito.eq(1L), Mockito.any(Riego.class)))
                .thenThrow(new ConflictException("Ya existe un riego para esta fecha"));

        mockMvc.perform(post("/plantas/1/riegos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(riegoJson))
                .andExpect(status().isConflict());
    }

    @Test
    void createRiego_invalidMl_returns400() throws Exception {
        String riegoJson = """
            {
                "date": "2025-09-23",
                "ml": 99999
            }
        """;

        Mockito.when(riegoService.createRiego(Mockito.eq(1L), Mockito.any(Riego.class)))
                .thenThrow(new BadRequestException("La cantidad de agua debe estar entre 10 y 2000 ml"));

        mockMvc.perform(post("/plantas/1/riegos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(riegoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listRiegos_notFound_returns404() throws Exception {
        Mockito.when(riegoService.getRiegos(Mockito.eq(99L), Mockito.any(), Mockito.any(), Mockito.any()))
                .thenThrow(new NotFoundException("Planta no encontrada"));

        mockMvc.perform(get("/plantas/99/riegos"))
                .andExpect(status().isNotFound());
    }

}
