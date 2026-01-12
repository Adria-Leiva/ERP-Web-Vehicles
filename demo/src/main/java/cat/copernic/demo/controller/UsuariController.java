package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.service.UsuariService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class UsuariController {

    private final UsuariService usuariService;

    public UsuariController(UsuariService usuariService) {
        this.usuariService = usuariService;
    }

    // MOSTRAR FORMULARI DE REGISTRE
    @GetMapping("/registre")
    public String mostraFormulariRegistre(Model model) {
        model.addAttribute("usuari", new Usuari());
        return "register.html";
    }

    // PROCESSAR REGISTRE D'USUARI
    @PostMapping("/registre")
    public String processaRegistre(@ModelAttribute Usuari usuari, Model model) {
        try {
            usuariService.registrarUsuari(usuari);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "register.html";
        }
        return "redirect:/PaginaPrincipalBase";
    }
    
    // LLISTAR TOTS ELS USUARIS (API REST)
    @GetMapping("/api/usuaris")
    @ResponseBody
    public List<Usuari> getAll() {
        return usuariService.findAll();
    }

    // OBTENIR USUARI PER ID (API REST)
    @GetMapping("/api/usuaris/{id}")
    @ResponseBody
    public Usuari getById(@PathVariable String id) {
        return usuariService.findById(id);
    }

    // CREAR USUARI (API REST)
    @PostMapping("/api/usuaris")
    @ResponseBody
    public Usuari create(@RequestBody Usuari usuari) {
        return usuariService.save(usuari);
    }

    // ACTUALITZAR USUARI PER ID (API REST)
    @PutMapping("/api/usuaris/{id}")
    @ResponseBody
    public Usuari update(@RequestBody Usuari usuari, @PathVariable String id) {
        usuari.setDni(id);
        return usuariService.save(usuari);
    }

    // ELIMINAR USUARI PER ID (API REST)
    @DeleteMapping("/api/usuaris/{id}")
    @ResponseBody
    public void delete(@PathVariable String id) {
        usuariService.delete(id);
    }
}