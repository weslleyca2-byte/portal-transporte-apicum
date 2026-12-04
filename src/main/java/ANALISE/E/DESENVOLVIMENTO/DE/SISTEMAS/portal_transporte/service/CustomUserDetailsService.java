package ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.service;

import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.model.UsuarioAdmin;
import ANALISE.E.DESENVOLVIMENTO.DE.SISTEMAS.portal_transporte.repository.UsuarioAdminRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioAdminRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioAdminRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsuarioAdmin admin = usuarioRepository.findByLogin(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return User.builder()
                .username(admin.getLogin())
                .password(admin.getSenhaHash())
                .roles("ADMIN")
                .build();
    }
}