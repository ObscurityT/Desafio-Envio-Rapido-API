package com.adtt.enviorapido_api.service;

import com.adtt.enviorapido_api.DTO.request.EnvioRequestDTO;
import com.adtt.enviorapido_api.DTO.request.FreteRequestDTO;
import com.adtt.enviorapido_api.DTO.response.EnvioResponseDTO;
import com.adtt.enviorapido_api.DTO.response.FreteResponseDTO;
import com.adtt.enviorapido_api.entitiy.Envio;
import com.adtt.enviorapido_api.entitiy.Frete;
import com.adtt.enviorapido_api.exception.CepInvalidoException;
import com.adtt.enviorapido_api.exception.EnvioNotFoundException;
import com.adtt.enviorapido_api.exception.PesoExcedidoException;
import com.adtt.enviorapido_api.mapper.EnvioMapper;
import com.adtt.enviorapido_api.repository.EnvioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;


@RequiredArgsConstructor
@Service
public class EnvioService {

    private final EnvioRepository repository;
    private final ViaCepService viaCepService;
    private final FreteService freteService;
    private final EnvioMapper envioMapper;

    @Transactional
    public EnvioResponseDTO salvar(EnvioRequestDTO request)
    {
        if(!viaCepService.isCepValido(request.cepOrigem()))
        {
            throw new CepInvalidoException("CEP de origem inválido");
        }
        if(!viaCepService.isCepValido(request.cepDestino()))
        {
            throw new CepInvalidoException("CEP de destino inválido");
        }

        if (request.peso() > 30) {
            throw new PesoExcedidoException("Peso não pode ser maior que 30kg");
        }

            Envio envio = envioMapper.toEnvio(request);

        FreteRequestDTO apiRequest = new FreteRequestDTO(
                new FreteRequestDTO.from(request.cepOrigem()),
                new FreteRequestDTO.to(request.cepDestino()),
                new FreteRequestDTO.Package(request.alturaCaixa(),
                        request.larguraCaixa(),
                        request.comprimentoCaixa(),
                        request.peso()),
                "1,2"
        );

        FreteResponseDTO freteResponseDTO = freteService.conexaoMelhorEnvio(apiRequest);

        Frete frete = new Frete(
                freteResponseDTO.valorPAC(),
                freteResponseDTO.prazoPAC(),
                freteResponseDTO.valorSEDEX(),
                freteResponseDTO.prazoSEDEX()
        );

        envio.setFrete(frete);
        envio = repository.save(envio);
        return envioMapper.toEnvioResponseDTO(envio);
    }


    public EnvioResponseDTO buscarPorId(Long id) {
        Envio envio = repository.findById(id).orElseThrow(() -> new EnvioNotFoundException("Id " + id + " não encontrado"));
        return envioMapper.toEnvioResponseDTO(envio);
    }

    public List<EnvioResponseDTO> listarTodos() {
        List<Envio> envios = repository.findAll();

        return envios.stream().map(envioMapper::toEnvioResponseDTO).toList();
    }

    public EnvioResponseDTO atualizar(Long id, Map<String, Object> update) {
        Envio envio = repository.findById(id).orElseThrow(() -> new EnvioNotFoundException("Id " + id + " não encontrado"));

        envioMapper.updateParcial(envio, update);

        repository.save(envio);
        return  envioMapper.toEnvioResponseDTO(envio);
    }

    public void deletarEnvio(Long id) {
        Envio envio = repository.findById(id).orElseThrow(() -> new EnvioNotFoundException("Id " + id + " não encontrado"));

        repository.delete(envio);
    }

    public boolean existePorId(Long id) {

        return repository.existsById(id);
    }
}
