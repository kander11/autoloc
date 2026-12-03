package tn.esprit.skanderbenmna4cce10.web;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.skanderbenmna4cce10.domain.CategorieVehicule;
import tn.esprit.skanderbenmna4cce10.domain.StatutVehicule;
import tn.esprit.skanderbenmna4cce10.domain.Vehicule;
import tn.esprit.skanderbenmna4cce10.services.IVehiculeService;
import tn.esprit.skanderbenmna4cce10.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.skanderbenmna4cce10.web.dto.VehiculeRequestDTO;
import tn.esprit.skanderbenmna4cce10.web.dto.VehiculeResponseDTO;
import tn.esprit.skanderbenmna4cce10.web.dto.VehiculeResumeDTO;

@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @GetMapping("{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @PutMapping("{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("/{vehiculeId}/agence/{agenceId}")
    public Vehicule assignAgence(@PathVariable Long vehiculeId, @PathVariable Long agenceId) {
        return vehiculeService.assignAgence(vehiculeId, agenceId);
    }

    @PutMapping("/{vehiculeId}/equipement/{equipementId}")
    public Vehicule assignEquipement(@PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        return vehiculeService.assignEquipement(vehiculeId, equipementId);
    }

    @DeleteMapping("/{vehiculeId}/equipement/{equipementId}")
    public Vehicule unassignEquipement(@PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        return vehiculeService.unassignEquipement(vehiculeId, equipementId);
    }

    @PostMapping("/agence/{agenceId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule addAndAssignAgence(@RequestBody Vehicule vehicule, @PathVariable Long agenceId) {
        return vehiculeService.addAndAssignAgence(vehicule, agenceId);
    }

    // ===== Étape 6 : Keywords (K1 à K10) =====

    // K1
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    // K2
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
                                                            @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    // K3
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifBetween(@PathVariable BigDecimal min,
                                                      @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifBetween(min, max);
    }

    // K4
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContaining(@PathVariable String motCle) {
        return vehiculeService.findByModeleContaining(motCle);
    }

    // K5 (catégories séparées par des virgules : CITADINE,SUV)
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    // K6
    @GetMapping("/recherche/existe/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    // K7
    @GetMapping("/recherche/nombre/statut/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    // K8
    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeService.findTop3MoinsChers();
    }

    // K9
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgenceId(@PathVariable Long agenceId) {
        return vehiculeService.findByAgenceId(agenceId);
    }

    // K10
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeService.findSansAgence();
    }

    // ===== Étape 7 : jointures (J1 à J8) =====

    // J1
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    // J2
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    // J3
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    // J4
    @GetMapping("/reserves/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    // J5
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    // J6 (date au format AAAA-MM-JJ)
    @GetMapping("/maintenance/date/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    // J8
    @GetMapping("/nombre-par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeService.compterParAgence();
    }
}