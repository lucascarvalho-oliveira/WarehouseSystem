package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.cliente.ClienteRequestDTO;
import br.api.lucascode.br.warehousesystem.dto.cliente.ClienteResponseDTO;
import br.api.lucascode.br.warehousesystem.exception.exceptions.CPFIncorretoExceptions;
import br.api.lucascode.br.warehousesystem.exception.exceptions.CNPJIncorretoExceptions;
import br.api.lucascode.br.warehousesystem.exception.exceptions.TelefoneIncorretoExceptions;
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
    private final EnderecoService serviceEndereco;

    public ClienteService(ClienteRepository repositoryCliente, CNPJValidation validationCnpj,
                          CPFValidation validationCpf, EnderecoService serviceEndereco){

        this.repositoryCliente = repositoryCliente;
        this.validationCnpj = validationCnpj;
        this.validationCpf = validationCpf;
        this.serviceEndereco = serviceEndereco;
    }

    public ClienteResponseDTO salvarCliente(ClienteRequestDTO dtoCliente){
        String documento = dtoCliente.documento();
        TipoDocumento  tipo;

        if(dtoCliente.telefone().length() != 9){
            throw new TelefoneIncorretoExceptions("Numero de telefone incorreto");
        }

        if(documento.length() == 11) {
            if (!validationCpf.confirmaCpf(dtoCliente.documento())){
                throw new CPFIncorretoExceptions("CPF invalido");

            }else if(repositoryCliente.existsByDocumento(documento)){
                throw new CPFIncorretoExceptions("CPF cadastrado");

            }else {
                tipo = TipoDocumento.CPF;
            }

        }else {
            if (!validationCnpj.ConfirmarCnpj(dtoCliente.documento())){
                throw new CNPJIncorretoExceptions("CNPJ incorreto");

            }else if(repositoryCliente.existsByDocumento(documento)){
                throw new CNPJIncorretoExceptions("CNPJ cadastrado");

            }else {
                tipo = TipoDocumento.CNPJ;
            }
        }

        Cliente cliente = dtoCliente.toEntity(tipo);

        cliente.setEndereco(serviceEndereco.montarEndereco(dtoCliente.endereco()));
        repositoryCliente.save(cliente);
        return new ClienteResponseDTO("Cliente salvo com sucesso!");
    }
}
