package com.kuma_idt11.database_migration_service.reader;

import com.kuma_idt11.database_migration_service.entities.UserInfoEntity;
import com.kuma_idt11.database_migration_service.mappers.UserInfoRowMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.infrastructure.item.database.JdbcCursorItemReader;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class UserInfoReaderConfig {

    private static final Logger logger = LoggerFactory.getLogger(UserInfoReaderConfig.class);

    @Bean("userInfoReader")
    public JdbcCursorItemReader<UserInfoEntity> userInfoReader(
            @Qualifier("sourceDbDataSource") DataSource servicePlatformDataSource) {

        logger.info("start reading data");

        String sqlQuery = """
                SELECT * FROM USER_INFO
                WHERE LAST_LOGIN_DATE > CURRENT_DATE - INTERVAL '1' MONTH
                  AND (DEVICEID IS NOT NULL OR DEVICE_FCM_ID IS NOT NULL)
                  AND MSISDN IS NOT NULL
            """;

        JdbcCursorItemReader<UserInfoEntity> reader = new JdbcCursorItemReader<>(
                servicePlatformDataSource,
                sqlQuery,
                new UserInfoRowMapper()
        );
        reader.setFetchSize(200);

        return reader;
    }
}


