package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.service.UsuariService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuaris")
public class UsuariController {

    private final UsuariService usuariService;

    public UsuariController(UsuariService usuariService) {
        this.usuariService = usuariService;
    }

    @GetMapping
    public List<Usuari> getAll() {
        return usuariService.findAll();
    }

    @GetMapping("/{id}")
    public Usuari getById(@PathVariable Long id) {
        return usuariService.findById(id);
    }

    @PostMapping
    public Usuari create(@RequestBody Usuari usuari) {
        return usuariService.save(usuari);
    }

    @PutMapping("/{id}")
    public Usuari update(@RequestBody Usuari usuari, @PathVariable Long id) {
        usuari.setId(id);
        return usuariService.save(usuari);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        usuariService.delete(id);
    }
}