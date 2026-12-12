package br.com.smecel.contratos.repository;

import br.com.smecel.contratos.model.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

    List<Pagamento> findAllByOrderByDataPagamentoDesc();
}
