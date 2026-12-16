package sn.edu.ept.milia.projet_jpa_milia.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

/** Métadonnées affichées en tête de la documentation Swagger/OpenAPI. */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI projetJpaMiliaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Projet JPA MILIA 2 - API REST")
                        .version("1.0.0")
                        .description("""
                                API de consultation des bases MySQL existantes `vente` et `production`.
                                Endpoints disponibles : employés, produits et stock restant par produit.
                                """)
                        .contact(new Contact().name("MILIA 2026-2027")))
                .addServersItem(new Server()
                        .url("http://localhost:8080")
                        .description("Serveur local"));
    }
}
