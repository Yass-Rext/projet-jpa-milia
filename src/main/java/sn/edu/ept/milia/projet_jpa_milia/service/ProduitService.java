package sn.edu.ept.milia.projet_jpa_milia.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import sn.edu.ept.milia.projet_jpa_milia.dto.ProduitDto;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.Produit;
import sn.edu.ept.milia.projet_jpa_milia.production.repository.ProduitRepository;

/** Lecture des produits de la base {@code production}. */
@Service
@RequiredArgsConstructor
public class ProduitService {

    private final ProduitRepository produitRepository;

    @Transactional(transactionManager = "productionTransactionManager", readOnly = true)
    public List<ProduitDto> findAll() {
        return produitRepository.findAllOrdered().stream()
                .map(this::toDto)
                .toList();
    }

    private ProduitDto toDto(Produit produit) {
        return new ProduitDto(
                produit.getId(),
                produit.getNom(),
                produit.getMarque() != null ? produit.getMarque().getNom() : null,
                produit.getCategorie() != null ? produit.getCategorie().getNom() : null,
                produit.getAnneeModele(),
                produit.getPrixDepart()
        );
    }
}
