package sn.edu.ept.milia.projet_jpa_milia.production.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Mapping de la table existante {@code production.marque}. */
@Entity
@Table(name = "marque")
@Getter
@Setter
@NoArgsConstructor
public class Marque {

    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;
}
