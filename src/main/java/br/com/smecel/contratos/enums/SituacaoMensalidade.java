package br.com.smecel.contratos.enums;

public enum SituacaoMensalidade {
    PENDENTE("Pendente", "warning"),
    PAGA("Paga", "success"),
    VENCIDA("Vencida", "danger");

    private final String descricao;
    private final String cor;

    SituacaoMensalidade(String descricao, String cor) {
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
