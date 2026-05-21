package com.kuma_idt11.database_migration_service.repositories.source_db;

import com.kuma_idt11.database_migration_service.entities.UserInfoEntity;

import java.util.Optional;

public interface UserInfoDao {

    Optional<UserInfoEntity> findByMsisdn(String msisdn);
}
