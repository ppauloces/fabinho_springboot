package br.com.smecel.contratos.model;

import java.math.BigDecimal;

public class PagamentoTransferencia extends FormaPagamento {

    public PagamentoTransferencia() {
        super("Transferência bancária");
    }

    @Override
    public String processarRegistro(BigDecimal valor) {
        return "Transferência de " + formatarValor(valor) + " registrada (compensação em até 1 dia útil).";
    }
}
