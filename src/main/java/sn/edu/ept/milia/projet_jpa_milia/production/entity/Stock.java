package sn.edu.ept.milia.projet_jpa_milia.production.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Mapping de la table existante {@code production.stock}.
 *
 * <p>La relation vers {@code produit} est locale à la base {@code production}.
 * Le magasin, qui appartient à {@code vente}, reste représenté par la colonne
 * {@code MAGASIN_ID} incluse dans {@link StockId} : cela évite une association
 * JPA entre deux EntityManagerFactory différentes.</p>
 */
@Entity
@Table(name = "stock")
@Getter
@Setter
@NoArgsConstructor
public class Stock {

    @EmbeddedId
    private StockId id;

    @MapsId("produitId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PRODUIT_ID", nullable = false)
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;
}
