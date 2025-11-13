package com.adtt.enviorapido_api.controller;


import com.adtt.enviorapido_api.DTO.request.EnvioRequestDTO;
import com.adtt.enviorapido_api.DTO.response.EnvioResponseDTO;
import com.adtt.enviorapido_api.service.EnvioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RequestMapping("/api/envios")
@RestController
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Envios", description = "Endpoints para cálculo e consulta de envios e fretes")
public class EnvioController {

    private final EnvioService service;

        @Operation(summary = "Cria um envio e calcula o frete (PAC e SEDEX)")
        @ApiResponses({
                @ApiResponse(responseCode = "201", description = "Envio criado e frete calculado com sucesso."),
                @ApiResponse(responseCode = "400", description = "Erro de validação (peso excedido ou dados inválidos).",content = @Content),
                @ApiResponse(responseCode = "401", description = "Não autorizado.", content = @Content),
                @ApiResponse(responseCode = "422", description = "CEP de origem ou destino inválido.",content = @Content(mediaType = "application/json",
                        examples = @ExampleObject(value = "{\"erro\":\"CEP de origem/destino inválido\"}"))),
                @ApiResponse(responseCode = "500", description = "Erro interno no servidor.",content = @Content)
        })
        @PostMapping
        public ResponseEntity<EnvioResponseDTO> createEnvio(@Valid @RequestBody EnvioRequestDTO request)
        {
            EnvioResponseDTO response = service.salvar(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }


    @Operation(summary = "Checa pelo ID se um envio existe (HEAD)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Envio existente."),
            @ApiResponse(responseCode = "401", description = "Não autorizado."),
            @ApiResponse(responseCode = "404", description = "Envio não encontrado."),
    })
    @RequestMapping(value = "/{id}",method = RequestMethod.HEAD)
    public ResponseEntity<Void>checkSeExiste(@PathVariable Long id)
    {
        boolean exists = service.existePorId(id);
        if(exists){
            return ResponseEntity.ok().build();
        } else{
            return ResponseEntity.notFound().build();
        }
    }



    @Operation(summary = "Lista todos os envios cadastradors")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Envios encontrados com sucesso." ),
            @ApiResponse(responseCode = "204", description = "Nenhum envio não encontrado.",content = @Content),
            @ApiResponse(responseCode = "401", description = "Não autorizado.", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno ao buscar os envios.",content = @Content),
    })
    @GetMapping
    public ResponseEntity<List<EnvioResponseDTO>> listarTodosOsEnvios()
    {
     List<EnvioResponseDTO> envios = service.listarTodos();

     if(envios.isEmpty())
     {return ResponseEntity.noContent().build();}

     return ResponseEntity.ok(envios);
    }

    @Operation(summary = "Retorna um envio por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Envio encontrado com sucesso.", content = @Content(schema = @Schema(implementation = EnvioResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Envio não encontrado", content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(value = "{\"erro\":\"Id 10 não encontrado\"}")))
    })
    @GetMapping("/{id}")
    public ResponseEntity getEnvioById(@PathVariable Long id)
    {
        EnvioResponseDTO envio = service.buscarPorId(id);
        return ResponseEntity.ok(envio);
    }

    @Operation(summary = "Atualiza um envio")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Envio atualizado com sucesso.", content = @Content(schema = @Schema(implementation = EnvioResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Envio não encontrado", content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(value = "{\"erro\":\"Id 10 não encontrado\"}"))),
            @ApiResponse(responseCode = "400", description = "Campo inválido para atualização",content =  @Content)
    })
    @PatchMapping("/{id}")
    public ResponseEntity<EnvioResponseDTO>atualizarEnvio(@PathVariable Long id, @RequestBody @Schema(example = "{\"nomeRemetente\":\"Joao\"}") Map<String, Object> updates)
    {
        EnvioResponseDTO envio = service.atualizar(id, updates);

        return  ResponseEntity.ok(envio);
    }

    @Operation(summary = "Deleta um envio existente")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Envio removido com sucesso."),
            @ApiResponse(responseCode = "404", description = "Envio não encontrado"),
    })
    @DeleteMapping
    public ResponseEntity<Void> deletarPorId(@PathVariable Long id)
    {
        service.deletarEnvio(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Exibe quais métodos HTTP são permitidos")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista dos métodos retornada com sucesso"),
    })
    @RequestMapping(method = RequestMethod.OPTIONS)
    public ResponseEntity<Void> getAllowedMethods()
    {
        return ResponseEntity.ok().allow(
                HttpMethod.GET,
                HttpMethod.POST,
                HttpMethod.PATCH,
                HttpMethod.DELETE,
                HttpMethod.HEAD,
                HttpMethod.OPTIONS
        ).build();
    }
}
