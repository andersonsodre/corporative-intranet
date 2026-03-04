package br.org.institutoacqua.intranet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IntranetController {

    @GetMapping("/")
    public String paginaInicial(Model model) {
        model.addAttribute("titulo", "Portal da Intranet");
        model.addAttribute("mensagem", "Bem-vindo ao portal interno.");
        return "index";
    }
    @GetMapping("/login")
    public String login() {
        // Retorna o arquivo login.html da pasta templates
        return "login";
    }
}