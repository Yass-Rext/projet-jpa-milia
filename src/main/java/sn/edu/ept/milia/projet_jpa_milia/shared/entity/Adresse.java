package sn.edu.ept.milia.projet_jpa_milia.shared.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Composant d'adresse réutilisé par {@code magasin} et {@code client}.
 *
 * <p>Les quatre colonnes existent à l'identique dans les deux tables :
 * ADRESSE, VILLE, ETAT et CODE_ZIP. L'objet {@link Embeddable} ne crée
 * donc aucune table supplémentaire.</p>
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Adresse implements Serializable {

    @Column(name = "ADRESSE")
    private String ligne;

    @Column(name = "VILLE")
    private String ville;

    @Column(name = "ETAT")
    private String etat;

    @Column(name = "CODE_ZIP")
    private String codeZip;
}
