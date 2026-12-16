package sn.edu.ept.milia.projet_jpa_milia.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import sn.edu.ept.milia.projet_jpa_milia.dto.EmployeDto;
import sn.edu.ept.milia.projet_jpa_milia.vente.entity.Employe;
import sn.edu.ept.milia.projet_jpa_milia.vente.repository.EmployeRepository;

/** Lecture des employés de la base {@code vente}. */
@Service
@RequiredArgsConstructor
public class EmployeService {

    private final EmployeRepository employeRepository;

    @Transactional(transactionManager = "venteTransactionManager", readOnly = true)
    public List<EmployeDto> findAll() {
        return employeRepository.findAllOrdered().stream()
                .map(this::toDto)
                .toList();
    }

    /* Les DTO évitent la sérialisation directe des entités :
       pas de récursion JSON via manager et pas de proxy Hibernate exposé. */
    private EmployeDto toDto(Employe employe) {
        return new EmployeDto(
                employe.getId(),
                employe.getPrenom(),
                employe.getNom(),
                employe.getEmail(),
                employe.getTelephone(),
                employe.getActif(),
                employe.getMagasin() != null ? employe.getMagasin().getId() : null,
                employe.getMagasin() != null ? employe.getMagasin().getNom() : null,
                employe.getManager() != null ? employe.getManager().getId() : null
        );
    }
}
