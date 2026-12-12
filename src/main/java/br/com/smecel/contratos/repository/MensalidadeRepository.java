package br.com.smecel.contratos.repository;

import br.com.smecel.contratos.model.Mensalidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MensalidadeRepository extends JpaRepository<Mensalidade, Long> {

    List<Mensalidade> findAllByOrderByDataVencimentoAsc();
}
