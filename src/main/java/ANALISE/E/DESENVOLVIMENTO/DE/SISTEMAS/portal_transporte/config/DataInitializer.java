package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.config;

import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.model.*;
import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalTime;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner carregarDadosIniciais(ModalRepository modalRepo,
                                            RotaRepository rotaRepo,
                                            UsuarioAdminRepository userRepo,
                                            PasswordEncoder encoder) {
        return args -> {
            if (userRepo.count() == 0) {
                UsuarioAdmin admin = new UsuarioAdmin();
                admin.setNome("Gestor Transporte Apicum");
                admin.setLogin("admin");
                admin.setSenhaHash(encoder.encode("apicum2026"));
                userRepo.save(admin);
            }

            if (modalRepo.count() == 0) {
                Modal rodoviario = new Modal();
                rodoviario.setNome("Rodoviário");
                rodoviario.setDescricao("Ônibus intermunicipais de longa distância");
                modalRepo.save(rodoviario);

                Modal complementar = new Modal();
                complementar.setNome("Complementar");
                complementar.setDescricao("Vans e micro-ônibus entre sede e povoados");
                modalRepo.save(complementar);

                Modal hidroviario = new Modal();
                hidroviario.setNome("Hidroviário");
                hidroviario.setDescricao("Embarcações para praias e comunidades litorâneas");
                modalRepo.save(hidroviario);

                Rota r1 = new Rota();
                r1.setModal(rodoviario);
                r1.setOrigem("Apicum-Açu");
                r1.setDestino("São Luís");
                r1.setPontoEmbarque("Terminal Rodoviário / Agência Central");
                r1.setOperadorNome("Expresso Litoral Norte");
                r1.setContatoWhatsapp("5598999990001");
                r1.setInstagram("@expressolitoralnorte");
                Horario h1 = new Horario();
                h1.setRota(r1);
                h1.setDiasSemana("Todos os dias");
                h1.setHoraSaida(LocalTime.of(5, 30));
                h1.setObservacao("Confirmar disponibilidade e valor diretamente com a agência.");
                r1.getHorarios().add(h1);
                rotaRepo.save(r1);

                Rota r2 = new Rota();
                r2.setModal(complementar);
                r2.setOrigem("Povoado Cabeceira");
                r2.setDestino("Sede - Apicum-Açu");
                r2.setPontoEmbarque("Praça Central do Povoado");
                r2.setOperadorNome("Cooperativa Vans Apicum");
                r2.setContatoWhatsapp("5598999990002");
                Horario h2 = new Horario();
                h2.setRota(r2);
                h2.setDiasSemana("Segunda a Sábado");
                h2.setHoraSaida(LocalTime.of(7, 0));
                h2.setObservacao("Saídas sujeitas à lotação; contatar motorista pelo WhatsApp.");
                r2.getHorarios().add(h2);
                rotaRepo.save(r2);

                Rota r3 = new Rota();
                r3.setModal(hidroviario);
                r3.setOrigem("Porto de Apicum-Açu");
                r3.setDestino("Praia do Caçacueira");
                r3.setPontoEmbarque("Atracadouro Municipal");
                r3.setOperadorNome("Barqueiros Unidos de Apicum");
                r3.setContatoWhatsapp("5598999990003");
                Horario h3 = new Horario();
                h3.setRota(r3);
                h3.setDiasSemana("Conforme tábua de marés");
                h3.setHoraSaida(LocalTime.of(8, 0));
                h3.setObservacao("Horário de referência: confirmar tábua de marés pelo WhatsApp.");
                r3.getHorarios().add(h3);
                rotaRepo.save(r3);
            }
        };
    }
}