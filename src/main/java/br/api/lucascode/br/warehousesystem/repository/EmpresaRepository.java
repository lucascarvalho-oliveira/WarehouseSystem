package br.api.lucascode.br.warehousesystem.repository;

import br.api.lucascode.br.warehousesystem.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    boolean existsByCnpj(String cnpj);
}
