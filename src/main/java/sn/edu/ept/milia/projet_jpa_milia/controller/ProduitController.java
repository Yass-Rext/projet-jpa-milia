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
import sn.edu.ept.milia.projet_jpa_milia.dto.ProduitDto;
import sn.edu.ept.milia.projet_jpa_milia.service.ProduitService;

/** GET /api/produits : liste des produits de la base {@code production}. */
@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
@Tag(name = "Produits", description = "Consultation des produits de la base production")
public class ProduitController {

    private final ProduitService produitService;

    @GetMapping
    @Operation(
            summary = "Lister les produits",
            description = "Retourne tous les produits avec leur marque et leur catégorie."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des produits",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProduitDto.class)))
    )
    public List<ProduitDto> findAll() {
        return produitService.findAll();
    }
}
