package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.cep.ViaCepDTO;
import br.api.lucascode.br.warehousesystem.dto.endereco.EnderecoRequestDTO;
import br.api.lucascode.br.warehousesystem.model.Endereco;
import org.springframework.stereotype.Service;

@Service
public class EnderecoService {
    private final ViaCepService serviceCep;

    public EnderecoService(ViaCepService serviceCep){
        this.serviceCep = serviceCep;
    }

    public Endereco montarEndereco(EnderecoRequestDTO dto){
        ViaCepDTO cepDTO = serviceCep.buscar(dto.CEP());

        Endereco endereco = new Endereco();
        endereco.setPais(dto.pais());
        endereco.setCEP(cepDTO.cep());
        endereco.setRua(cepDTO.logradouro());
        endereco.setBairro(cepDTO.bairro());
        endereco.setNumero(dto.numero());
        endereco.setCidade(cepDTO.localidade());
        endereco.setEstado(cepDTO.uf());

        return endereco;
    }
}
