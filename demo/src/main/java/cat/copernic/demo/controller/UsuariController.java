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

    // MOSTRAR FORMULARI DE REGISTRE INICIAL (Email i Password)
    @GetMapping("/registre")
    public String mostraFormulariRegistre(Model model) {
        model.addAttribute("usuari", new Usuari());
        return "Usuari/register";
    }

    @PostMapping("/validar-primer-pas")
    public String processaPrimerPas(@ModelAttribute Usuari usuari) {
        // Escric a la consola per confirmar que el botó ha funcionat
        System.out.println("He entrat a validar-primer-pas!");
        
        // OPCIÓ SEGURA: Comenta temporalment el service per descartar errors de DB
        // usuariService.registrarUsuari(usuari); 

        // El 'redirect:' indica al navegador que ha de canviar de URL
        return "redirect:/infoRegister"; 
    }

    @GetMapping("/infoRegister")
    public String mostraInfoRegister() {
        System.out.println("Estic carregant infoRegister.html");
        return "Usuari/infoRegister"; // Ha de coincidir amb la ruta del fitxer
    }

    // PROCESSAR DADES DE CONTACTE I ANAR A ESPERA DE VALIDACIÓ
    @PostMapping("/finalitzarRegistre")
    public String finalitzarRegistre(@RequestParam String dni, @RequestParam String nomComplet) {
        // Lògica per actualitzar l'usuari amb el DNI i el Nom Complet
        // usuariService.completarPerfil(dni, nomComplet);
        return "redirect:/esperaValidacio";
    }

    // MOSTRAR PÀGINA D'ESPERA DE VALIDACIÓ
    @GetMapping("/esperaValidacio")
    public String mostraEsperaValidacio() {
        return "Usuari/esperaValidacio";
    }


    // --- API REST (Es mantenen igual) ---
    @GetMapping("/api/usuaris")
    @ResponseBody
    public List<Usuari> getAll() {
        return usuariService.findAll();
    }

    @GetMapping("/api/usuaris/{id}")
    @ResponseBody
    public Usuari getById(@PathVariable String id) {
        return usuariService.findById(id);
    }

    @PostMapping("/api/usuaris")
    @ResponseBody
    public Usuari create(@RequestBody Usuari usuari) {
        return usuariService.save(usuari);
    }

    @PutMapping("/api/usuaris/{id}")
    @ResponseBody
    public Usuari update(@RequestBody Usuari usuari, @PathVariable String id) {
        usuari.setDni(id);
        return usuariService.save(usuari);
    }

    @DeleteMapping("/api/usuaris/{id}")
    @ResponseBody
    public void delete(@PathVariable String id) {
        usuariService.delete(id);
    }
}