package br.api.lucascode.br.warehousesystem.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empresa")
    private Integer idEmpresa;

    private String nome;
    private String telefone;
    private String cnpj;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_endereco")
    private Endereco endereco;

    @OneToMany(mappedBy = "funcionario")@JsonIgnore
    List<Funcionario> funcionarios;

    @OneToMany(mappedBy = "produto")@JsonIgnore
    List<Produto> produtos;

    @OneToMany(mappedBy = "cliente")@JsonIgnore
    List<Cliente> clientes;

    @OneToMany(mappedBy = "nota_fiscal")@JsonIgnore
    List<NotaFiscal> notasFiscais;
}

