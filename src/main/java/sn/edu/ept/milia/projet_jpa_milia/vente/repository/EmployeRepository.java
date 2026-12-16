package sn.edu.ept.milia.projet_jpa_milia.vente.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import sn.edu.ept.milia.projet_jpa_milia.vente.entity.Employe;

/** Accès à la table {@code vente.employe}. */
public interface EmployeRepository extends JpaRepository<Employe, Integer> {

    /**
     * Charge les employés avec leur magasin et leur manager pour éviter les
     * accès paresseux lors de la conversion en DTO.
     */
    @Query("select e from Employe e order by e.id")
    @EntityGraph(attributePaths = {"magasin", "manager"})
    List<Employe> findAllOrdered();
}
