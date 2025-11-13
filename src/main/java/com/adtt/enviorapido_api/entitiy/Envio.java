package com.adtt.enviorapido_api.entitiy;


import jakarta.persistence.*;
import lombok.*;

@Table(name = "envios")
@Entity
@EqualsAndHashCode
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Envio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nomeRemetente;

    @Column(nullable = false, length = 150)
    private String endereco;

    @Column(nullable = false, length = 8)
    private String cepOrigem;

    @Column(nullable = false, length = 8)
    private String cepDestino;

    @Column(nullable = false)
    private Double peso;

    @Column(nullable = false)
    private Double alturaCaixa;

    @Column(nullable = false)
    private Double larguraCaixa;


    @Column(nullable = false)
    private Double comprimentoCaixa;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "frete_id", referencedColumnName = "id",nullable = false)
    private Frete frete;
}
