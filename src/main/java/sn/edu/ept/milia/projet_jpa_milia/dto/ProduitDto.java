package sn.edu.ept.milia.projet_jpa_milia.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;

/** Représentation JSON d'un produit. */
@Schema(name = "Produit", description = "Produit de la base production")
public record ProduitDto(
        Integer id,
        String nom,
        String marque,
        String categorie,
        Short anneeModele,
        BigDecimal prixDepart
) {
}
