package br.api.lucascode.br.warehousesystem.dto.nota;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class NotaXmlDTO {
    @JsonProperty("NFe")
    private Nfe nfe;

    @Getter @Setter
    public static class Nfe {
        @JsonProperty("infNFe")
        private InfNfe infNfe;
    }

    @Getter @Setter
    public static class InfNfe {
        @JacksonXmlProperty(isAttribute = true, localName = "Id")
        private String id;

        @JsonProperty("ide")
        private Ide ide;

        @JsonProperty("emit")
        private Emitente emitente;

        @JacksonXmlElementWrapper(useWrapping = false)
        @JsonProperty("det")
        private List<Item> itens;
    }

    @Getter @Setter
    public static class Ide {
        @JsonProperty("nNF")
        private String numero;
        @JsonProperty("serie")
        private String serie;
        @JsonProperty("dhEmi")
        private String dataEmissao;
    }

    @Getter @Setter
    public static class Emitente {
        @JsonProperty("CNPJ")
        private String cnpj;
        @JsonProperty("xNome")
        private String nome;
    }

    @Getter @Setter
    public static class Item {
        @JsonProperty("prod")
        private ProdutoXml produto;
    }

    @Getter @Setter
    public static class ProdutoXml {
        @JsonProperty("cProd")
        private String codigo;
        @JsonProperty("cEAN")
        private String codigoBarras;
        @JsonProperty("xProd")
        private String nome;
        @JsonProperty("qCom")
        private BigDecimal quantidade;
        @JsonProperty("vUnCom")
        private BigDecimal valorUnitario;
    }
}
