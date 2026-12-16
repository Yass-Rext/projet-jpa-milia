package sn.edu.ept.milia.projet_jpa_milia.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import sn.edu.ept.milia.projet_jpa_milia.dto.EmployeDto;
import sn.edu.ept.milia.projet_jpa_milia.dto.ProduitDto;
import sn.edu.ept.milia.projet_jpa_milia.dto.StockMagasinDto;
import sn.edu.ept.milia.projet_jpa_milia.dto.StockProduitDto;
import sn.edu.ept.milia.projet_jpa_milia.service.EmployeService;
import sn.edu.ept.milia.projet_jpa_milia.service.ProduitService;
import sn.edu.ept.milia.projet_jpa_milia.service.StockService;

@ExtendWith(MockitoExtension.class)
class RestControllersTest {

    @Mock
    private EmployeService employeService;

    @Mock
    private ProduitService produitService;

    @Mock
    private StockService stockService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(
                new EmployeController(employeService),
                new ProduitController(produitService),
                new StockController(stockService)
        ).build();
    }

    @Test
    void listeLesEmployes() throws Exception {
        when(employeService.findAll()).thenReturn(List.of(new EmployeDto(
                10, "Jane", "Doe", "jane@example.com", null, true, 1, "Santa Cruz Bikes", null)));

        mockMvc.perform(get("/api/employes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("Doe"))
                .andExpect(jsonPath("$[0].magasinNom").value("Santa Cruz Bikes"));
    }

    @Test
    void listeLesProduits() throws Exception {
        when(produitService.findAll()).thenReturn(List.of(new ProduitDto(
                1, "Trek 820 - 2016", "Trek", "Mountain Bikes", (short) 2016, new BigDecimal("379.99"))));

        mockMvc.perform(get("/api/produits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("Trek 820 - 2016"))
                .andExpect(jsonPath("$[0].marque").value("Trek"));
    }

    @Test
    void afficheLeStockRestantParProduit() throws Exception {
        when(stockService.findStockParProduit()).thenReturn(List.of(new StockProduitDto(
                1, "Trek 820 - 2016", 27, List.of(new StockMagasinDto(1, 27)))));

        mockMvc.perform(get("/api/stocks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].produitId").value(1))
                .andExpect(jsonPath("$[0].quantiteTotale").value(27))
                .andExpect(jsonPath("$[0].parMagasin[0].magasinId").value(1));
    }
}
