package sn.edu.ept.milia.projet_jpa_milia.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import sn.edu.ept.milia.projet_jpa_milia.dto.EmployeDto;
import sn.edu.ept.milia.projet_jpa_milia.vente.entity.Employe;
import sn.edu.ept.milia.projet_jpa_milia.vente.entity.Magasin;
import sn.edu.ept.milia.projet_jpa_milia.vente.repository.EmployeRepository;

@ExtendWith(MockitoExtension.class)
class EmployeServiceTest {

    @Mock
    private EmployeRepository employeRepository;

    @InjectMocks
    private EmployeService employeService;

    @Test
    void retourneLesEmployesSansExposerLesEntites() {
        Magasin magasin = new Magasin();
        magasin.setId(1);
        magasin.setNom("Santa Cruz Bikes");

        Employe employe = new Employe();
        employe.setId(10);
        employe.setPrenom("Jane");
        employe.setNom("Doe");
        employe.setEmail("jane.doe@example.com");
        employe.setTelephone("(831) 476-4321");
        employe.setActif(true);
        employe.setMagasin(magasin);

        when(employeRepository.findAllOrdered()).thenReturn(List.of(employe));

        List<EmployeDto> resultat = employeService.findAll();

        assertEquals(1, resultat.size());
        assertEquals(10, resultat.getFirst().id());
        assertEquals("Doe", resultat.getFirst().nom());
        assertEquals(1, resultat.getFirst().magasinId());
        assertEquals("Santa Cruz Bikes", resultat.getFirst().magasinNom());
    }
}
