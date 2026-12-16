package sn.edu.ept.milia.projet_jpa_milia.production.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Clé primaire composite exacte de {@code stock} : (MAGASIN_ID, PRODUIT_ID). */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class StockId implements Serializable {

    @Column(name = "MAGASIN_ID", nullable = false)
    private Integer magasinId;

    @Column(name = "PRODUIT_ID", nullable = false)
    private Integer produitId;
}
