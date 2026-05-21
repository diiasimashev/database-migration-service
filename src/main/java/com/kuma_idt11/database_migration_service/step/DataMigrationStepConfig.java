package com.kuma_idt11.database_migration_service.step;

import com.kuma_idt11.database_migration_service.entities.UserInfoEntity;
import com.kuma_idt11.database_migration_service.entities.DeviceEntity;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.JdbcCursorItemReader;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class DataMigrationStepConfig {

    @Bean("dataMigrationStep")
    public Step dataMigrationStep(
            @Qualifier("userInfoReader") JdbcCursorItemReader<UserInfoEntity> reader,
            @Qualifier("deviceWriter") JdbcBatchItemWriter<DeviceEntity> writer,
            ItemProcessor<UserInfoEntity, DeviceEntity> processor,
            @Qualifier("targetDbTransactionManager") PlatformTransactionManager transactionManager,
            JobRepository jobRepository) {

        return new StepBuilder("dataMigrationStep", jobRepository)
                .<UserInfoEntity, DeviceEntity>chunk(200)
                .transactionManager(transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .startLimit(3)
                .build();
    }
}
