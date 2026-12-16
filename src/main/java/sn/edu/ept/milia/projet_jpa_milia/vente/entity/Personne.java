package sn.edu.ept.milia.projet_jpa_milia.vente.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Propriétés communes à {@link Employe} et {@link Client}.
 *
 * <p>{@code @MappedSuperclass} permet de partager le mapping Java sans créer
 * de table {@code personne} : chaque sous-classe continue d'utiliser sa propre
 * table ({@code employe} ou {@code client}).</p>
 */
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class Personne {

    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "PRENOM", nullable = false)
    private String prenom;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @Column(name = "TELEPHONE")
    private String telephone;

    @Column(name = "EMAIL", nullable = false)
    private String email;
}
