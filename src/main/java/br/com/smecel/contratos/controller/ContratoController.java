package br.com.smecel.contratos.controller;

import br.com.smecel.contratos.enums.ModalidadeContratacao;
import br.com.smecel.contratos.enums.SituacaoContrato;
import br.com.smecel.contratos.model.Contrato;
import br.com.smecel.contratos.model.Municipio;
import br.com.smecel.contratos.service.ContratoService;
import br.com.smecel.contratos.service.MunicipioService;
import br.com.smecel.contratos.service.RegraNegocioException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/contratos")
public class ContratoController {

    private final ContratoService contratoService;
    private final MunicipioService municipioService;

    public ContratoController(ContratoService contratoService, MunicipioService municipioService) {
        this.contratoService = contratoService;
        this.municipioService = municipioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("menu", "contratos");
        model.addAttribute("contratos", contratoService.listar());
        return "contratos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        Contrato contrato = new Contrato();
        contrato.setMunicipio(new Municipio());
        prepararFormulario(model, contrato);
        return "contratos/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        prepararFormulario(model, contratoService.buscar(id));
        return "contratos/form";
    }

    @GetMapping("/{id}")
    public String visualizar(@PathVariable Long id, Model model) {
        model.addAttribute("menu", "contratos");
        model.addAttribute("contrato", contratoService.buscar(id));
        return "contratos/detalhe";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid Contrato contrato, BindingResult resultado,
                         @RequestParam(defaultValue = "false") boolean gerarMensalidades,
                         Model model, RedirectAttributes redirect) {
        if (!resultado.hasErrors()) {
            try {
                Contrato salvo = contratoService.salvar(contrato, gerarMensalidades);
                redirect.addFlashAttribute("sucesso", "Contrato salvo com sucesso.");
                return "redirect:/contratos/" + salvo.getId();
            } catch (RegraNegocioException e) {
                model.addAttribute("erro", e.getMessage());
            }
        }
        prepararFormulario(model, contrato);
        return "contratos/form";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            contratoService.excluir(id);
            redirect.addFlashAttribute("sucesso", "Contrato excluído com sucesso.");
        } catch (RegraNegocioException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/contratos";
    }

    private void prepararFormulario(Model model, Contrato contrato) {
        model.addAttribute("menu", "contratos");
        model.addAttribute("contrato", contrato);
        model.addAttribute("municipios", municipioService.listar());
        model.addAttribute("modalidades", ModalidadeContratacao.values());
        model.addAttribute("situacoes", SituacaoContrato.values());
    }
}
