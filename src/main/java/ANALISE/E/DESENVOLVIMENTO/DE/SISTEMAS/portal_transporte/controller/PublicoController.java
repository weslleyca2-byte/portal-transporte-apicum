package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.controller;

import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.service.TransporteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PublicoController {

    private final TransporteService service;

    public PublicoController(TransporteService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(@RequestParam(required = false) Long modalId,
                        @RequestParam(required = false) String origem,
                        @RequestParam(required = false) String destino,
                        @RequestParam(required = false) String diaSemana,
                        Model model) {

        model.addAttribute("modais", service.listarModais());
        model.addAttribute("rotas", service.consultarRotas(modalId, origem, destino, diaSemana));
        model.addAttribute("modalSelecionado", modalId);
        model.addAttribute("origemFiltro", origem);
        model.addAttribute("destinoFiltro", destino);
        model.addAttribute("diaFiltro", diaSemana);
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}