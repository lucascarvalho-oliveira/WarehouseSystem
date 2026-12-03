package br.api.lucascode.br.warehousesystem.repository;

import br.api.lucascode.br.warehousesystem.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {
}
