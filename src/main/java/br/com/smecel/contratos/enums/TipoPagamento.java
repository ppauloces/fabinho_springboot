package br.com.smecel.contratos.enums;

import br.com.smecel.contratos.model.FormaPagamento;
import br.com.smecel.contratos.model.PagamentoOrdemBancaria;
import br.com.smecel.contratos.model.PagamentoPix;
import br.com.smecel.contratos.model.PagamentoTransferencia;

public enum TipoPagamento {
    PIX("PIX"),
    TRANSFERENCIA("Transferência bancária"),
    ORDEM_BANCARIA("Ordem bancária");

    private final String descricao;

    TipoPagamento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public FormaPagamento criarForma() {
        switch (this) {
            case PIX:
                return new PagamentoPix();
            case TRANSFERENCIA:
                return new PagamentoTransferencia();
            default:
                return new PagamentoOrdemBancaria();
        }
    }
}
