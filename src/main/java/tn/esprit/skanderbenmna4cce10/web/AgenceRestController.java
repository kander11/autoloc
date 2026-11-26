package tn.esprit.skanderbenmna4cce10.web;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.skanderbenmna4cce10.domain.Agence;
import tn.esprit.skanderbenmna4cce10.services.IAgenceService;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceRestController {

    private final IAgenceService agenceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Agence create(@RequestBody Agence agence) {
        return agenceService.create(agence);
    }

    @GetMapping
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @GetMapping("/{id}")
    public Agence findById(@PathVariable Long id) {
        return agenceService.findById(id);
    }

    @PutMapping("/{id}")
    public Agence update(@PathVariable Long id, @RequestBody Agence agence) {
        return agenceService.update(id, agence);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @GetMapping("/nom/{nom}")
    public Agence findByNom(@PathVariable String nom) {
        Agence agence = agenceService.findByNom(nom);
        if (agence == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable : " + nom);
        }
        return agence;
    }

    @GetMapping("/ville/{ville}/adresse/{adresse}")
    public List<Agence> getByVilleAndAdresse(@PathVariable String ville,
                                             @PathVariable String adresse) {
        return agenceService.getByVilleAndAdresse(ville, adresse);
    }
}