package tn.esprit.youssefnajjar4cce10.web.controller;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class VehiculeAvecEquipementsRequest {

    private VehiculeRequest vehicule;

    // Liste des libellés des équipements à créer en cascade
    private List<String> equipements;
}
