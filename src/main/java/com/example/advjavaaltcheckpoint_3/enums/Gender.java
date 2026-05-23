package com.example.advjavaaltcheckpoint_3.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Gender {
    MALE,
    FEMALE,
    UNKNOWN;

    @JsonCreator
    public static Gender fromString(String source) {
        if (source == null) {
            return UNKNOWN;
        }

        try {
            return Gender.valueOf(source.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }
}