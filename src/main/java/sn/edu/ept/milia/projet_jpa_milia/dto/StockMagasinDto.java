package sn.edu.ept.milia.projet_jpa_milia.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/** Quantité disponible pour un produit dans un magasin donné. */
@Schema(name = "StockMagasin", description = "Quantité disponible dans un magasin")
public record StockMagasinDto(Integer magasinId, Integer quantite) {
}
