package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.empresa.EmpresaRequestDTO;
import br.api.lucascode.br.warehousesystem.dto.empresa.EmpresaResponseDTO;
import br.api.lucascode.br.warehousesystem.dto.endereco.EnderecoRequestDTO;
import br.api.lucascode.br.warehousesystem.exception.exceptions.CNPJIncorretoExceptions;
import br.api.lucascode.br.warehousesystem.model.Empresa;
import br.api.lucascode.br.warehousesystem.repository.EmpresaRepository;
import br.api.lucascode.br.warehousesystem.validation.CNPJValidation;
import org.springframework.stereotype.Service;

@Service
public class EmpresaService {
    private final EmpresaRepository repositoryEmpresa;
    private final CNPJValidation validationCnpj;
    private final EnderecoService serviceEndereco;

    public EmpresaService(EmpresaRepository repositoryEmpresa, CNPJValidation validationCnpj,
                          EnderecoService serviceEndereco){

        this.repositoryEmpresa = repositoryEmpresa;
        this.validationCnpj = validationCnpj;
        this.serviceEndereco = serviceEndereco;
    }

    public EmpresaResponseDTO salvarEmpresa(EmpresaRequestDTO dtoEmpresa){
        if(!validationCnpj.ConfirmarCnpj(dtoEmpresa.cnpj())){
            throw new CNPJIncorretoExceptions("CNPJ invalido");

        }else if(repositoryEmpresa.existsByCnpj(dtoEmpresa.cnpj())){
            throw  new CNPJIncorretoExceptions("CNPJ cadastrada");
        }

        Empresa empresa = dtoEmpresa.toEntity();

        empresa.setEndereco(serviceEndereco.montarEndereco(dtoEmpresa.endereco()));
        repositoryEmpresa.save(empresa);
        return new EmpresaResponseDTO("Empresa salva com sucesso!");
    }
}
