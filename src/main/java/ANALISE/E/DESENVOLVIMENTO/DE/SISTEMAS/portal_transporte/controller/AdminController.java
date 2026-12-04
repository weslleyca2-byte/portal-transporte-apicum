package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.controller;

import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.model.Rota;
import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.service.TransporteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalTime;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final TransporteService service;

    public AdminController(TransporteService service) {
        this.service = service;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("rotaForm", new Rota());
        model.addAttribute("modais", service.listarModais());
        model.addAttribute("rotas", service.consultarRotas(null, null, null, null));
        return "admin/dashboard";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Rota rota = service.buscarRotaPorId(id);
        model.addAttribute("rotaForm", rota);
        model.addAttribute("modais", service.listarModais());
        model.addAttribute("rotas", service.consultarRotas(null, null, null, null));

        if (!rota.getHorarios().isEmpty()) {
            model.addAttribute("diaAtual", rota.getHorarios().get(0).getDiasSemana());
            model.addAttribute("horaAtual", rota.getHorarios().get(0).getHoraSaida());
            model.addAttribute("obsAtual", rota.getHorarios().get(0).getObservacao());
        }
        return "admin/dashboard";
    }

    @PostMapping("/salvar")
    public String salvar(@RequestParam(required = false) Long id,
                         @RequestParam Long modalId,
                         @RequestParam String origem,
                         @RequestParam String destino,
                         @RequestParam String pontoEmbarque,
                         @RequestParam String diasSemana,
                         @RequestParam LocalTime horaSaida,
                         @RequestParam String operadorNome,
                         @RequestParam(required = false) String contatoWhatsapp,
                         @RequestParam(required = false) String instagram,
                         @RequestParam(required = false) String observacao) {

        service.salvarRotaCompleta(id, modalId, origem, destino, pontoEmbarque,
                diasSemana, horaSaida, operadorNome, contatoWhatsapp, instagram, observacao);
        return "redirect:/admin?sucesso";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        service.excluirRota(id);
        return "redirect:/admin?excluida";
    }
}