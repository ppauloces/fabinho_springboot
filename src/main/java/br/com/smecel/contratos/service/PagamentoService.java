package br.com.smecel.contratos.service;

import br.com.smecel.contratos.model.Mensalidade;
import br.com.smecel.contratos.model.Pagamento;
import br.com.smecel.contratos.repository.MensalidadeRepository;
import br.com.smecel.contratos.repository.PagamentoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final MensalidadeRepository mensalidadeRepository;
    private final MensalidadeService mensalidadeService;

    public PagamentoService(PagamentoRepository pagamentoRepository, MensalidadeRepository mensalidadeRepository,
                            MensalidadeService mensalidadeService) {
        this.pagamentoRepository = pagamentoRepository;
        this.mensalidadeRepository = mensalidadeRepository;
        this.mensalidadeService = mensalidadeService;
    }

    public List<Pagamento> listar() {
        return pagamentoRepository.findAllByOrderByDataPagamentoDesc();
    }

    @Transactional
    public String registrar(Pagamento pagamento) {
        if (pagamento.getMensalidade() == null || pagamento.getMensalidade().getId() == null) {
            throw new RegraNegocioException("Selecione a mensalidade que está sendo paga.");
        }
        Mensalidade mensalidade = mensalidadeService.buscar(pagamento.getMensalidade().getId());

        if (mensalidade.getPagamento() != null) {
            throw new RegraNegocioException("Esta mensalidade já possui um pagamento registrado.");
        }
        if (pagamento.getValorPago().compareTo(mensalidade.getValor()) != 0) {
            throw new RegraNegocioException("Apenas pagamento integral é permitido. Valor da mensalidade: R$ "
                    + mensalidade.getValor());
        }

        pagamento.setMensalidade(mensalidade);
        mensalidade.setPagamento(pagamento);
        mensalidadeRepository.save(mensalidade);

        return pagamento.getForma().processarRegistro(pagamento.getValorPago());
    }

    @Transactional
    public void cancelar(Long id) {
        Pagamento pagamento = pagamentoRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Pagamento não encontrado."));
        Mensalidade mensalidade = pagamento.getMensalidade();
        mensalidade.setPagamento(null);
        mensalidadeRepository.save(mensalidade);
    }
}
