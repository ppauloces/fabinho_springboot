package br.com.smecel.contratos.service;

import br.com.smecel.contratos.enums.SituacaoMensalidade;
import br.com.smecel.contratos.model.Mensalidade;
import br.com.smecel.contratos.repository.MensalidadeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MensalidadeService {

    private final MensalidadeRepository mensalidadeRepository;

    public MensalidadeService(MensalidadeRepository mensalidadeRepository) {
        this.mensalidadeRepository = mensalidadeRepository;
    }

    public List<Mensalidade> listar(SituacaoMensalidade situacao) {
        List<Mensalidade> todas = mensalidadeRepository.findAllByOrderByDataVencimentoAsc();
        if (situacao == null) {
            return todas;
        }
        List<Mensalidade> filtradas = new ArrayList<>();
        for (Mensalidade mensalidade : todas) {
            if (mensalidade.getSituacao() == situacao) {
                filtradas.add(mensalidade);
            }
        }
        return filtradas;
    }

    public List<Mensalidade> listarEmAberto() {
        List<Mensalidade> abertas = new ArrayList<>();
        for (Mensalidade mensalidade : mensalidadeRepository.findAllByOrderByDataVencimentoAsc()) {
            if (mensalidade.getPagamento() == null) {
                abertas.add(mensalidade);
            }
        }
        return abertas;
    }

    public Mensalidade buscar(Long id) {
        return mensalidadeRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Mensalidade não encontrada."));
    }
}
