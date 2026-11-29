package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.cep.ViaCepDTO;
import br.api.lucascode.br.warehousesystem.exception.exceptions.cep.CepIncorretoExceptions;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ViaCepService {
    private final RestClient restClient;

    public ViaCepService(RestClient.Builder builder){
        this.restClient = builder
                .baseUrl("https://viacep.com.br/ws")
                .build();
    }

    public ViaCepDTO buscar(String cep){
        String cepLimpo = cep.replaceAll("\\D", "");

        if(cepLimpo.length() != 8){
            throw new CepIncorretoExceptions("Cep incorreto!");
        }

        ViaCepDTO dto = restClient.get()
                .uri("/{cep}/json/", cepLimpo)
                .retrieve()
                .body(ViaCepDTO.class);

        if(dto == null || Boolean.TRUE.equals(dto.erro())){
            throw new CepIncorretoExceptions("Cep não encontrado!");
        }
        return dto;
    }
}
