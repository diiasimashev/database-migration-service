package com.kuma_idt11.database_migration_service.configurations;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcOperations;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableJdbcRepositories(
        basePackages = "com.kuma_idt11.database_migration_service.repositories.source_db",
        transactionManagerRef = "sourceDbTransactionManager",
        jdbcAggregateOperationsRef = "sourceDbJdbcOperations"
)
public class SourceDbDataSourceConfiguration {

    @Bean
    @ConfigurationProperties(prefix = "app.datasource.source-db")
    public DataSourceProperties sourceDbDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @Primary
    @ConfigurationProperties(prefix = "app.datasource.source-db.configuration")
    public DataSource sourceDbDataSource() {
        return sourceDbDataSourceProperties()
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean
    @Primary
    public PlatformTransactionManager sourceDbTransactionManager(
            @Qualifier("sourceDbDataSource") DataSource dataSource) {

        return new DataSourceTransactionManager(dataSource);
    }

    @Bean
    @Primary
    public NamedParameterJdbcOperations sourceDbJdbcOperations(
            @Qualifier("sourceDbDataSource") DataSource dataSource) {
        return new NamedParameterJdbcTemplate(dataSource);
    }
}
