package com.kuma_idt11.database_migration_service.configurations;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.repository.support.JdbcJobRepositoryFactoryBean;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

    @Bean
    public JobRepository jobRepository(
            @Qualifier("targetDbDataSource") DataSource dataSource,
            @Qualifier("targetDbTransactionManager") PlatformTransactionManager transactionManager)
            throws Exception {

        ResourceDatabasePopulator populator = new ResourceDatabasePopulator();

        String vendor = "postgres"; // Use the specific type for your database

        populator.addScript(new ClassPathResource(
                String.format("org/springframework/batch/core/schema-drop-%s.sql", vendor)));
        populator.addScript(new ClassPathResource(
                String.format("org/springframework/batch/core/schema-%s.sql", vendor)));

        populator.setIgnoreFailedDrops(true);
        populator.execute(dataSource);

        JdbcJobRepositoryFactoryBean factory = new JdbcJobRepositoryFactoryBean();
        factory.setDataSource(dataSource);
        factory.setTransactionManager(transactionManager);
        factory.afterPropertiesSet();
        return factory.getObject();
    }
}
