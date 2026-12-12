package br.com.smecel.contratos.enums;

public enum ModalidadeContratacao {
    PREGAO_ELETRONICO("Pregão eletrônico"),
    DISPENSA_LICITACAO("Dispensa de licitação"),
    INEXIGIBILIDADE("Inexigibilidade");

    private final String descricao;

    ModalidadeContratacao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
