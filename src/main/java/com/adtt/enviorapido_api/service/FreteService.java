package com.adtt.enviorapido_api.service;

import com.adtt.enviorapido_api.DTO.request.FreteRequestDTO;
import com.adtt.enviorapido_api.DTO.response.FreteResponseDTO;
import com.adtt.enviorapido_api.DTO.response.MelhorEnvioResponse;
import com.adtt.enviorapido_api.mapper.FreteMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

@Service
public class FreteService {

    private static final String endpoint = "https://sandbox.melhorenvio.com.br/api/v2/me/shipment/calculate";
    private RestTemplate restTemplate;

    @Value("${melhorenvio.token}")
    private String token;
    private final FreteMapper freteMapper;

    public FreteService(RestTemplate restTemplate, FreteMapper freteMapper) {
        this.restTemplate =restTemplate;
        this.freteMapper = freteMapper;
    }

    public FreteResponseDTO conexaoMelhorEnvio(FreteRequestDTO request)
    {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);
        headers.set("User-Agent", "EnvioRapidoAPI (adtt@gft.com)");

        HttpEntity<FreteRequestDTO> httpEntity = new HttpEntity<>(request, headers);

        ResponseEntity<MelhorEnvioResponse[]>response =restTemplate.exchange(endpoint, HttpMethod.POST, httpEntity, MelhorEnvioResponse[].class);

        List<MelhorEnvioResponse> lista =Arrays.asList(response.getBody());
        return freteMapper.fromMelhorEnvio(lista);
    }
}
