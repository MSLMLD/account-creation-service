package com.organization.java.account.creation.service.enums;

public enum Exchange {
    NSE("NSE"),
    BSE("BSE"),
    MCX("MCX"),
    CVL("CVL"),
    CDSL("CDSL");
    
    private final String value;
    
    Exchange(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
}
