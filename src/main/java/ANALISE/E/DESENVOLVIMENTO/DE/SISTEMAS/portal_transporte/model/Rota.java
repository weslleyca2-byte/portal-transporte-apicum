package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rotas")
public class Rota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rota")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_modal")
    private Modal modal;

    @Column(nullable = false, length = 100)
    private String origem;

    @Column(nullable = false, length = 100)
    private String destino;

    @Column(name = "ponto_embarque", nullable = false, length = 150)
    private String pontoEmbarque;

    @Column(name = "operador_nome", nullable = false, length = 100)
    private String operadorNome;

    @Column(name = "contato_whatsapp", length = 20)
    private String contatoWhatsapp;

    @Column(length = 80)
    private String instagram;

    @OneToMany(mappedBy = "rota", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Horario> horarios = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Modal getModal() { return modal; }
    public void setModal(Modal modal) { this.modal = modal; }
    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public String getPontoEmbarque() { return pontoEmbarque; }
    public void setPontoEmbarque(String pontoEmbarque) { this.pontoEmbarque = pontoEmbarque; }
    public String getOperadorNome() { return operadorNome; }
    public void setOperadorNome(String operadorNome) { this.operadorNome = operadorNome; }
    public String getContatoWhatsapp() { return contatoWhatsapp; }
    public void setContatoWhatsapp(String contatoWhatsapp) { this.contatoWhatsapp = contatoWhatsapp; }
    public String getInstagram() { return instagram; }
    public void setInstagram(String instagram) { this.instagram = instagram; }
    public List<Horario> getHorarios() { return horarios; }
    public void setHorarios(List<Horario> horarios) { this.horarios = horarios; }
}