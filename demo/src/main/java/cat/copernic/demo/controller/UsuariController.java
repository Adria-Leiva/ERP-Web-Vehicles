package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.service.UsuariService;
import cat.copernic.demo.service.VehicleService;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Controller
public class UsuariController {

    private final UsuariService usuariService;
    private final VehicleService vehicleService;

    public UsuariController(UsuariService usuariService, VehicleService vehicleService) {
        this.usuariService = usuariService;
        this.vehicleService = vehicleService;
    }

    @GetMapping("/")
    public String showPaginaPrincipal(Model model) {
        List<Vehicle> vehicles = vehicleService.llistarVehicles();
            model.addAttribute("vehicles", vehicles);
            model.addAttribute("vehicleNou", new Vehicle());
        return "PaginaPrincipalBase"; 
    }

    // ------------------------ MOSTRAR FORMULARI DE REGISTRE INICIAL ------------------------
    // ---- PÀGINA D'EMAIL I PSWD ---- 
    @GetMapping("/registre")
    public String mostraFormulariRegistre(Model model) {
        model.addAttribute("usuari", new Usuari());

        return "Usuari/registre";
    }


    // ---- PROCESSAR EMAIL I PSWD, DESPRÉS ANAR CAP A LA PÀGINA D'INFO ---- 
    @PostMapping("/validar-primer-pas")
    public String processaPrimerPas(@ModelAttribute Usuari usuari, Model model) throws Exception {
        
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
        Usuari guardat = usuariService.registrarUsuari(usuari);
        return "redirect:/infoRegistre/" + guardat. getDni();
    }


    // ---- PÀGINA SECUNDARIA D'INFO ---- 
    @GetMapping("/infoRegistre/{dni}")
    public String mostrarInfoRegistre(@PathVariable String dni, Model model) {
        Usuari usuari = usuariService.findById(dni).orElseThrow(() -> new RuntimeException("Usuari no trobat."));
        
        model.addAttribute("usuari", usuari);
        return "Usuari/infoRegistre";
    }


    // ---- PROCESSAR DADES DE CONTACTE I ANAR A ESPERA DE VALIDACIÓ ---- 
    @PostMapping("/finalitzarRegistre")
    public String finalitzarRegistre(
        @RequestParam String dni,                                       // DNI (ID)
        @RequestParam String nom,                                       // Nom complet
        @RequestParam String telefon,                                   // Telèfon
        @RequestParam String adrecaDomicili,                            // Adreça del domicili
        @RequestParam String tipusLlicencia,                            // Tipus de llicència (B)
        @RequestParam String dataCaducitatLlicencia,                    // Data de caducitat de la llicència
        @RequestParam String numeroTargetaCredit,                       // Número de targeta de crèdit
        @RequestParam String dataCaducitatDni,                          // Data de caducitat del DNI
        @RequestParam("fotoDNI") MultipartFile fotoDNI,                 // Foto DNI
        @RequestParam("fotoLlicencia") MultipartFile fotoLlicencia,     // Foto Llicencia
        Model model) throws Exception {

        //---------------- RECUPERAR USUARI ----------------
        Usuari usuari = usuariService.findById(dni).orElseThrow(() -> new RuntimeException("Usuari no trobat."));
        if (usuari == null) {
            return "redirect:/registre"; // Si no existeix, redirigir al registre
        }

        //---------------- COMPROVACIONS ----------------
        // Targeta de crèdit ja existeix?
        if (usuariService.existsByNumeroTargetaCredit(numeroTargetaCredit)) {
            model.addAttribute("targetaError", "Aquesta targeta de crèdit ja està en ús.");
            model.addAttribute("usuari", usuari);

            return "Usuari/infoRegistre";
        }

        // Telèfon ja existeix?
        if (usuariService.existsByTelefon(telefon)) {
            model.addAttribute("telefonError", "Aquest telèfon ja està en ús.");
            model.addAttribute("usuari", usuari);

            return "Usuari/infoRegistre";
        }


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        //---------------- ACTUALITZAR CAMPS ----------------
        usuari.setNom(nom);
        usuari.setTelefon(telefon);
        usuari.setAdrecaDomicili(adrecaDomicili);
        usuari.setTipusLlicencia(tipusLlicencia);
        usuari.setDataCaducitatLlicencia(LocalDate.parse(dataCaducitatLlicencia, formatter));
        usuari.setDataCaducitatDni(LocalDate.parse(dataCaducitatDni, formatter));
        usuari.setNumeroTargetaCredit(numeroTargetaCredit);

        //---------------- GUARDAR ARXIU DNI ----------------
        if (!fotoDNI.isEmpty()) {
            usuari.setFoto(fotoDNI.getBytes());
        }

        //---------------- GUARDAR ARXIU LLICÈNCIA ----------------
        if (!fotoLlicencia.isEmpty()) {
            usuari.setFotoLlicencia(fotoLlicencia.getBytes());
        }

        //---------------- GUARDAR USUARI ----------------
        usuariService.save(usuari);

        return "redirect:/esperaValidacio"; // Pantalla de espera de validació
    }


    // ---- MOSTRAR PÀGINA D'ESPERA DE VALIDACIÓ ---- 
    @GetMapping("/esperaValidacio")
    public String mostraEsperaValidacio(Model model) {
        model.addAttribute("clientNou", new Usuari());

        return "Usuari/esperaValidacio";
    }

    
    // ---- API REST (Es mantenen igual) ---- 
    @GetMapping("/api/usuaris")
    @ResponseBody
    public List<Usuari> getAll() {
        return usuariService.findAll();
    }

    @GetMapping("/api/usuaris/{dni}")
    @ResponseBody
    public ResponseEntity<Usuari> getById(@PathVariable String dni) {
        return usuariService.findById(dni).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api/usuaris")
    @ResponseBody
    public Usuari create(@RequestBody Usuari usuari) {
        return usuariService.save(usuari);
    }

    @PutMapping("/api/usuaris/{dni}")
    @ResponseBody
    public Usuari update(@RequestBody Usuari usuari, @PathVariable String dni) {
        usuari.setDni(dni);
        return usuariService.save(usuari);
    }

    @DeleteMapping("/api/usuaris/{dni}")
    @ResponseBody
    public void delete(@PathVariable String dni) {
        usuariService.delete(dni);
    }
}