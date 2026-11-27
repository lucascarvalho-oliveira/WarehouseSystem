package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.cliente.ClienteResponseDTO;
import br.api.lucascode.br.warehousesystem.exception.exceptions.cpf.CPFIncorretoException;
import br.api.lucascode.br.warehousesystem.exception.exceptions.cnpj.CNPJIncorretoException;
import br.api.lucascode.br.warehousesystem.model.Cliente;
import br.api.lucascode.br.warehousesystem.model.enums.TipoDocumento;
import br.api.lucascode.br.warehousesystem.repository.ClienteRepository;
import br.api.lucascode.br.warehousesystem.validation.CNPJValidation;
import br.api.lucascode.br.warehousesystem.validation.CPFValidation;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {
    private final ClienteRepository repositoryCliente;
    private final CNPJValidation validationCnpj;
    private final CPFValidation validationCpf;

    public ClienteService(ClienteRepository repositoryCliente, CNPJValidation validationCnpj,
                          CPFValidation validationCpf){

        this.repositoryCliente = repositoryCliente;
        this.validationCnpj = validationCnpj;
        this.validationCpf = validationCpf;
    }

    public ClienteResponseDTO salvarCliente(Cliente cliente){
        if(cliente.getTipoDocumento() == TipoDocumento.CPF &&
                !validationCpf.confirmaCpf(cliente.getDocumento())){
            throw new CPFIncorretoException("CPF invalido");
        }
        if(cliente.getTipoDocumento() == TipoDocumento.CNPJ &&
                !validationCnpj.ConfirmarCnpj(cliente.getDocumento())){
            throw new CNPJIncorretoException("CNPJ incorreto");
        }
        repositoryCliente.save(cliente);
        return new ClienteResponseDTO("Clinete salvo com sucesso!");
    }
}
