package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.config.PasswordConfig;
import br.api.lucascode.br.warehousesystem.dto.funcionario.FuncionarioRequestDTO;
import br.api.lucascode.br.warehousesystem.dto.funcionario.FuncionarioResponseDTO;
import br.api.lucascode.br.warehousesystem.exception.exceptions.SenhaIncorretaExceptions;
import br.api.lucascode.br.warehousesystem.exception.exceptions.TelefoneIncorretoExceptions;
import br.api.lucascode.br.warehousesystem.model.Funcionario;
import br.api.lucascode.br.warehousesystem.repository.FuncionarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repositoryFuncionario;
    private final PasswordEncoder passwordEncoder;

    public FuncionarioService(FuncionarioRepository repositoryFuncionario, PasswordEncoder passwordEncoder){
        this.repositoryFuncionario = repositoryFuncionario;
        this.passwordEncoder = passwordEncoder;
    }

    public FuncionarioResponseDTO salvarFuncionario(FuncionarioRequestDTO dtoFuncionario){
        Funcionario funcionario = dtoFuncionario.toEntity();

        if(dtoFuncionario.telefone().length() != 9){
            throw new TelefoneIncorretoExceptions("Numero de telefone incorreto");
        }

        boolean temSimbolos = dtoFuncionario.senha().matches(".*[^a-zA-Z0-9].*");
        boolean temCaixaAlta = dtoFuncionario.senha().matches(".*[A-Z].*");

        if(!temSimbolos && !temCaixaAlta){
            throw new SenhaIncorretaExceptions("Senha precisa ter no mínimo uma letra maiúscula e um simbolo");
        }

        funcionario.setSenha(passwordEncoder.encode(dtoFuncionario.senha()));
        repositoryFuncionario.save(funcionario);
        return new FuncionarioResponseDTO("Funcionário salvo com sucesso");
    }
}
