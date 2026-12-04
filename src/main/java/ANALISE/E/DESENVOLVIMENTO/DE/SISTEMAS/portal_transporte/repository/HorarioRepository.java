package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.repository;

import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.model.Horario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorarioRepository extends JpaRepository<Horario, Long> {
}