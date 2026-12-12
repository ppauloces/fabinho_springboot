package br.com.smecel.contratos.controller;

import br.com.smecel.contratos.model.Municipio;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/municipios")
public class MunicipioController {

    private final MunicipioService municipioService;

    public MunicipioController(MunicipioService municipioService) {
        this.municipioService = municipioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("menu", "municipios");
        model.addAttribute("municipios", municipioService.listar());
        return "municipios/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("menu", "municipios");
        model.addAttribute("municipio", new Municipio());
        return "municipios/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("menu", "municipios");
        model.addAttribute("municipio", municipioService.buscar(id));
        return "municipios/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid Municipio municipio, BindingResult resultado, Model model,
                         RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            model.addAttribute("menu", "municipios");
            return "municipios/form";
        }
        municipioService.salvar(municipio);
        redirect.addFlashAttribute("sucesso", "Município salvo com sucesso.");
        return "redirect:/municipios";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            municipioService.excluir(id);
            redirect.addFlashAttribute("sucesso", "Município excluído com sucesso.");
        } catch (RegraNegocioException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/municipios";
    }
}
