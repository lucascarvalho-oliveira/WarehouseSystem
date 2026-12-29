package br.api.lucascode.br.warehousesystem.dto.empresa;

import br.api.lucascode.br.warehousesystem.dto.endereco.EnderecoRequestDTO;
import br.api.lucascode.br.warehousesystem.model.Empresa;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmpresaRequestDTO(
    @NotBlank
    String nome,
    @NotBlank
    String telefone,
    @NotBlank
    String cnpj,
    @NotNull
    EnderecoRequestDTO endereco

) {
    public Empresa toEntity(){
        Empresa empresa = new Empresa();
        empresa.setNome(nome);
        empresa.setTelefone(telefone.replaceAll("\\D", ""));
        empresa.setCnpj(cnpj.replaceAll("\\D", ""));
        return empresa;
    }
}
