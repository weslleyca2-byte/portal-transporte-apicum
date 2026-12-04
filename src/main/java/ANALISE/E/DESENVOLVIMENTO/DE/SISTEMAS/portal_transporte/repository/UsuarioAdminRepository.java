package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.repository;

import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.model.UsuarioAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioAdminRepository extends JpaRepository<UsuarioAdmin, Long> {
    Optional<UsuarioAdmin> findByLogin(String login);
}