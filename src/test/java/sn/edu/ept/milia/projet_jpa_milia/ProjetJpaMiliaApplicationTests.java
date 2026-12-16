package sn.edu.ept.milia.projet_jpa_milia;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Test léger de la classe d'amorçage. Le contexte Spring complet n'est pas
 * démarré ici afin de ne pas exiger de serveur MySQL pendant les tests unitaires.
 */
class ProjetJpaMiliaApplicationTests {

    @Test
    void applicationEstUneApplicationSpringBoot() {
        assertTrue(ProjetJpaMiliaApplication.class.isAnnotationPresent(SpringBootApplication.class));
    }
}
