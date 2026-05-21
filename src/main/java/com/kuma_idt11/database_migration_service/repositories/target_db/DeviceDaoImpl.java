package com.kuma_idt11.database_migration_service.repositories.target_db;

import com.kuma_idt11.database_migration_service.entities.DeviceEntity;
import com.kuma_idt11.database_migration_service.enums.DeviceIdIssuer;
import com.kuma_idt11.database_migration_service.enums.OperationSystem;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Optional;

@Component
public class DeviceDaoImpl implements DeviceDao {

    @Qualifier("targetDbNamedParameterJdbcTemplate")
    private final NamedParameterJdbcTemplate jdbcTemplate;


    public DeviceDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public Optional<DeviceEntity> findByMsisdn(String msisdn) {

        String sql = """
                    SELECT *
                    FROM push_notification_devices
                    WHERE msisdn = :msisdn;
                    """;
        try {
            DeviceEntity device = jdbcTemplate.queryForObject(
                    sql,
                    Collections.singletonMap("msisdn", msisdn),
                    (rs, rowNum) -> new DeviceEntity(
                            rs.getString("msisdn"),
                            rs.getString("device_id"),
                            rs.getLong("device_id_version"),
                            rs.getObject("device_id_issuer", DeviceIdIssuer.class),
                            rs.getObject("operation_system", OperationSystem.class),
                            rs.getTimestamp("created_date").toLocalDateTime(),
                            rs.getTimestamp("updated_date").toLocalDateTime()
                    )
            );
            return Optional.ofNullable(device);

        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
