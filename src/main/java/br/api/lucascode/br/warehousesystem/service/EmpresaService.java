package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.empresa.EmpresaResponseDTO;
import br.api.lucascode.br.warehousesystem.exception.exceptions.cnpj.CNPJIncorretoException;
import br.api.lucascode.br.warehousesystem.model.Empresa;
import br.api.lucascode.br.warehousesystem.repository.EmpresaRepository;
import br.api.lucascode.br.warehousesystem.validation.CnpjValidation;
import org.springframework.stereotype.Service;

@Service
public class EmpresaService {
    private final EmpresaRepository repositoryEmpresa;
    private final CnpjValidation validationCnpj;

    public EmpresaService(EmpresaRepository repositoryEmpresa, CnpjValidation validationCnpj){
        this.repositoryEmpresa = repositoryEmpresa;
        this.validationCnpj = validationCnpj;
    }

    public EmpresaResponseDTO salvarEmpresa(Empresa empresa){
        if(!validationCnpj.ComfirmarCnpj(empresa.getCnpj())){
            throw new CNPJIncorretoException("CNPJ invalido");
        }

        repositoryEmpresa.save(empresa);
        return new EmpresaResponseDTO("Empresa salva com sucesso!");
    }
}
