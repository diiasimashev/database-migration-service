package com.kuma_idt11.database_migration_service.repositories.source_db;

import com.kuma_idt11.database_migration_service.entities.UserInfoEntity;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Optional;

@Component
public class UserInfoDaoImpl implements UserInfoDao {

    private final NamedParameterJdbcTemplate jdbcTemplate;


    public UserInfoDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public Optional<UserInfoEntity> findByMsisdn(String msisdn) {

        String sql = """
                    SELECT *
                    FROM USER_INFO
                    WHERE msisdn = :msisdn;
                    """;
        try {
            UserInfoEntity userInfo = jdbcTemplate.queryForObject(
                    sql,
                    Collections.singletonMap("MSISDN", msisdn),
                    (rs, rowNum) -> new UserInfoEntity(
                            rs.getLong("ID"),
                            rs.getString("BAN"),
                            rs.getString("MSISDN"),
                            rs.getString("PHONE_ALIEN"),
                            rs.getTimestamp("LAST_LOGIN_DATE").toLocalDateTime(),
                            rs.getString("DEVICEID"),
                            rs.getString("DEVICETYPE"),
                            rs.getLong("DEVICE_ID_VERSION"),
                            rs.getTimestamp("CTS").toLocalDateTime(),
                            rs.getTimestamp("UTS").toLocalDateTime()
                    )
            );
            return Optional.ofNullable(userInfo);

        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
