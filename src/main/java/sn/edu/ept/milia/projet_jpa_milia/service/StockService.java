package sn.edu.ept.milia.projet_jpa_milia.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import sn.edu.ept.milia.projet_jpa_milia.dto.StockMagasinDto;
import sn.edu.ept.milia.projet_jpa_milia.dto.StockProduitDto;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.Produit;
import sn.edu.ept.milia.projet_jpa_milia.production.entity.Stock;
import sn.edu.ept.milia.projet_jpa_milia.production.repository.ProduitRepository;
import sn.edu.ept.milia.projet_jpa_milia.production.repository.StockRepository;

/**
 * Calcul du stock restant par produit.
 *
 * <p>La somme est faite sur toutes les lignes {@code stock} de la base
 * {@code production}. Le détail par magasin ne contient que son identifiant :
 * la table {@code magasin} appartient à l'autre base et n'est pas jointe ici.</p>
 */
@Service
@RequiredArgsConstructor
public class StockService {

    private final ProduitRepository produitRepository;
    private final StockRepository stockRepository;

    @Transactional(transactionManager = "productionTransactionManager", readOnly = true)
    public List<StockProduitDto> findStockParProduit() {
        Map<Integer, List<StockMagasinDto>> stocksParProduit = new LinkedHashMap<>();

        for (Stock stock : stockRepository.findAllWithProduit()) {
            if (stock.getProduit() == null || stock.getId() == null) {
                continue;
            }
            stocksParProduit
                    .computeIfAbsent(stock.getProduit().getId(), ignored -> new ArrayList<>())
                    .add(new StockMagasinDto(stock.getId().getMagasinId(), stock.getQuantite()));
        }

        return produitRepository.findAllOrdered().stream()
                .map(produit -> toDto(produit, stocksParProduit.getOrDefault(produit.getId(), List.of())))
                .toList();
    }

    private StockProduitDto toDto(Produit produit, List<StockMagasinDto> stocks) {
        List<StockMagasinDto> detail = stocks.stream()
                .sorted(Comparator.comparing(StockMagasinDto::magasinId))
                .toList();

        int total = detail.stream()
                .mapToInt(stock -> stock.quantite() != null ? stock.quantite() : 0)
                .sum();

        return new StockProduitDto(produit.getId(), produit.getNom(), total, detail);
    }
}
