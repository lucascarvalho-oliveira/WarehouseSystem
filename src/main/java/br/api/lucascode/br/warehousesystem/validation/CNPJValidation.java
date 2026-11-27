package br.api.lucascode.br.warehousesystem.validation;

import br.api.lucascode.br.warehousesystem.exception.exceptions.cnpj.CNPJIncorretoException;
import org.springframework.stereotype.Component;

@Component
public class CNPJValidation {

    public boolean ConfirmarCnpj (String cnpj){
        if(!ehValido(cnpj.replaceAll("\\D", ""))){
            throw new CNPJIncorretoException("CNPJ inválido");
        }
        return true;
    }

    private boolean ehValido(String cnpj){
        return cnpj.length() == 14 && validarRepeticao(cnpj) && verificarDigitos(cnpj);
    }

    private boolean validarRepeticao(String cnpj){
        boolean ehIguais = true;

        for(int i = 1; i < cnpj.length(); i++){
            if(cnpj.charAt(0) != cnpj.charAt(i)){
                ehIguais = false;
                break;
            }
        }
        return !ehIguais;
    }

    private boolean verificarDigitos(String cnpj){
        int[] peso1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int[] peso2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

        int primeiroDigito = validarDigito(cnpj.substring(0, 12), peso1);
        int segundoDigito = validarDigito(cnpj.substring(0, 13), peso2);

        return primeiroDigito == cnpj.charAt(12) - '0' && segundoDigito == cnpj.charAt(13) - '0';
    }

    private int validarDigito(String cnpj, int[] peso){
        int soma = 0;

        for(int i = 0; i < cnpj.length(); i++){
            int numero = cnpj.charAt(i) - '0';
            soma += numero * peso[i];
        }

        int restoDivisao = soma % 11;

        if(restoDivisao < 2){
            return 0;
        }else{
            return 11 - restoDivisao;
        }
    }
}
