package br.api.lucascode.br.warehousesystem.dto.funcionario;

import br.api.lucascode.br.warehousesystem.model.Funcionario;
import br.api.lucascode.br.warehousesystem.model.enums.RoleFuncionario;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record FuncionarioRequestDTO(
        @NotBlank
        String nome,
        @NotBlank
        @Past
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate dataNascimento,
        @NotBlank
        String telefone,
        @NotBlank
        String senha,
        RoleFuncionario roleFuncionario
) {
    public Funcionario toEntity(){
        Funcionario funcionario = new Funcionario();
        funcionario.setNome(nome);
        funcionario.setDataNascimento(dataNascimento);
        funcionario.setTelefone(telefone.replaceAll("\\D", ""));
        funcionario.setRoleFuncionario(roleFuncionario);
        return funcionario;
    }
}
