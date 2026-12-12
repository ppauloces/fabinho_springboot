package br.com.smecel.contratos.repository;

import br.com.smecel.contratos.enums.SituacaoContrato;
import br.com.smecel.contratos.model.Contrato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContratoRepository extends JpaRepository<Contrato, Long> {

    List<Contrato> findBySituacao(SituacaoContrato situacao);
}
