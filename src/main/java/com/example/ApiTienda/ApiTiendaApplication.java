package com.example.ApiTienda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class ApiTiendaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiTiendaApplication.class, args);
	}
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**") // Permite todas las rutas del backend
						.allowedOriginPatterns("*") // Permite todas las direcciones (frontend, APIs, etc.)
						.allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS") // Métodos HTTP permitidos
						.allowedHeaders("*") // Permite todos los encabezados
						.allowCredentials(false); // Permite envío de cookies/autenticación (opcional)
			}
		};
	}
}
