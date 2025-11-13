package com.adtt.enviorapido_api.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Reposta após o calculo do frete")
public record EnvioResponseDTO(

        @Schema(description = "Nome completo do remetente", example = "Clécio Silva")
        String nomeRemetente,
        @Schema(description = "CEP de origem utilizado", example = "01001000")
        String cepOrigem,
        @Schema(description = "CEP de origem utilizado", example = "20010010")
        String cepDestino,
        @Schema(description = "Informações do frete calculado(PAC e SEDEX)")
        FreteResponseDTO frete,
        @Schema(description = "Mensagem de status", example = "Envios encontrados com sucesso.")
        String mensagem) {

}


