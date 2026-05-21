package com.kuma_idt11.database_migration_service.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table(name = "USER_INFO")
public class UserInfoEntity {

    @Id
    @Column("ID")
    private Long id;

    @Column("BAN")
    private String ban;

    @Column("MSISDN")
    private String msisdn;

    @Column("PHONE_ALIEN")
    private String phoneAlien;

    @Column("LAST_LOGIN_DATE")
    private LocalDateTime lastLoginDate;

    @Column("DEVICEID")
    private String deviceId;

    @Column("DEVICETYPE")
    private String deviceType;

    @Column("DEVICE_ID_VERSION")
    private Long deviceIdVersion;

    @Column("CTS")
    private LocalDateTime createdAt;

    @Column("UTS")
    private LocalDateTime updatedAt;


    public UserInfoEntity(Long id, String ban, String msisdn, String phoneAlien,
                          LocalDateTime lastLoginDate, String deviceId, String deviceType,
                          Long deviceIdVersion, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.ban = ban;
        this.msisdn = msisdn;
        this.phoneAlien = phoneAlien;
        this.lastLoginDate = lastLoginDate;
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        this.deviceIdVersion = deviceIdVersion;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBan() {
        return ban;
    }

    public void setBan(String ban) {
        this.ban = ban;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getPhoneAlien() {
        return phoneAlien;
    }

    public void setPhoneAlien(String phoneAlien) {
        this.phoneAlien = phoneAlien;
    }

    public LocalDateTime getLastLoginDate() {
        return lastLoginDate;
    }

    public void setLastLoginDate(LocalDateTime lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public Long getDeviceIdVersion() {
        return deviceIdVersion;
    }

    public void setDeviceIdVersion(Long deviceIdVersion) {
        this.deviceIdVersion = deviceIdVersion;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}

