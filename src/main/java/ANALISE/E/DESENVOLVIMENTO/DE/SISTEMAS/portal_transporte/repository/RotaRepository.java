package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.repository;

import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.model.Rota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface RotaRepository extends JpaRepository<Rota, Long> {

    @Query("SELECT DISTINCT r FROM Rota r LEFT JOIN FETCH r.horarios h WHERE " +
           "(:modalId IS NULL OR r.modal.id = :modalId) AND " +
           "(:origem IS NULL OR LOWER(r.origem) LIKE LOWER(CONCAT('%', :origem, '%'))) AND " +
           "(:destino IS NULL OR LOWER(r.destino) LIKE LOWER(CONCAT('%', :destino, '%'))) AND " +
           "(:diaSemana IS NULL OR LOWER(h.diasSemana) LIKE LOWER(CONCAT('%', :diaSemana, '%')) OR LOWER(h.diasSemana) = 'todos os dias') " +
           "ORDER BY r.modal.id ASC, r.destino ASC")
    List<Rota> buscarComFiltros(@Param("modalId") Long modalId,
                                @Param("origem") String origem,
                                @Param("destino") String destino,
                                @Param("diaSemana") String diaSemana);

    @Query("SELECT r FROM Rota r LEFT JOIN FETCH r.horarios WHERE r.id = :id")
    Optional<Rota> buscarPorIdComHorarios(@Param("id") Long id);
}