package com.kuma_idt11.database_migration_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class DatabaseMigrationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DatabaseMigrationServiceApplication.class, args);
    }
}
