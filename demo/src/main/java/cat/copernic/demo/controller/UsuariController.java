package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Usuari.Rol;
import cat.copernic.demo.service.UsuariService;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Controller
public class UsuariController {

    private final UsuariService usuariService;

    public UsuariController(UsuariService usuariService) {
        this.usuariService = usuariService;
    }


    // ------------------------ MOSTRAR FORMULARI DE REGISTRE INICIAL ------------------------
    // PÀGINA D'EMAIL I PSWD
    @GetMapping("/registre")
    public String mostraFormulariRegistre(Model model) {
        model.addAttribute("usuari", new Usuari());

        return "Usuari/registre";
    }

    //PROCESSAR EMAIL I PSWD, DESPRÉS ANAR CAP A LA PÀGINA D'INFO
    @PostMapping("/validar-primer-pas")
    public String processaPrimerPas(@ModelAttribute Usuari usuari, Model model, HttpSession session) throws Exception {
        //---------------- COMPROVACIONS ----------------
        // DNI o Email ja existeixen?
        boolean hasError = false;

        if (usuariService.existsById(usuari.getDni())) {
            model.addAttribute("dniError", "Aquest DNI ja està registrat.");
            hasError = true;
        }
        if (usuariService.existsByEmail(usuari.getEmail())) {
            model.addAttribute("emailError", "Aquest email ja està registrat.");
            hasError = true;
        }
        if (hasError) {
            return "Usuari/registre"; // Volvemos al registro con los errores
        }

        
        // Si tot està bé, registrar l'usuari
        usuariService.registrarUsuari(usuari);
        session.setAttribute("dni", usuari.getDni());

        return "redirect:/infoRegistre";
    }

    // PÀGINA SECUNDARIA D'INFO
    @GetMapping("/infoRegistre")
    public String mostraInfoRegistre(HttpSession session, Model model) {

        String dni = (String) session.getAttribute("dni"); // Recuperar DNI de sessió
        if (dni == null) {
            return "redirect:/registre"; // Si no hi ha DNI, tornar al registre
        }
        
        Usuari usuari = usuariService.findById(dni);    // Recuperar l'usuari ja creat
        model.addAttribute("usuari", usuari);           // Fer servir ${usuari.dni} al hidden input

        return "Usuari/infoRegistre";
    }

    // PROCESSAR DADES DE CONTACTE I ANAR A ESPERA DE VALIDACIÓ
    @PostMapping("/finalitzarRegistre")
    public String finalitzarRegistre(
        @RequestParam String dni,                           // DNI (ID) --> Primer Formulari
        @RequestParam String nom,                           // Nom complet
        @RequestParam String telefon,                       // Telèfon
        @RequestParam String adrecaDomicili,                // Adreça del domicili
        @RequestParam String tipusLlicencia,                // Tipus de llicència (B)
        @RequestParam String dataCaducitatLlicencia,        // Data de caducitat de la llicència
        @RequestParam String numeroTargetaCredit,           // Número de targeta de crèdit
        @RequestParam String dataCaducitatDni,              // Data de caducitat del DNI
        Model model) throws Exception {

                
        //---------------- RECUPERAR USUARI ----------------
        Usuari usuari = usuariService.findById(dni); // Buscar l'usuari a la BD (de moment només tenim Email, Password i DNI)
        if (usuari == null) { // Si l'usuari no existeix, redirigir al registre
            return "redirect:/registre";
        }


        //---------------- COMPROVACIONS ----------------
        // Targeta de crèdit ja existeix?
        if (usuariService.existsByNumeroTargetaCredit(numeroTargetaCredit)) {
            model.addAttribute("error", "Aquesta targeta de crèdit ja està en ús.");
            model.addAttribute("usuari", usuari);
            return "Usuari/infoRegistre";
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // Convertir les dates d'String a LocalDate

        // Actualitzar tots els camps
        usuari.setNom(nom);
        usuari.setTelefon(telefon);
        usuari.setAdrecaDomicili(adrecaDomicili);
        usuari.setTipusLlicencia(tipusLlicencia);

        // Convertir strings a LocalDate abans de guardar
        usuari.setDataCaducitatLlicencia(LocalDate.parse(dataCaducitatLlicencia, formatter));
        usuari.setDataCaducitatDni(LocalDate.parse(dataCaducitatDni, formatter));
        usuari.setNumeroTargetaCredit(numeroTargetaCredit);

        usuariService.save(usuari); // Guardar els canvis a la BD

        return "redirect:/esperaValidacio";
    }

    // MOSTRAR PÀGINA D'ESPERA DE VALIDACIÓ
    @GetMapping("/esperaValidacio")
    public String mostraEsperaValidacio(Model model) {
        model.addAttribute("clientNou", new Usuari());

        return "Usuari/esperaValidacio";
    }


    // ------------------------ MOSTRAR FORMULARI DE INICIAR SESSIÓ ------------------------
    //login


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