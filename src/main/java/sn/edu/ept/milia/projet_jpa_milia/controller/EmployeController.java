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
import sn.edu.ept.milia.projet_jpa_milia.dto.EmployeDto;
import sn.edu.ept.milia.projet_jpa_milia.service.EmployeService;

/** GET /api/employes : liste des employés de la base {@code vente}. */
@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
@Tag(name = "Employés", description = "Consultation des employés de la base vente")
public class EmployeController {

    private final EmployeService employeService;

    @GetMapping
    @Operation(
            summary = "Lister les employés",
            description = "Retourne tous les employés avec leur magasin et leur manager éventuel."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des employés",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = EmployeDto.class)))
    )
    public List<EmployeDto> findAll() {
        return employeService.findAll();
    }
}
