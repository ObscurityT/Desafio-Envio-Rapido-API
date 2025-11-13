package com.adtt.enviorapido_api.entitiy;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Table(name = "frete")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class Frete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal valorPAC;

    @Column(nullable = false)
    private Integer prazoPAC;

    @Column(nullable = false)
    private BigDecimal valorSEDEX;

    @Column(nullable = false)
    private Integer prazoSEDEX;

    public Frete(BigDecimal valorPAC, Integer prazoPAC, BigDecimal valorSEDEX, Integer prazoSEDEX)
    {
        this.valorPAC = valorPAC;
        this.prazoPAC = prazoPAC;
        this.valorSEDEX = valorSEDEX;
        this.prazoSEDEX = prazoSEDEX;
    }
}
