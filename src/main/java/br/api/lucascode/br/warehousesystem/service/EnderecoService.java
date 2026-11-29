package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.cep.ViaCepDTO;
import br.api.lucascode.br.warehousesystem.dto.endereco.EnderecoRequestDTO;
import br.api.lucascode.br.warehousesystem.dto.endereco.EnderecoResponseDTO;
import br.api.lucascode.br.warehousesystem.model.Endereco;
import br.api.lucascode.br.warehousesystem.repository.EnderecoRepository;
import org.springframework.stereotype.Service;

@Service
public class EnderecoService {
    private final EnderecoRepository repositoryEndereco;
    private final ViaCepService serviceCep;

    public EnderecoService(EnderecoRepository repositoryEndereco, ViaCepService serviceCep){
        this.repositoryEndereco = repositoryEndereco;
        this.serviceCep = serviceCep;
    }

    public EnderecoResponseDTO salvarEndereco(EnderecoRequestDTO dto){
        ViaCepDTO cepDTO = serviceCep.buscar(dto.CEP());

        Endereco endereco = new Endereco();
        endereco.setPais(dto.pais());
        endereco.setCEP(cepDTO.cep());
        endereco.setRua(cepDTO.logradouro());
        endereco.setBairro(cepDTO.bairro());
        endereco.setNumero(dto.numero());
        endereco.setCidade(cepDTO.localidade());
        endereco.setEstado(cepDTO.uf());

        repositoryEndereco.save(endereco);
        return new EnderecoResponseDTO("Endereço salvo com sucesso");
    }
}
