package sn.edu.ept.milia.projet_jpa_milia.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import sn.edu.ept.milia.projet_jpa_milia.dto.ProduitDto;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.Categorie;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.Marque;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.Produit;
import sn.edu.ept.milia.projet_jpa_milia.production.repository.ProduitRepository;

@ExtendWith(MockitoExtension.class)
class ProduitServiceTest {

    @Mock
    private ProduitRepository produitRepository;

    @InjectMocks
    private ProduitService produitService;

    @Test
    void retourneLesProduitsAvecMarqueEtCategorie() {
        Marque marque = new Marque();
        marque.setId(9);
        marque.setNom("Trek");

        Categorie categorie = new Categorie();
        categorie.setId(6);
        categorie.setNom("Mountain Bikes");

        Produit produit = new Produit();
        produit.setId(1);
        produit.setNom("Trek 820 - 2016");
        produit.setMarque(marque);
        produit.setCategorie(categorie);
        produit.setAnneeModele((short) 2016);
        produit.setPrixDepart(new BigDecimal("379.99"));

        when(produitRepository.findAllOrdered()).thenReturn(List.of(produit));

        List<ProduitDto> resultat = produitService.findAll();

        assertEquals(1, resultat.size());
        assertEquals("Trek", resultat.getFirst().marque());
        assertEquals("Mountain Bikes", resultat.getFirst().categorie());
        assertEquals(new BigDecimal("379.99"), resultat.getFirst().prixDepart());
    }
}
