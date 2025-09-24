package com.example.RegistroDePlantas;

import org.springframework.boot.SpringApplication;

public class TestRegistroDePlantasApplication {

	public static void main(String[] args) {
		SpringApplication.from(RegistroDePlantasApplication::main)
                .with(TestcontainersConfiguration.class)
                .run(args);
	}

}
