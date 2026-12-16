package sn.edu.ept.milia.projet_jpa_milia.vente.repository;

import sn.edu.ept.milia.projet_jpa_milia.vente.entity.Magasin;
import org.springframework.data.jpa.repository.JpaRepository;

/** Accès à la table {@code vente.magasin}. */
public interface MagasinRepository extends JpaRepository<Magasin, Integer> {
}
