package tn.esprit.skanderbenmna4cce10.services;

import tn.esprit.skanderbenmna4cce10.domain.CategorieVehicule;
import tn.esprit.skanderbenmna4cce10.domain.StatutVehicule;
import tn.esprit.skanderbenmna4cce10.domain.Vehicule;
import tn.esprit.skanderbenmna4cce10.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.skanderbenmna4cce10.web.dto.VehiculeRequestDTO;
import tn.esprit.skanderbenmna4cce10.web.dto.VehiculeResponseDTO;
import tn.esprit.skanderbenmna4cce10.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    // Méthodes du TP (DTO)
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    // Méthodes existantes
    Vehicule update(Long id, Vehicule vehicule);

    void deleteById(Long id);

    Vehicule assignAgence(Long vehiculeId, Long agenceId);

    Vehicule assignEquipement(Long vehiculeId, Long equipementId);

    Vehicule unassignEquipement(Long vehiculeId, Long equipementId);

    Vehicule addAndAssignAgence(Vehicule vehicule, Long agenceId);

    // Étape 6 : Keywords (K1 à K10)
    List<VehiculeResumeDTO> findByMarque(String marque);

    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> findByModeleContaining(String motCle);

    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);

    boolean existsByImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<VehiculeResumeDTO> findTop3MoinsChers();

    List<VehiculeResumeDTO> findByAgenceId(Long agenceId);

    List<VehiculeResumeDTO> findSansAgence();

    // Étape 7 : jointures (J1 à J8)
    List<VehiculeResumeDTO> findByVilleAgence(String ville);

    List<VehiculeResumeDTO> findByEquipement(String libelle);

    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> findReservesParClient(Long clientId);

    List<VehiculeResumeDTO> findJamaisReserves();

    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDTO> compterParAgence();
}