package sn.edu.ept.milia.projet_jpa_milia.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import com.zaxxer.hikari.HikariDataSource;

/**
 * Configuration JPA de la base {@code production}.
 *
 * <p>Les entités de cette base sont séparées de celles de {@code vente}.
 * La clé étrangère {@code stock.MAGASIN_ID -> vente.magasin.ID} n'est pas
 * modélisée comme une association JPA afin de ne pas franchir la frontière
 * entre les deux EntityManagerFactory.</p>
 */
@Configuration
@EnableJpaRepositories(
        basePackages = "sn.edu.ept.milia.projet_jpa_milia.production.repository",
        entityManagerFactoryRef = "productionEntityManagerFactory",
        transactionManagerRef = "productionTransactionManager"
)
public class ProductionJpaConfig {

    @Bean(name = "productionDataSourceProperties")
    @ConfigurationProperties(prefix = "production.datasource")
    public DataSourceProperties productionDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "productionDataSource")
    public DataSource productionDataSource(
            @Qualifier("productionDataSourceProperties") DataSourceProperties properties) {
        return properties.initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean(name = "productionEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean productionEntityManagerFactory(
            @Qualifier("productionDataSource") DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(dataSource);
        factory.setPersistenceUnitName("production");
        factory.setPackagesToScan("sn.edu.ept.milia.projet_jpa_milia.production.entity");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Map<String, Object> jpaProperties = new HashMap<>();
        // Le schéma est fourni par le backup SQL : Hibernate ne doit pas le piloter.
        jpaProperties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        factory.setJpaPropertyMap(jpaProperties);

        return factory;
    }

    @Bean(name = "productionTransactionManager")
    public JpaTransactionManager productionTransactionManager(
            @Qualifier("productionEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
