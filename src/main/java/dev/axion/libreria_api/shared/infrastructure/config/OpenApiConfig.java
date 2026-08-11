package dev.axion.libreria_api.shared.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Librería API - Axion Software dev")
                        .version("1.0.0")
                        .description("API RESTful para la gestión avanzada de inventario y catálogo de libros.")
                        .contact(new Contact()
                                .name("Didier Antonio Mendoza")
                                .email("contacto@axion.dev")));
    }
}