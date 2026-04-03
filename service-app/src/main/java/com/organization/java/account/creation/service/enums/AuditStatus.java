package com.organization.java.account.creation.service.enums;

public enum AuditStatus {
    SUCCESS("SUCCESS"),
    FAILURE("FAILURE");

    private final String value;

    AuditStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
