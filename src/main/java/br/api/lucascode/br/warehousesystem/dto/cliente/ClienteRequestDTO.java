package br.api.lucascode.br.warehousesystem.dto.cliente;

import br.api.lucascode.br.warehousesystem.dto.endereco.EnderecoRequestDTO;
import br.api.lucascode.br.warehousesystem.model.Cliente;
import br.api.lucascode.br.warehousesystem.model.enums.TipoDocumento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClienteRequestDTO(
        @NotBlank
        String nome,
        @NotBlank
        String telefone,
        @NotBlank
        String email,
        @NotBlank
        String documento,
        @NotNull
        EnderecoRequestDTO endereco
) {
    public Cliente toEntity(TipoDocumento tipo){
        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setTelefone(telefone.replaceAll("\\D", ""));
        cliente.setEmail(email);
        cliente.setDocumento(documento.replaceAll("\\D", ""));
        cliente.setTipoDocumento(tipo);
        return cliente;
    }
}
