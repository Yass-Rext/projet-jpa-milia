package sn.edu.ept.milia.projet_jpa_milia.vente.repository;

import sn.edu.ept.milia.projet_jpa_milia.vente.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

/** Accès à la table {@code vente.client}. */
public interface ClientRepository extends JpaRepository<Client, Integer> {
}
