package br.com.smecel.contratos.model;

import br.com.smecel.contratos.enums.SituacaoMensalidade;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Mensalidade extends EntidadeBase implements Descritivel {

    @ManyToOne(optional = false)
    private Contrato contrato;

    private int mesReferencia;

    private int anoReferencia;

    private LocalDate dataVencimento;

    private BigDecimal valor;

    @OneToOne(mappedBy = "mensalidade", cascade = CascadeType.ALL, orphanRemoval = true)
    private Pagamento pagamento;

    public Mensalidade() {
    }

    public Mensalidade(int mesReferencia, int anoReferencia, LocalDate dataVencimento, BigDecimal valor) {
        this.mesReferencia = mesReferencia;
        this.anoReferencia = anoReferencia;
        this.dataVencimento = dataVencimento;
        this.valor = valor;
    }

    public SituacaoMensalidade getSituacao() {
        if (pagamento != null) {
            return SituacaoMensalidade.PAGA;
        }
        if (dataVencimento.isBefore(LocalDate.now())) {
            return SituacaoMensalidade.VENCIDA;
        }
        return SituacaoMensalidade.PENDENTE;
    }

    public String getReferencia() {
        return String.format("%02d/%d", mesReferencia, anoReferencia);
    }

    @Override
    public String getDescricao() {
        return "Mensalidade " + getReferencia() + " - " + contrato.getDescricao();
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public int getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(int mesReferencia) {
        this.mesReferencia = mesReferencia;
    }

    public int getAnoReferencia() {
        return anoReferencia;
    }

    public void setAnoReferencia(int anoReferencia) {
        this.anoReferencia = anoReferencia;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }
}
