package com.adtt.enviorapido_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI()
    {
        return new OpenAPI().info(new Info().title("Envio Rápido API - API de calculo de frete").description("Cadastro e Cálculo de Frete via APIs Externas").version("1.0.0"));
    }
}
