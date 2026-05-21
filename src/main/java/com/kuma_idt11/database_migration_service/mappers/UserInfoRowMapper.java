package com.kuma_idt11.database_migration_service.mappers;

import com.kuma_idt11.database_migration_service.entities.UserInfoEntity;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

@Component
public class UserInfoRowMapper implements RowMapper<UserInfoEntity> {

    @Override
    public UserInfoEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new UserInfoEntity(
                rs.getLong("ID"),
                rs.getString("BAN"),
                rs.getString("MSISDN"),
                rs.getString("PHONE_ALIEN"),
                rs.getTimestamp("LAST_LOGIN_DATE").toLocalDateTime(),
                rs.getString("DEVICEID"),
                rs.getString("DEVICETYPE"),
                rs.getLong("DEVICE_ID_VERSION"),
                LocalDateTime.now(),
                null
        );
    }
}
