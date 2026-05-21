package com.kuma_idt11.database_migration_service.entities;

import com.kuma_idt11.database_migration_service.enums.DeviceIdIssuer;
import com.kuma_idt11.database_migration_service.enums.OperationSystem;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table(name = "push_notification_devices")
public class DeviceEntity {

    @Id
    private String msisdn;

    @Column("device_id")
    private String deviceId;

    @Column("device_id_version")
    private Long deviceIdVersion;

    @Column("device_id_issuer")
    private DeviceIdIssuer deviceIdIssuer;

    @Column("operation_system")
    private OperationSystem operationSystem;

    @Column("created_date")
    private LocalDateTime createdDate;

    @Column("updated_date")
    private LocalDateTime updatedDate;


    public DeviceEntity(String msisdn, String deviceId, Long deviceIdVersion,
                        DeviceIdIssuer deviceIdIssuer, OperationSystem operationSystem,
                        LocalDateTime createdDate, LocalDateTime updatedDate) {
        this.msisdn = msisdn;
        this.deviceId = deviceId;
        this.deviceIdVersion = deviceIdVersion;
        this.deviceIdIssuer = deviceIdIssuer;
        this.operationSystem = operationSystem;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }


    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public Long getDeviceIdVersion() {
        return deviceIdVersion;
    }

    public void setDeviceIdVersion(Long deviceIdVersion) {
        this.deviceIdVersion = deviceIdVersion;
    }

    public DeviceIdIssuer getDeviceIdIssuer() {
        return deviceIdIssuer;
    }

    public void setDeviceIdIssuer(DeviceIdIssuer deviceIdIssuer) {
        this.deviceIdIssuer = deviceIdIssuer;
    }

    public OperationSystem getOperationSystem() {
        return operationSystem;
    }

    public void setOperationSystem(OperationSystem operationSystem) {
        this.operationSystem = operationSystem;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }
}
