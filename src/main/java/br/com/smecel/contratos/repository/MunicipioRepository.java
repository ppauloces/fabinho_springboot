package br.com.smecel.contratos.repository;

import br.com.smecel.contratos.model.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MunicipioRepository extends JpaRepository<Municipio, Long> {

    List<Municipio> findAllByOrderByNomeAsc();
}
