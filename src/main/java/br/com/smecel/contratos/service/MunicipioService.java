package br.com.smecel.contratos.service;

import br.com.smecel.contratos.model.Municipio;
import br.com.smecel.contratos.repository.MunicipioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MunicipioService {

    private final MunicipioRepository municipioRepository;

    public MunicipioService(MunicipioRepository municipioRepository) {
        this.municipioRepository = municipioRepository;
    }

    public List<Municipio> listar() {
        return municipioRepository.findAllByOrderByNomeAsc();
    }

    public Municipio buscar(Long id) {
        return municipioRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Município não encontrado."));
    }

    public Municipio salvar(Municipio municipio) {
        return municipioRepository.save(municipio);
    }

    public void excluir(Long id) {
        Municipio municipio = buscar(id);
        if (!municipio.getContratos().isEmpty()) {
            throw new RegraNegocioException("Não é possível excluir " + municipio.getDescricao()
                    + ": existem " + municipio.getContratos().size() + " contrato(s) vinculado(s).");
        }
        municipioRepository.delete(municipio);
    }
}
