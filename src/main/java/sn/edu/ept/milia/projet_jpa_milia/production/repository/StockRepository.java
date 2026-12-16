package sn.edu.ept.milia.projet_jpa_milia.production.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import sn.edu.ept.milia.projet_jpa_milia.production.entity.Stock;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.StockId;

/** Accès à la table {@code production.stock}. */
public interface StockRepository extends JpaRepository<Stock, StockId> {

    /**
     * Toutes les lignes de stock avec leur produit (jointure locale à
     * {@code production}). Aucune jointure vers {@code vente.magasin} n'est
     * faite : seul l'identifiant issu de la clé composite est utilisé.
     */
    @Query("select s from Stock s join fetch s.produit p order by p.id")
    List<Stock> findAllWithProduit();
}
