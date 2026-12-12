package br.com.smecel.contratos.controller;

import br.com.smecel.contratos.enums.SituacaoMensalidade;
import br.com.smecel.contratos.service.MensalidadeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/mensalidades")
public class MensalidadeController {

    private final MensalidadeService mensalidadeService;

    public MensalidadeController(MensalidadeService mensalidadeService) {
        this.mensalidadeService = mensalidadeService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) SituacaoMensalidade situacao, Model model) {
        model.addAttribute("menu", "mensalidades");
        model.addAttribute("situacaoFiltro", situacao);
        model.addAttribute("situacoes", SituacaoMensalidade.values());
        model.addAttribute("mensalidades", mensalidadeService.listar(situacao));
        return "mensalidades/lista";
    }
}
