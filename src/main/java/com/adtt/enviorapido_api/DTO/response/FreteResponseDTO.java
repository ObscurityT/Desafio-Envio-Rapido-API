package com.adtt.enviorapido_api.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record FreteResponseDTO(
        @Schema(example = "23.90")BigDecimal valorPAC,
        @Schema(example = "5")Integer prazoPAC,
        @Schema(example = "29.90")BigDecimal valorSEDEX,
        @Schema(example = "2")Integer prazoSEDEX) {
}
