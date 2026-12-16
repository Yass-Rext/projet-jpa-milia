package sn.edu.ept.milia.projet_jpa_milia.vente.entity;

import sn.edu.ept.milia.projet_jpa_milia.shared.entity.Adresse;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Mapping de la table existante {@code vente.client}.
 *
 * <p>Les colonnes d'adresse sont intégrées via {@link Embedded} :
 * aucune table ni colonne supplémentaire n'est introduite.</p>
 */
@Entity
@Table(name = "client")
@Getter
@Setter
@NoArgsConstructor
public class Client extends Personne {

    @Embedded
    private Adresse adresse;
}
