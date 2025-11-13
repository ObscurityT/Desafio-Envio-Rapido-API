package com.adtt.enviorapido_api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(description = "Dados de envio a serem calculados")
public record EnvioRequestDTO(

        @Schema(description = "Nome completo do remetente", example = "Clécio Silva")
        @NotBlank(message = "O nome do remetente é obrigatório")
        String nomeRemetente,

        @Schema(description = "Endereço completo do remetente", example = "Rua das flores,123")
        @NotBlank(message = "O endereço é obrigatório")
        String endereco,

        @Schema(description = "CEP de origem do pacote", example = "01001000")
        @NotBlank(message = "O CEP de origem é obrigatório")
        String cepOrigem,

        @Schema(description = "CEP de origem do pacote", example = "20010010")
        @NotBlank(message = "O CEP de destino é obrigatório")
        String cepDestino,

        @Schema(description = "Peso do pacote em KG", example = "0.3")
        @NotNull(message = "O peso da caixa é obrigatória")
        @Positive(message = "A peso da caixa deve ser positivo")
        Double peso,

        @Schema(description = "Largura do pacote em cm", example = "12")
        @NotNull(message = "A largura da caixa é obrigatória")
        @Positive(message = "A largura da caixa deve ser positiva")
        Double larguraCaixa,

        @Schema(description = "Altura do pacote em cm", example = "6")
        @NotNull(message = "A altura da caixa é obrigatória")
        @Positive(message = "A altura da caixa deve ser positiva")
        Double alturaCaixa,

        @Schema(description = "Comprimento do pacote em cm", example = "17")
        @NotNull(message = "O comprimento da caixa é obrigatória")
        @Positive(message = "O comprimento da caixa deve ser positiva")
        Double comprimentoCaixa) {
}
