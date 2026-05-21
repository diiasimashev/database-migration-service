package com.kuma_idt11.database_migration_service.job;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataMigrationJobConfig {

    @Bean("dataMigrationJob")
    public Job migrateDataJob(@Qualifier("dataMigrationStep") Step dataMigrationStep, JobRepository jobRepository) {

        return new JobBuilder("dataMigrationJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(dataMigrationStep)
                .build();
    }
}
