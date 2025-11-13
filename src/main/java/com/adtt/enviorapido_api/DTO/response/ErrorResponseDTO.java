package com.adtt.enviorapido_api.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Detalhes de erro na API")
public record ErrorResponseDTO(@Schema(example = "422") int status,
                               @Schema(example = "CEP inválido") String erro,
                               @Schema(example = "O CEP digitado não existe ou é inválido.") String mensagem) {
}
