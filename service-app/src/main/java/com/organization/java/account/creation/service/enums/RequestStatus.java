package com.organization.java.account.creation.service.enums;

public enum RequestStatus {
    PENDING_CVL("PENDING_CVL"),
    PENDING_CDSL("PENDING_CDSL"),
    PENDING_EXCHANGE("PENDING_EXCHANGE"),
    COMPLETED("COMPLETED"),
    REQUIRES_MANUAL_INTERVENTION("REQUIRES_MANUAL_INTERVENTION");
    
    private final String value;
    
    RequestStatus(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
}
