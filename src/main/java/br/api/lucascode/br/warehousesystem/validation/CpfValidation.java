package br.api.lucascode.br.warehousesystem.validation;

import br.api.lucascode.br.warehousesystem.exception.exceptions.cpf.CPFIncorretoException;
import org.springframework.stereotype.Component;

@Component
public class CpfValidation {
    public boolean confirmaCpf (String cpf){
        if(!heValido(cpf.replaceAll("\\D", ""))){
            throw new CPFIncorretoException("CPF incorreto!");
        }
        return  true;
    }

    public boolean heValido(String cpf){
        return cpf.length() == 11 && heIqual(cpf);
    }

    public boolean heIqual(String cpf){
        boolean validacao = true;

        for(int i = 1; i < cpf.length() - 1; i++){
            if(cpf.charAt(0) != cpf.charAt(i)){
                validacao = false;
                break;
            }
        }
        return !validacao;
    }
}
