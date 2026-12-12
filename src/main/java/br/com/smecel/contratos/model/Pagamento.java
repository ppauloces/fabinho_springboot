package br.com.smecel.contratos.model;

import br.com.smecel.contratos.enums.TipoPagamento;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Pagamento extends EntidadeBase implements Descritivel {

    @OneToOne(optional = false)
    @JoinColumn(unique = true)
    private Mensalidade mensalidade;

    @NotNull(message = "Informe a data do pagamento")
    private LocalDate dataPagamento;

    @NotNull(message = "Informe o valor pago")
    @Positive(message = "O valor pago deve ser positivo")
    private BigDecimal valorPago;

    @NotNull(message = "Selecione a forma de pagamento")
    @Enumerated(EnumType.STRING)
    private TipoPagamento tipo;

    @Column(length = 300)
    private String observacao;

    public Pagamento() {
    }

    public FormaPagamento getForma() {
        return tipo.criarForma();
    }

    @Override
    public String getDescricao() {
        return "Pagamento via " + getForma().getNome();
    }

    public Mensalidade getMensalidade() {
        return mensalidade;
    }

    public void setMensalidade(Mensalidade mensalidade) {
        this.mensalidade = mensalidade;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }

    public void setValorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
    }

    public TipoPagamento getTipo() {
        return tipo;
    }

    public void setTipo(TipoPagamento tipo) {
        this.tipo = tipo;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}
