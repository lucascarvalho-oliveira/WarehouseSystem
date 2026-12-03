package br.api.lucascode.br.warehousesystem.model;

import br.api.lucascode.br.warehousesystem.model.enums.RoleFuncionario;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_funcionario")
    private Integer idFuncionario;

    private String nome;
    private LocalDate dataNascimento;
    private String telefone;
    private String senha;

    private RoleFuncionario roleFuncionario;

    @ManyToOne
    @JoinColumn(name = "id_empresa")
    private Empresa empresa;
}

