package com.kuma_idt11.database_migration_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum OperationSystem {

    ANDROID("android"),
    IOS("ios");


    private final String value;


    OperationSystem(String value) {
        this.value = value;
    }


    public String getValue() {
        return value;
    }

    @JsonCreator
    public static OperationSystem fromValue(String value) {
        for (OperationSystem os : OperationSystem.values()) {
            if (os.value.equalsIgnoreCase(value)) {
                return os;
            }
        }
        throw new IllegalArgumentException("Unknown operation system: " + value);
    }
}