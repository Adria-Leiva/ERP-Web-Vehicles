package cat.copernic.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    //---------------------------- LOGIN ----------------------------
    @GetMapping("/login")
    public String mostrarLogin() {
        // Mostra el formulari de login
        // Spring Security s'encarrega del POST /login
        return "Usuari/login";
    }


    //---------------------------- HOME TEMPORAL ----------------------------
    @GetMapping("/home-temp")
    public String homeTemporal(Model model) {

        // Obtenim l'usuari autenticat des del context de seguretat
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // Afegim l'email (username) al model
        model.addAttribute("email", auth.getName());

        // Afegim els rols (authorities) al model
        model.addAttribute("rols", auth.getAuthorities());

        // Vista temporal per comprovar que el login funciona
        return "Usuari/home-temp";
    }
}