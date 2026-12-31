package br.api.lucascode.br.warehousesystem.service;

import br.api.lucascode.br.warehousesystem.dto.nota.NotaResponseDTO;
import br.api.lucascode.br.warehousesystem.dto.nota.NotaXmlDTO;
import br.api.lucascode.br.warehousesystem.repository.NotaFiscalItemRepository;

public class NotaFiscalItemService {
    private final NotaFiscalItemRepository repositoryNota;

    public NotaFiscalItemService(NotaFiscalItemRepository repositoryNota){
        this.repositoryNota = repositoryNota;
    }

    public NotaResponseDTO SalvarItem(NotaXmlDTO xmlDTO){
        return new NotaResponseDTO("Produto salvo com sucesso!");
    }

}
