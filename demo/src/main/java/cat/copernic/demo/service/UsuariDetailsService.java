package cat.copernic.demo.service;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.UsuariRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UsuariDetailsService implements UserDetailsService {

    @Autowired
    private UsuariRepository usuariRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuari usuari = usuariRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuari no trobat amb email: " + email)
                );

        // CONVERTIM EL ROL DE L'USUARI A UNA AUTORITAT DE SPRING SECURITY
        GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + usuari.getRol().name());

        // RETORNEM UN OBJECTE User DE SPRING SECURITY AMB:
        return new User(
                usuari.getEmail(),                  // username = email
                usuari.getPassword(),               // password = password xifrat
                Collections.singleton(authority)    // authorities = rol
        );
    }
}