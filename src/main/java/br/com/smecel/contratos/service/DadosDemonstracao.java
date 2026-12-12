package br.com.smecel.contratos.service;

import br.com.smecel.contratos.enums.ModalidadeContratacao;
import br.com.smecel.contratos.enums.SituacaoContrato;
import br.com.smecel.contratos.enums.TipoPagamento;
import br.com.smecel.contratos.model.Contrato;
import br.com.smecel.contratos.model.Mensalidade;
import br.com.smecel.contratos.model.Municipio;
import br.com.smecel.contratos.model.Pagamento;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DadosDemonstracao implements CommandLineRunner {

    private final MunicipioService municipioService;
    private final ContratoService contratoService;
    private final PagamentoService pagamentoService;
    private final boolean ativo;

    public DadosDemonstracao(MunicipioService municipioService, ContratoService contratoService,
                             PagamentoService pagamentoService,
                             @Value("${smecel.dados-demonstracao}") boolean ativo) {
        this.municipioService = municipioService;
        this.contratoService = contratoService;
        this.pagamentoService = pagamentoService;
        this.ativo = ativo;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (!ativo || !municipioService.listar().isEmpty()) {
            return;
        }

        Municipio sao = municipioService.salvar(new Municipio("São Luís do Norte", "MA", "12.345.678/0001-90",
                "Maria Souza", "(98) 3222-1000", "educacao@saoluisdonorte.ma.gov.br"));
        Municipio vale = municipioService.salvar(new Municipio("Vale Verde", "PA", "23.456.789/0001-01",
                "João Ferreira", "(91) 3333-2000", "semed@valeverde.pa.gov.br"));
        Municipio serra = municipioService.salvar(new Municipio("Serra Azul", "MG", "34.567.890/0001-12",
                "Ana Lima", "(31) 3444-3000", "educacao@serraazul.mg.gov.br"));
        municipioService.salvar(new Municipio("Campo Belo do Sul", "RS", "45.678.901/0001-23",
                "Carlos Pereira", "(51) 3555-4000", "semed@campobelo.rs.gov.br"));

        LocalDate hoje = LocalDate.now();

        Contrato c1 = novoContrato(sao, "001/2026", "PE 010/2025", ModalidadeContratacao.PREGAO_ELETRONICO,
                hoje.minusMonths(5).withDayOfMonth(10), 12, "4500.00", SituacaoContrato.ATIVO);
        Contrato c2 = novoContrato(vale, "014/2026", "DISP 004/2026", ModalidadeContratacao.DISPENSA_LICITACAO,
                hoje.minusMonths(3).withDayOfMonth(5), 12, "3200.00", SituacaoContrato.ATIVO);
        Contrato c3 = novoContrato(serra, "027/2025", "INEX 002/2025", ModalidadeContratacao.INEXIGIBILIDADE,
                hoje.minusMonths(14).withDayOfMonth(15), 12, "2800.00", SituacaoContrato.ENCERRADO);

        pagarVencidas(c1, 3, TipoPagamento.PIX);
        pagarVencidas(c2, 2, TipoPagamento.ORDEM_BANCARIA);
        pagarVencidas(c3, 12, TipoPagamento.TRANSFERENCIA);
    }

    private Contrato novoContrato(Municipio municipio, String numero, String processo,
                                  ModalidadeContratacao modalidade, LocalDate inicio, int meses,
                                  String valorMensal, SituacaoContrato situacao) {
        Contrato contrato = new Contrato();
        contrato.setMunicipio(municipio);
        contrato.setNumero(numero);
        contrato.setProcessoLicitatorio(processo);
        contrato.setObjeto("Licenciamento de uso do Sistema Integrado de Gestão Educacional");
        contrato.setModalidade(modalidade);
        contrato.setDataInicio(inicio);
        contrato.setDataTermino(inicio.plusMonths(meses).minusDays(1));
        contrato.setValorMensal(new BigDecimal(valorMensal));
        contrato.setSituacao(situacao);
        return contratoService.salvar(contrato, true);
    }

    private void pagarVencidas(Contrato contrato, int quantidade, TipoPagamento tipo) {
        Contrato salvo = contratoService.buscar(contrato.getId());
        int pagas = 0;
        for (Mensalidade mensalidade : salvo.getMensalidades()) {
            if (pagas == quantidade) {
                break;
            }
            Pagamento pagamento = new Pagamento();
            pagamento.setMensalidade(mensalidade);
            pagamento.setDataPagamento(mensalidade.getDataVencimento());
            pagamento.setValorPago(mensalidade.getValor());
            pagamento.setTipo(tipo);
            pagamento.setObservacao("Pagamento de demonstração");
            pagamentoService.registrar(pagamento);
            pagas++;
        }
    }
}
