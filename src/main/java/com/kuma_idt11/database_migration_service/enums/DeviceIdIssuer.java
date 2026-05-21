package com.kuma_idt11.database_migration_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum DeviceIdIssuer {

    FCM("FCM"),
    APNS("APNS");


    private final String value;


    DeviceIdIssuer(String value) {
        this.value = value;
    }


    public String getValue() {
        return value;
    }


    @JsonCreator
    public static DeviceIdIssuer fromValue(String value) {
        for (DeviceIdIssuer os : DeviceIdIssuer.values()) {
            if (os.value.equalsIgnoreCase(value)) {
                return os;
            }
        }
        throw new IllegalArgumentException("Unknown device id issuer: " + value);
    }

    public static DeviceIdIssuer resolveDeviceIdIssuer(String operationSystem) {
        DeviceIdIssuer deviceIdIssuer = null;

        if (operationSystem.equalsIgnoreCase("android")) {
            deviceIdIssuer = DeviceIdIssuer.FCM;
        } else if (operationSystem.equalsIgnoreCase("ios")) {
            deviceIdIssuer = DeviceIdIssuer.APNS;
        }

        return deviceIdIssuer;
    }
}

