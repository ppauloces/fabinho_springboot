package br.com.smecel.contratos.model;

import java.math.BigDecimal;

public class PagamentoPix extends FormaPagamento {

    public PagamentoPix() {
        super("PIX");
    }

    @Override
    public String processarRegistro(BigDecimal valor) {
        return "PIX de " + formatarValor(valor) + " registrado (confirmação imediata).";
    }
}
