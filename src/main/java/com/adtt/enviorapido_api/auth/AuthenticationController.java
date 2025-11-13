package com.adtt.enviorapido_api.auth;


import com.adtt.enviorapido_api.auth.dto.RegisterRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticação")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final AuthenticationManager authenticationManager;


    @Operation(summary = "Autenticação de Usuário.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Autenticação bem sucedida.", content = @Content(mediaType = "application/json", examples = @ExampleObject(value = "{\"token\":\"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...\"}"))),
            @ApiResponse(responseCode = "401", description = "Username ou Senha inválidos.", content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(value = "{\"error\":\"Usuário ou senha inválidos\"}"))),
            @ApiResponse(responseCode = "400", description = "username inexistente ou erro inesperado", content = @Content(mediaType = "application/json",
                    examples = @ExampleObject(value = "{\"error\":\"Erro ao processar autenticação\"}")))
    })
    @PostMapping("/authenticate")
    public ResponseEntity<?> authenticate(@RequestBody RegisterRequest request)
    {
        try {
            String username = request.username();
            String password = request.password();

            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

            String token = authenticationService.authenticate(authentication);
            return ResponseEntity.ok(Map.of("token", token));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Usuário ou senha inválidos"));
            } catch (Exception e) {
                return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Erro ao processar autenticação"));
            }
    }
}
