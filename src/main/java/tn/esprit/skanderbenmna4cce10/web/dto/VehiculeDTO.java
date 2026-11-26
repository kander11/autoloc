package tn.esprit.skanderbenmna4cce10.web.dto;

import lombok.Setter;
import tn.esprit.skanderbenmna4cce10.domain.CategorieVehicule;

import java.math.BigDecimal;


@Setter

public class VehiculeDTO {

    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private String nomAgence;


}
