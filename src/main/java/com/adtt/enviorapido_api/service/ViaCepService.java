package com.adtt.enviorapido_api.service;

import com.adtt.enviorapido_api.DTO.response.ViaCepResponseDTO;
import com.adtt.enviorapido_api.exception.CepInvalidoException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ViaCepService {

    private final RestTemplate restTemplate;

    public ViaCepService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Boolean isCepValido(String cep)
    {
        try {
            String url = "https://viacep.com.br/ws/{cep}/json/";
            ViaCepResponseDTO response = restTemplate.getForObject(url, ViaCepResponseDTO.class, cep);

            if (response == null || Boolean.TRUE.equals(response.erro())) {
                return false;
            }

            return true;
        } catch (Exception e)
        {
            throw new CepInvalidoException("Não foi possível validar o CEP: " + cep);
        }
    }
}
