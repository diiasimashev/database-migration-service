package com.kuma_idt11.database_migration_service.processor;

import com.kuma_idt11.database_migration_service.entities.UserInfoEntity;
import com.kuma_idt11.database_migration_service.entities.DeviceEntity;
import com.kuma_idt11.database_migration_service.enums.DeviceIdIssuer;
import com.kuma_idt11.database_migration_service.enums.OperationSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataItemProcessor {

    private static final Logger logger = LoggerFactory.getLogger(DataItemProcessor.class);

    @Bean
    public ItemProcessor<UserInfoEntity, DeviceEntity> processor() {

        logger.info("start processing data");

        return userInfoEntity -> new DeviceEntity(
                userInfoEntity.getMsisdn(),
                userInfoEntity.getDeviceId(),
                userInfoEntity.getDeviceIdVersion(),
                DeviceIdIssuer.resolveDeviceIdIssuer(userInfoEntity.getDeviceType()),
                OperationSystem.fromValue(userInfoEntity.getDeviceType()),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }
}
