package br.com.smecel.contratos.controller;

import br.com.smecel.contratos.enums.TipoPagamento;
import br.com.smecel.contratos.model.Mensalidade;
import br.com.smecel.contratos.model.Pagamento;
import br.com.smecel.contratos.service.MensalidadeService;
import br.com.smecel.contratos.service.PagamentoService;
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

import java.time.LocalDate;

@Controller
@RequestMapping("/pagamentos")
public class PagamentoController {

    private final PagamentoService pagamentoService;
    private final MensalidadeService mensalidadeService;

    public PagamentoController(PagamentoService pagamentoService, MensalidadeService mensalidadeService) {
        this.pagamentoService = pagamentoService;
        this.mensalidadeService = mensalidadeService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("menu", "pagamentos");
        model.addAttribute("pagamentos", pagamentoService.listar());
        return "pagamentos/lista";
    }

    @GetMapping("/novo")
    public String novo(@RequestParam(required = false) Long mensalidadeId, Model model) {
        Pagamento pagamento = new Pagamento();
        pagamento.setMensalidade(new Mensalidade());
        pagamento.setDataPagamento(LocalDate.now());
        if (mensalidadeId != null) {
            Mensalidade mensalidade = mensalidadeService.buscar(mensalidadeId);
            pagamento.setMensalidade(mensalidade);
            pagamento.setValorPago(mensalidade.getValor());
        }
        prepararFormulario(model, pagamento);
        return "pagamentos/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid Pagamento pagamento, BindingResult resultado, Model model,
                         RedirectAttributes redirect) {
        if (!resultado.hasErrors()) {
            try {
                String mensagem = pagamentoService.registrar(pagamento);
                redirect.addFlashAttribute("sucesso", mensagem);
                return "redirect:/pagamentos";
            } catch (RegraNegocioException e) {
                model.addAttribute("erro", e.getMessage());
            }
        }
        prepararFormulario(model, pagamento);
        return "pagamentos/form";
    }

    @PostMapping("/{id}/cancelar")
    public String cancelar(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            pagamentoService.cancelar(id);
            redirect.addFlashAttribute("sucesso", "Pagamento cancelado. A mensalidade voltou a ficar em aberto.");
        } catch (RegraNegocioException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/pagamentos";
    }

    private void prepararFormulario(Model model, Pagamento pagamento) {
        model.addAttribute("menu", "pagamentos");
        model.addAttribute("pagamento", pagamento);
        model.addAttribute("mensalidades", mensalidadeService.listarEmAberto());
        model.addAttribute("tipos", TipoPagamento.values());
    }
}
