package com.adtt.enviorapido_api.mapper;

import com.adtt.enviorapido_api.DTO.response.FreteResponseDTO;
import com.adtt.enviorapido_api.DTO.response.MelhorEnvioResponse;
import com.adtt.enviorapido_api.entitiy.Frete;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class FreteMapper {

    public FreteResponseDTO fromMelhorEnvio(List<MelhorEnvioResponse> responses)
    {
        BigDecimal valorPAC = null;
        BigDecimal valorSEDEX = null;
        Integer prazoPAC = null;
        Integer prazoSEDEX = null;

        for (MelhorEnvioResponse response : responses)
        {
            if(response.id() == 1)
            {
                valorPAC = new BigDecimal(response.price());
                prazoPAC = response.delivery_time();
            }
            else if(response.id() == 2)
            {
                valorSEDEX = new BigDecimal(response.price());
                prazoSEDEX = response.delivery_time();
            }
        }

       return new FreteResponseDTO(valorPAC,prazoPAC,valorSEDEX,prazoSEDEX);
    }
}
