package br.com.smecel.contratos.model;

import br.com.smecel.contratos.enums.ModalidadeContratacao;
import br.com.smecel.contratos.enums.SituacaoContrato;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Contrato extends EntidadeBase implements Descritivel {

    @ManyToOne
    private Municipio municipio;

    @NotBlank(message = "Informe o número do contrato")
    private String numero;

    @NotBlank(message = "Informe o número do processo licitatório")
    private String processoLicitatorio;

    @NotBlank(message = "Informe o objeto do contrato")
    @Column(length = 500)
    private String objeto;

    @NotNull(message = "Selecione a modalidade")
    @Enumerated(EnumType.STRING)
    private ModalidadeContratacao modalidade;

    @NotNull(message = "Informe a data de início")
    private LocalDate dataInicio;

    @NotNull(message = "Informe a data de término")
    private LocalDate dataTermino;

    @NotNull(message = "Informe o valor mensal")
    @Positive(message = "O valor mensal deve ser positivo")
    private BigDecimal valorMensal;

    @Positive(message = "O valor total deve ser positivo")
    private BigDecimal valorTotal;

    @NotNull(message = "Selecione a situação")
    @Enumerated(EnumType.STRING)
    private SituacaoContrato situacao = SituacaoContrato.ATIVO;

    @OneToMany(mappedBy = "contrato", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("dataVencimento")
    private List<Mensalidade> mensalidades = new ArrayList<>();

    public Contrato() {
    }

    @Override
    public String getDescricao() {
        return "Contrato " + numero;
    }

    public void adicionarMensalidade(Mensalidade mensalidade) {
        mensalidade.setContrato(this);
        mensalidades.add(mensalidade);
    }

    public int getQuantidadeMeses() {
        long meses = ChronoUnit.MONTHS.between(dataInicio, dataTermino.plusDays(1));
        return (int) Math.max(meses, 1);
    }

    public boolean temPagamentos() {
        for (Mensalidade mensalidade : mensalidades) {
            if (mensalidade.getPagamento() != null) {
                return true;
            }
        }
        return false;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getProcessoLicitatorio() {
        return processoLicitatorio;
    }

    public void setProcessoLicitatorio(String processoLicitatorio) {
        this.processoLicitatorio = processoLicitatorio;
    }

    public String getObjeto() {
        return objeto;
    }

    public void setObjeto(String objeto) {
        this.objeto = objeto;
    }

    public ModalidadeContratacao getModalidade() {
        return modalidade;
    }

    public void setModalidade(ModalidadeContratacao modalidade) {
        this.modalidade = modalidade;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataTermino() {
        return dataTermino;
    }

    public void setDataTermino(LocalDate dataTermino) {
        this.dataTermino = dataTermino;
    }

    public BigDecimal getValorMensal() {
        return valorMensal;
    }

    public void setValorMensal(BigDecimal valorMensal) {
        this.valorMensal = valorMensal;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public SituacaoContrato getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoContrato situacao) {
        this.situacao = situacao;
    }

    public List<Mensalidade> getMensalidades() {
        return mensalidades;
    }

    public void setMensalidades(List<Mensalidade> mensalidades) {
        this.mensalidades = mensalidades;
    }
}
