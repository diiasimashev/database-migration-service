package com.kuma_idt11.database_migration_service.configurations;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcOperations;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableJdbcRepositories(
        basePackages = "com.kuma_idt11.database_migration_service.repositories.target_db",
        transactionManagerRef = "targetDbTransactionManager",
        jdbcAggregateOperationsRef = "targetDbJdbcOperations"
)
public class TargetDbDataSourceConfiguration {

    @Bean
    @ConfigurationProperties("app.datasource.target-db")
    public DataSourceProperties targetDbDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConfigurationProperties("app.datasource.target-db.configuration")
    public DataSource targetDbDataSource() {
        return targetDbDataSourceProperties()
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean
    public PlatformTransactionManager targetDbTransactionManager(
            @Qualifier("targetDbDataSource") DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean
    public NamedParameterJdbcOperations targetDbJdbcOperations(
            @Qualifier("targetDbDataSource") DataSource dataSource) {
        return new NamedParameterJdbcTemplate(dataSource);
    }

    @Bean
    public NamedParameterJdbcTemplate targetDbNamedParameterJdbcTemplate() {
        return new NamedParameterJdbcTemplate(targetDbDataSource());
    }
}
