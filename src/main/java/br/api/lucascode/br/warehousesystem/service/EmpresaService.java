package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.empresa.EmpresaResponseDTO;
import br.api.lucascode.br.warehousesystem.exception.exceptions.cnpj.CNPJIncorretoException;
import br.api.lucascode.br.warehousesystem.model.Empresa;
import br.api.lucascode.br.warehousesystem.repository.EmpresaRepository;
import br.api.lucascode.br.warehousesystem.validation.CNPJValidation;
import org.springframework.stereotype.Service;

@Service
public class EmpresaService {
    private final EmpresaRepository repositoryEmpresa;
    private final CNPJValidation validationCnpj;

    public EmpresaService(EmpresaRepository repositoryEmpresa, CNPJValidation validationCnpj){
        this.repositoryEmpresa = repositoryEmpresa;
        this.validationCnpj = validationCnpj;
    }

    public EmpresaResponseDTO salvarEmpresa(Empresa empresa){
        if(!validationCnpj.ConfirmarCnpj(empresa.getCnpj())){
            throw new CNPJIncorretoException("CNPJ invalido");
        }

        repositoryEmpresa.save(empresa);
        return new EmpresaResponseDTO("Empresa salva com sucesso!");
    }
}
