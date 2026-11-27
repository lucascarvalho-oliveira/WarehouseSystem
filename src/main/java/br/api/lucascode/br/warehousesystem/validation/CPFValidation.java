package br.api.lucascode.br.warehousesystem.validation;

import br.api.lucascode.br.warehousesystem.exception.exceptions.cpf.CPFIncorretoException;
import org.springframework.stereotype.Component;

@Component
public class CPFValidation {
    public boolean confirmaCpf (String cpf){
        if(!heValido(cpf.replaceAll("\\D", ""))){
            throw new CPFIncorretoException("CPF incorreto!");
        }
        return  true;
    }

    public boolean heValido(String cpf){
        return cpf.length() == 11 && validarRepeticao(cpf) && verificarDigitos(cpf);
    }

    public boolean validarRepeticao(String cpf){
        boolean validacao = true;

        for(int i = 1; i < cpf.length() - 1; i++){
            if(cpf.charAt(0) != cpf.charAt(i)){
                validacao = false;
                break;
            }
        }
        return !validacao;
    }

    public boolean verificarDigitos(String cpf){
        int[] peso1 = {10, 9, 8, 7, 6, 5, 4, 3, 2};
        int[] peso2 = {11, 10, 9, 8, 7, 6, 5, 4, 3, 2};

        int noveDigitos = validarDigitos(cpf.substring(0, 10), peso1);
        int dezDigitos = validarDigitos(cpf.substring(0, 11), peso2);

        return noveDigitos == cpf.charAt(10) - '0' && dezDigitos == cpf.charAt(11) - '0';
    }

    public int validarDigitos(String digitos, int[] peso){
        int soma = 0;

        for(int i = 0; i < peso.length; i++){
            int numero = digitos.charAt(i) - '0';
            soma += numero * peso[i];
        }

        int resto = soma % 11;

        if(resto >= 2){
            return 11 - resto;

        }else {
            return 0;
        }
    }
}
