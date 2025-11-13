package com.adtt.enviorapido_api.mapper;

import com.adtt.enviorapido_api.DTO.request.EnvioRequestDTO;
import com.adtt.enviorapido_api.DTO.response.EnvioResponseDTO;
import com.adtt.enviorapido_api.DTO.response.FreteResponseDTO;
import com.adtt.enviorapido_api.entitiy.Envio;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class EnvioMapper {

    public Envio toEnvio(EnvioRequestDTO dto)
    {
        Envio envio = new Envio();
        envio.setNomeRemetente(dto.nomeRemetente());
        envio.setEndereco(dto.endereco());
        envio.setCepOrigem(dto.cepOrigem());
        envio.setCepDestino(dto.cepDestino());
        envio.setPeso(dto.peso());
        envio.setLarguraCaixa(dto.larguraCaixa());
        envio.setAlturaCaixa(dto.alturaCaixa());
        envio.setComprimentoCaixa(dto.comprimentoCaixa());

        return envio;
    }

    public  EnvioResponseDTO toEnvioResponseDTO(Envio envio)
    {
        FreteResponseDTO freteResponseDTO = null;
        if(envio.getFrete() != null)
        {
           freteResponseDTO =  new FreteResponseDTO(
                    envio.getFrete().getValorPAC(),
                    envio.getFrete().getPrazoPAC(),
                    envio.getFrete().getValorSEDEX(),
                    envio.getFrete().getPrazoSEDEX());
        }

        return new EnvioResponseDTO(
                envio.getNomeRemetente(),
                envio.getCepOrigem(),
                envio.getCepDestino(),
                freteResponseDTO,
                "Cálculo de frente realizado com sucesso"
        );
    }

    public void updateParcial(Envio envio, Map <String, Object> update)
    {
        update.forEach((campo, valor) ->
        {
            if (valor == null) return;

            switch (campo) {
                case "nomeRemetente" -> envio.setNomeRemetente((String) valor);
                case "endereco" -> envio.setEndereco((String) valor);
                case "cepOrigem" -> envio.setCepOrigem((String) valor);
                case "cepDestino" -> envio.setCepDestino((String) valor);
                case "peso" -> envio.setPeso(Double.parseDouble(valor.toString()));
                case "altura" -> envio.setAlturaCaixa(Double.parseDouble(valor.toString()));
                case "largura" -> envio.setLarguraCaixa(Double.parseDouble(valor.toString()));
                case "comprimento" -> envio.setComprimentoCaixa(Double.parseDouble(valor.toString()));
            }
        });
    }
}
