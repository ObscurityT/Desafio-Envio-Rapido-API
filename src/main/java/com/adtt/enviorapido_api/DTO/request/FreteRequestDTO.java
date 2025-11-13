package com.adtt.enviorapido_api.DTO.request;

import com.adtt.enviorapido_api.entitiy.Envio;
import jakarta.persistence.criteria.From;
import org.aspectj.weaver.loadtime.Options;

import java.util.List;

public record FreteRequestDTO(from from, to to, Package pacote, String services) {
    public record from(String postal_code){}
    public record to(String postal_code){}
    public record Package(
            double height,
            double width,
            double length,
            double weight) {}
}
