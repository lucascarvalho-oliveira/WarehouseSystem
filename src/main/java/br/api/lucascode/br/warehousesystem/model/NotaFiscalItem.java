package br.api.lucascode.br.warehousesystem.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class NotaFiscalItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nota_fiscal_item")
    private Integer id;

    @ManyToOne
    @MapsId("idProduto")
    @JoinColumn(name = "id_produto")
    private Produto produto;

    @ManyToOne
    @MapsId("idNotaFiscal")
    @JoinColumn(name = "id_nota_fiscal")
    private NotaFiscal notaFiscal;

    @Positive
    private Integer quantidade;
    @Positive
    private BigDecimal precoUnitario;

    @Column(insertable = false, updatable = false)
    private BigDecimal precoTotal;

}
