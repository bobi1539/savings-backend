package com.zero.savings.domain.shared.string;

public final class StringUtils {

    private StringUtils() {

    }

    public static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
