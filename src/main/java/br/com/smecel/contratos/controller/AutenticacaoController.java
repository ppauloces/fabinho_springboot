package br.com.smecel.contratos.controller;

import br.com.smecel.contratos.model.Usuario;
import br.com.smecel.contratos.service.RegraNegocioException;
import br.com.smecel.contratos.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AutenticacaoController {

    private final UsuarioService usuarioService;

    public AutenticacaoController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(@Valid Usuario usuario, BindingResult resultado,
                            @RequestParam String confirmarSenha, Model model) {
        if (usuario.getSenha() != null && !usuario.getSenha().equals(confirmarSenha)) {
            resultado.rejectValue("senha", "senha.diferente", "As senhas não conferem");
        }
        if (!resultado.hasErrors()) {
            try {
                usuarioService.registrar(usuario);
                return "redirect:/login?registrado";
            } catch (RegraNegocioException e) {
                model.addAttribute("erro", e.getMessage());
            }
        }
        usuario.setSenha(null);
        return "registro";
    }
}
