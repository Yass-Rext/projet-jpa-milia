package sn.edu.ept.milia.projet_jpa_milia.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import sn.edu.ept.milia.projet_jpa_milia.dto.StockProduitDto;
import sn.edu.ept.milia.projet_jpa_milia.service.StockService;

/** GET /api/stocks : stock restant pour chaque produit. */
@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
@Tag(name = "Stocks", description = "Stock restant par produit dans la base production")
public class StockController {

    private final StockService stockService;

    @GetMapping
    @Operation(
            summary = "Stock restant par produit",
            description = """
                    Somme des quantités de stock pour chaque produit, avec le détail par identifiant de magasin.
                    Les produits sans ligne de stock sont retournés avec une quantité totale à 0.
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Stock par produit",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = StockProduitDto.class)))
    )
    public List<StockProduitDto> findStockParProduit() {
        return stockService.findStockParProduit();
    }
}
