package com.adtt.enviorapido_api.auth;


import com.adtt.enviorapido_api.auth.dto.RegisterRequest;
import com.adtt.enviorapido_api.user.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
@Tag(name = "Registro de Usuário")
public class RegisterController {

    private final UserService userService;



    @Operation(summary = "Registra um novo usuário")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuário registrado com sucesso.", content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(value = "Usuário registrado com sucesso"))),
            @ApiResponse(responseCode = "409", description = "Usuário já existe.", content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(value = " Usuário  seuemail@email.com já existe."))),
            @ApiResponse(responseCode = "400", description = "Requisição inválida.", content =  @Content)
            })
    @PostMapping("/register")
    public ResponseEntity<?>register(@RequestBody RegisterRequest request)
    {
            userService.register(request.username(), request.password());
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Usuário registrado com sucesso!"));
    }
}
