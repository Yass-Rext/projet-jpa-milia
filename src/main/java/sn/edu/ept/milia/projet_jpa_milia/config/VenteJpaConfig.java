package sn.edu.ept.milia.projet_jpa_milia.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariDataSource;

/**
 * Configuration JPA de la base {@code vente}.
 *
 * <p>Un EntityManagerFactory dédié est nécessaire car l'application utilise
 * également la base {@code production}. Aucune stratégie Hibernate de génération
 * de schéma n'est définie : les tables existantes ne sont jamais modifiées.</p>
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "sn.edu.ept.milia.projet_jpa_milia.vente.repository",
        entityManagerFactoryRef = "venteEntityManagerFactory",
        transactionManagerRef = "venteTransactionManager"
)
public class VenteJpaConfig {

    @Bean(name = "venteDataSourceProperties")
    @ConfigurationProperties(prefix = "vente.datasource")
    public DataSourceProperties venteDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "venteDataSource")
    @Primary
    public DataSource venteDataSource(
            @Qualifier("venteDataSourceProperties") DataSourceProperties properties) {
        return properties.initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean(name = "venteEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean venteEntityManagerFactory(
            @Qualifier("venteDataSource") DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(dataSource);
        factory.setPersistenceUnitName("vente");
        factory.setPackagesToScan("sn.edu.ept.milia.projet_jpa_milia.vente.entity");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Map<String, Object> jpaProperties = new HashMap<>();
        // Le schéma est fourni par le backup SQL : Hibernate ne doit pas le piloter.
        jpaProperties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        factory.setJpaPropertyMap(jpaProperties);

        return factory;
    }

    @Bean(name = "venteTransactionManager")
    @Primary
    public JpaTransactionManager venteTransactionManager(
            @Qualifier("venteEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
