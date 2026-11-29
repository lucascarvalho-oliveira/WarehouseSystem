package br.api.lucascode.br.warehousesystem.dto.endereco;

import jakarta.validation.constraints.NotBlank;

public record EnderecoRequestDTO(
        @NotBlank String pais,
        @NotBlank String CEP,
        @NotBlank String numero
) {
}
