package sn.edu.ept.milia.projet_jpa_milia.vente.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Mapping de la table existante {@code vente.employe}. */
@Entity
@Table(name = "employe")
@Getter
@Setter
@NoArgsConstructor
public class Employe extends Personne {

    @Column(name = "ACTIF", nullable = false)
    private Boolean actif;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    /** Auto-référence permise par la colonne {@code MANAGER_ID}. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MANAGER_ID")
    private Employe manager;
}
