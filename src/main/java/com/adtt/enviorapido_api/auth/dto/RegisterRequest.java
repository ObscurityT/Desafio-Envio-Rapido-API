package com.adtt.enviorapido_api.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(

        @Schema(description = "Username do usuário", example = "envio@email.com")
        @NotBlank(message = "Username obrigatório")
        String username,

        @Schema(description = "Senha do usuário ", example = "1234")
        @NotBlank(message = "Senha obrigatório")
        String password) {
}
