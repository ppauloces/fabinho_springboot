package br.com.smecel.contratos.service;

import br.com.smecel.contratos.model.Contrato;
import br.com.smecel.contratos.model.Mensalidade;
import br.com.smecel.contratos.repository.ContratoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ContratoService {

    private final ContratoRepository contratoRepository;
    private final MunicipioService municipioService;

    public ContratoService(ContratoRepository contratoRepository, MunicipioService municipioService) {
        this.contratoRepository = contratoRepository;
        this.municipioService = municipioService;
    }

    public List<Contrato> listar() {
        return contratoRepository.findAll();
    }

    public Contrato buscar(Long id) {
        return contratoRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Contrato não encontrado."));
    }

    @Transactional
    public Contrato salvar(Contrato contrato, boolean gerarMensalidades) {
        if (contrato.getMunicipio() == null || contrato.getMunicipio().getId() == null) {
            throw new RegraNegocioException("Selecione o município do contrato.");
        }
        contrato.setMunicipio(municipioService.buscar(contrato.getMunicipio().getId()));

        if (contrato.getDataTermino().isBefore(contrato.getDataInicio())) {
            throw new RegraNegocioException("A data de término não pode ser anterior à data de início.");
        }
        if (contrato.getValorTotal() == null) {
            BigDecimal meses = BigDecimal.valueOf(contrato.getQuantidadeMeses());
            contrato.setValorTotal(contrato.getValorMensal().multiply(meses));
        }

        if (contrato.getId() == null) {
            if (gerarMensalidades) {
                gerarMensalidades(contrato);
            }
            return contratoRepository.save(contrato);
        }

        Contrato existente = buscar(contrato.getId());
        existente.setMunicipio(contrato.getMunicipio());
        existente.setNumero(contrato.getNumero());
        existente.setProcessoLicitatorio(contrato.getProcessoLicitatorio());
        existente.setObjeto(contrato.getObjeto());
        existente.setModalidade(contrato.getModalidade());
        existente.setDataInicio(contrato.getDataInicio());
        existente.setDataTermino(contrato.getDataTermino());
        existente.setValorMensal(contrato.getValorMensal());
        existente.setValorTotal(contrato.getValorTotal());
        existente.setSituacao(contrato.getSituacao());
        return contratoRepository.save(existente);
    }

    private void gerarMensalidades(Contrato contrato) {
        for (int i = 0; i < contrato.getQuantidadeMeses(); i++) {
            LocalDate vencimento = contrato.getDataInicio().plusMonths(i);
            Mensalidade mensalidade = new Mensalidade(vencimento.getMonthValue(), vencimento.getYear(),
                    vencimento, contrato.getValorMensal());
            contrato.adicionarMensalidade(mensalidade);
        }
    }

    @Transactional
    public void excluir(Long id) {
        Contrato contrato = buscar(id);
        if (contrato.temPagamentos()) {
            throw new RegraNegocioException("Não é possível excluir " + contrato.getDescricao()
                    + ": existem pagamentos registrados em suas mensalidades.");
        }
        contratoRepository.delete(contrato);
    }
}
