package sn.edu.ept.milia.projet_jpa_milia.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Stock restant d'un produit : total toutes bases confondues et détail par
 * magasin (identifiant uniquement, car {@code magasin} est dans l'autre base).
 */
@Schema(name = "StockProduit", description = "Stock restant d'un produit")
public record StockProduitDto(
        Integer produitId,
        String produitNom,
        Integer quantiteTotale,
        List<StockMagasinDto> parMagasin
) {
}
