package com.organization.java.account.creation.service.enums;

public enum SegmentName {
    CUR("CUR"),
    EQ("EQ"),
    FO("FO"),
    COM("COM");

    private final String value;

    SegmentName(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
