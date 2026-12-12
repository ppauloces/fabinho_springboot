package br.com.smecel.contratos.model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public abstract class FormaPagamento {

    private final String nome;

    protected FormaPagamento(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract String processarRegistro(BigDecimal valor);

    protected String formatarValor(BigDecimal valor) {
        return NumberFormat.getCurrencyInstance(new Locale("pt", "BR")).format(valor);
    }
}
