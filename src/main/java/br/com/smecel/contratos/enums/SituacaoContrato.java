package br.com.smecel.contratos.enums;

public enum SituacaoContrato {
    ATIVO("Ativo", "success"),
    ENCERRADO("Encerrado", "secondary"),
    CANCELADO("Cancelado", "danger");

    private final String descricao;
    private final String cor;

    SituacaoContrato(String descricao, String cor) {
        this.descricao = descricao;
        this.cor = cor;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCor() {
        return cor;
    }
}
