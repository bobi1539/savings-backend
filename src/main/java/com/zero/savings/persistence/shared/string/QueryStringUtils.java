package com.zero.savings.persistence.shared.string;

public final class QueryStringUtils {

    private QueryStringUtils() {

    }

    public static String likeContains(String value) {
        return "%" + value + "%";
    }
}
