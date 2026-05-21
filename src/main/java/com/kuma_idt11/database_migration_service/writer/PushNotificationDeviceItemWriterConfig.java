package com.kuma_idt11.database_migration_service.writer;

import com.kuma_idt11.database_migration_service.entities.DeviceEntity;
import com.kuma_idt11.database_migration_service.enums.DeviceIdIssuer;
import com.kuma_idt11.database_migration_service.enums.OperationSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.infrastructure.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Timestamp;
import java.sql.Types;

@Configuration
public class  PushNotificationDeviceItemWriterConfig {

    private static final Logger logger = LoggerFactory.getLogger(PushNotificationDeviceItemWriterConfig.class);

    @Bean("deviceWriter")
    public JdbcBatchItemWriter<DeviceEntity> deviceWrite(
            @Qualifier("targetDbDataSource") DataSource dataSource) {

        logger.info("start writing data");

        String query = """
                INSERT INTO devices (
                    msisdn, device_id, device_id_version, device_id_issuer,
                    operation_system, created_date, updated_date)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                ON CONFLICT (msisdn)
                DO UPDATE SET
                    updated_date = NOW();
                """;

        return new JdbcBatchItemWriterBuilder<DeviceEntity>()
                .dataSource(dataSource)
                .itemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>())
                .sql(query)
                .itemPreparedStatementSetter((device, ps) -> {
                    ps.setString(1, device.getMsisdn());
                    ps.setString(2, device.getDeviceId());
                    ps.setLong(3, device.getDeviceIdVersion());
                    ps.setObject(4, DeviceIdIssuer.fromValue(device.getDeviceIdIssuer().getValue()), Types.VARCHAR);
                    ps.setObject(5, OperationSystem.fromValue(device.getOperationSystem().getValue()), Types.VARCHAR);
                    ps.setTimestamp(6, Timestamp.valueOf(device.getCreatedDate()));
                    ps.setTimestamp(7, Timestamp.valueOf(device.getUpdatedDate()));
                })
                .build();
    }
}
