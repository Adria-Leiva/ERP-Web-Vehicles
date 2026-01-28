package cat.copernic.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import cat.copernic.demo.service.UsuariDetailsService;

@Configuration
public class SecurityConfig {

    @Autowired
    private UsuariDetailsService usuariDetailsService;

    //---------------------------- PASSWORD ENCODER ----------------------------
    // Bean per codificar contrasenyes amb BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //---------------------------- CONFIGURACIÓ DE SEGURETAT ----------------------------
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            //---------------------------- CSRF ----------------------------
            // Desactivem CSRF només per facilitar proves (NO definitiu)
            .csrf(csrf -> csrf.disable())

            //---------------------------- AUTORITZACIÓ DE RUTES ----------------------------
            .authorizeHttpRequests(auth -> auth

                // ---------- RUTES PÚBLIQUES ----------
                // Recursos estàtics i pàgines públiques
                .requestMatchers(
                        "/registre",
                        "/login",
                        "/css/**",
                        "/js/**",
                        "/img/**",
                        "/home-temp",
                        "/"
                ).permitAll()

                // ---------- RUTA DE RESERVES ----------
                // Només CLIENT i rols superiors poden accedir
                .requestMatchers("/gestioReserves")
                .hasAnyRole("CLIENT", "AGENT", "ADMIN")

                // ---------- RESTA DE RUTES ----------
                // Qualsevol altra ruta requereix autenticació
                .anyRequest().authenticated()
            )

            //---------------------------- LOGIN AMB FORMULARI ----------------------------
            .formLogin(form -> form

                // Ruta de la pàgina de login (GET)
                .loginPage("/login")
                
                // Ruta on Spring Security processa el login (POST)
                .loginProcessingUrl("/login")

                // Redirecció després de login correcte
                .defaultSuccessUrl("/", true) // Podem posar /home-temp temporalment

                // Redirecció si el login falla
                .failureUrl("/login?error=true")

                // Permetem accedir al formulari de login
                .permitAll()
            )

            //---------------------------- LOGOUT ----------------------------
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
            )

            //---------------------------- SERVEI D'USUARIS ----------------------------
            // Spring Security utilitzarà UsuariDetailsService per autenticar
            .userDetailsService(usuariDetailsService);

        return http.build();
    }
}