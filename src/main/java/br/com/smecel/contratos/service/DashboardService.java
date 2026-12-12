package br.com.smecel.contratos.service;

import br.com.smecel.contratos.enums.SituacaoContrato;
import br.com.smecel.contratos.enums.SituacaoMensalidade;
import br.com.smecel.contratos.model.Contrato;
import br.com.smecel.contratos.repository.ContratoRepository;
import br.com.smecel.contratos.repository.MunicipioRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class DashboardService {

    private final MunicipioRepository municipioRepository;
    private final ContratoRepository contratoRepository;
    private final MensalidadeService mensalidadeService;

    public DashboardService(MunicipioRepository municipioRepository, ContratoRepository contratoRepository,
                            MensalidadeService mensalidadeService) {
        this.municipioRepository = municipioRepository;
        this.contratoRepository = contratoRepository;
        this.mensalidadeService = mensalidadeService;
    }

    public long totalMunicipios() {
        return municipioRepository.count();
    }

    public long totalContratosAtivos() {
        return contratoRepository.findBySituacao(SituacaoContrato.ATIVO).size();
    }

    public BigDecimal valorMensalContratosAtivos() {
        BigDecimal total = BigDecimal.ZERO;
        for (Contrato contrato : contratoRepository.findBySituacao(SituacaoContrato.ATIVO)) {
            total = total.add(contrato.getValorMensal());
        }
        return total;
    }

    public long totalMensalidades(SituacaoMensalidade situacao) {
        return mensalidadeService.listar(situacao).size();
    }
}
