package sn.edu.ept.milia.projet_jpa_milia.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/** Représentation JSON d'un employé, sans exposer les entités JPA. */
@Schema(name = "Employe", description = "Employé de la base vente")
public record EmployeDto(
        Integer id,
        String prenom,
        String nom,
        String email,
        String telephone,
        Boolean actif,
        Integer magasinId,
        String magasinNom,
        Integer managerId
) {
}
