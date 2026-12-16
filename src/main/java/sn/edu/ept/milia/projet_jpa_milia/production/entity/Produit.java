package sn.edu.ept.milia.projet_jpa_milia.production.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Mapping de la table existante {@code production.produit}. */
@Entity
@Table(name = "produit")
@Getter
@Setter
@NoArgsConstructor
public class Produit {

    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MARQUE_ID", nullable = false)
    private Marque marque;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CATEGORIE_ID", nullable = false)
    private Categorie categorie;

    @Column(name = "ANNEE_MODEL", nullable = false)
    private Short anneeModele;

    @Column(name = "PRIX_DEPART", nullable = false)
    private BigDecimal prixDepart;
}
