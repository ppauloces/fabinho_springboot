package br.com.smecel.contratos.model;

import java.math.BigDecimal;

public class PagamentoOrdemBancaria extends FormaPagamento {

    public PagamentoOrdemBancaria() {
        super("Ordem bancária");
    }

    @Override
    public String processarRegistro(BigDecimal valor) {
        return "Ordem bancária de " + formatarValor(valor) + " registrada (emitida pelo município).";
    }
}
