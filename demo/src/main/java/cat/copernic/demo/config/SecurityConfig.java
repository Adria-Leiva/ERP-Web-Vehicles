package cat.copernic.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    // Bean per codificar contrasenyes (segueix igual)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Configuració de seguretat mínima per veure el registre visualment
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // desactivar CSRF per facilitar proves
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/registre", "/css/**", "/js/**", "/img/**").permitAll() // permet tot el necessari
                .anyRequest().permitAll() // totes les altres rutes també
            );
        
        return http.build();
    }
}