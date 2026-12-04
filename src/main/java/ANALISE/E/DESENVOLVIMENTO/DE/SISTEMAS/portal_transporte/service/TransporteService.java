package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.service;

import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.model.*;
import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalTime;
import java.util.List;

@Service
public class TransporteService {

    private final ModalRepository modalRepository;
    private final RotaRepository rotaRepository;

    public TransporteService(ModalRepository modalRepository, RotaRepository rotaRepository) {
        this.modalRepository = modalRepository;
        this.rotaRepository = rotaRepository;
    }

    public List<Modal> listarModais() {
        return modalRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Rota> consultarRotas(Long modalId, String origem, String destino, String diaSemana) {
        String origemFiltro = (origem != null && !origem.isBlank()) ? origem.trim() : null;
        String destinoFiltro = (destino != null && !destino.isBlank()) ? destino.trim() : null;
        String diaFiltro = (diaSemana != null && !diaSemana.isBlank()) ? diaSemana.trim() : null;
        return rotaRepository.buscarComFiltros(modalId, origemFiltro, destinoFiltro, diaFiltro);
    }

    @Transactional(readOnly = true)
    public Rota buscarRotaPorId(Long id) {
        return rotaRepository.buscarPorIdComHorarios(id)
                .orElseThrow(() -> new IllegalArgumentException("Rota não encontrada: " + id));
    }

    @Transactional
    public void salvarRotaCompleta(Long id, Long modalId, String origem, String destino,
                                   String pontoEmbarque, String diasSemana, LocalTime horaSaida,
                                   String operadorNome, String contatoWhatsapp,
                                   String instagram, String observacao) {
        Rota rota = (id != null) ? buscarRotaPorId(id) : new Rota();
        Modal modal = modalRepository.findById(modalId)
                .orElseThrow(() -> new IllegalArgumentException("Modal inválido"));

        rota.setModal(modal);
        rota.setOrigem(origem.trim());
        rota.setDestino(destino.trim());
        rota.setPontoEmbarque(pontoEmbarque.trim());
        rota.setOperadorNome(operadorNome.trim());
        rota.setContatoWhatsapp(contatoWhatsapp != null ? contatoWhatsapp.replaceAll("\\D", "") : "");
        rota.setInstagram(instagram != null ? instagram.trim() : "");

        Horario horario;
        if (rota.getHorarios().isEmpty()) {
            horario = new Horario();
            horario.setRota(rota);
            rota.getHorarios().add(horario);
        } else {
            horario = rota.getHorarios().get(0);
        }

        horario.setDiasSemana(diasSemana);
        horario.setHoraSaida(horaSaida);
        horario.setObservacao(observacao != null ? observacao.trim() : "");
        horario.setAtivo(true);

        rotaRepository.save(rota);
    }

    @Transactional
    public void excluirRota(Long id) {
        rotaRepository.deleteById(id);
    }
}