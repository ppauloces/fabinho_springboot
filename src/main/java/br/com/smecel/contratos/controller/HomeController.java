package br.com.smecel.contratos.controller;

import br.com.smecel.contratos.enums.SituacaoMensalidade;
import br.com.smecel.contratos.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final DashboardService dashboardService;

    public HomeController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("menu", "inicio");
        model.addAttribute("totalMunicipios", dashboardService.totalMunicipios());
        model.addAttribute("contratosAtivos", dashboardService.totalContratosAtivos());
        model.addAttribute("valorMensalAtivos", dashboardService.valorMensalContratosAtivos());
        model.addAttribute("pagas", dashboardService.totalMensalidades(SituacaoMensalidade.PAGA));
        model.addAttribute("pendentes", dashboardService.totalMensalidades(SituacaoMensalidade.PENDENTE));
        model.addAttribute("vencidas", dashboardService.totalMensalidades(SituacaoMensalidade.VENCIDA));
        return "index";
    }
}
