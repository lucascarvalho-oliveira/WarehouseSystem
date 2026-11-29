package br.api.lucascode.br.warehousesystem.dto.cep;

public record ViaCepDTO(
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf,
        Boolean erro

) {
}
