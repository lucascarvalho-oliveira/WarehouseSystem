package br.api.lucascode.br.warehousesystem.dto.empresa;

import br.api.lucascode.br.warehousesystem.model.Empresa;
import jakarta.validation.constraints.NotBlank;

public record EmpresaRequestDTO(
    @NotBlank
    String nome,
    @NotBlank
    String telefone,
    @NotBlank
    String cnpj
) {
    public Empresa toEntity(){
        Empresa empresa = new Empresa();
        empresa.setNome(nome);
        empresa.setTelefone(telefone.replaceAll("\\D", ""));
        empresa.setCnpj(cnpj.replaceAll("\\D", ""));
        return empresa;
    }
}
