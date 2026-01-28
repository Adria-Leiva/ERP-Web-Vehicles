package cat.copernic.demo.controller;

import cat.copernic.demo.repository.DocumentacioIncidenciaRepositoryNoSQL;
import cat.copernic.demo.service.IncidenciaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/incidencies")
public class DocumentacioIncidenciaNoSQLController {

    private final DocumentacioIncidenciaRepositoryNoSQL documentacioRepo;
    private final IncidenciaService incidenciaService;

    public DocumentacioIncidenciaNoSQLController(DocumentacioIncidenciaRepositoryNoSQL documentacioRepo, IncidenciaService incidenciaService) {
        this.documentacioRepo = documentacioRepo;
        this.incidenciaService = incidenciaService;
    }

    @PostMapping("/archivar")
    public String archivar(@RequestParam Long id) {
        incidenciaService.archivarIncidencia(id);
        
        return "redirect:/incidencies/arxius";
    }

    @GetMapping("/arxius")
    public String llistarArxius(Model model) {
        model.addAttribute("arxius", documentacioRepo.findAll());
        return "Incidencies/arxius";
    }
}
