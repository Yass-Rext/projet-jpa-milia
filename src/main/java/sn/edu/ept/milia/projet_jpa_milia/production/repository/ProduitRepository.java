package sn.edu.ept.milia.projet_jpa_milia.production.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import sn.edu.ept.milia.projet_jpa_milia.production.entity.Produit;

/** Accès à la table {@code production.produit}. */
public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    @Query("select p from Produit p order by p.id")
    @EntityGraph(attributePaths = {"marque", "categorie"})
    List<Produit> findAllOrdered();
}
