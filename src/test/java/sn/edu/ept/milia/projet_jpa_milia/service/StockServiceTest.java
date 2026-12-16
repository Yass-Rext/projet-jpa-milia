package sn.edu.ept.milia.projet_jpa_milia.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import sn.edu.ept.milia.projet_jpa_milia.dto.StockProduitDto;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.Produit;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.Stock;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.StockId;
import sn.edu.ept.milia.projet_jpa_milia.production.repository.ProduitRepository;
import sn.edu.ept.milia.projet_jpa_milia.production.repository.StockRepository;

@ExtendWith(MockitoExtension.class)
class StockServiceTest {

    @Mock
    private ProduitRepository produitRepository;

    @Mock
    private StockRepository stockRepository;

    @InjectMocks
    private StockService stockService;

    @Test
    void sommeLeStockParProduitEtGereLesProduitsSansStock() {
        Produit veloA = new Produit();
        veloA.setId(1);
        veloA.setNom("Vélo A");

        Produit veloB = new Produit();
        veloB.setId(2);
        veloB.setNom("Vélo B");

        Stock magasin2 = new Stock();
        magasin2.setId(new StockId(2, 1));
        magasin2.setProduit(veloA);
        magasin2.setQuantite(7);

        Stock magasin1 = new Stock();
        magasin1.setId(new StockId(1, 1));
        magasin1.setProduit(veloA);
        magasin1.setQuantite(5);

        when(stockRepository.findAllWithProduit()).thenReturn(List.of(magasin2, magasin1));
        when(produitRepository.findAllOrdered()).thenReturn(List.of(veloA, veloB));

        List<StockProduitDto> resultat = stockService.findStockParProduit();

        assertEquals(2, resultat.size());
        assertEquals(12, resultat.getFirst().quantiteTotale());
        assertEquals(1, resultat.getFirst().parMagasin().getFirst().magasinId());
        assertEquals(2, resultat.getFirst().parMagasin().getLast().magasinId());
        assertEquals(0, resultat.getLast().quantiteTotale());
        assertTrue(resultat.getLast().parMagasin().isEmpty());
    }
}
