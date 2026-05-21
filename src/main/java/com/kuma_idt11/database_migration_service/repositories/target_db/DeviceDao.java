package com.kuma_idt11.database_migration_service.repositories.target_db;

import com.kuma_idt11.database_migration_service.entities.DeviceEntity;

import java.util.Optional;

public interface DeviceDao {

    Optional<DeviceEntity> findByMsisdn(String msisdn);
}
