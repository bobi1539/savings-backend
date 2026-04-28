package com.zero.savings.persistence.util;

import java.text.MessageFormat;

public final class StringUtil {

    private StringUtil() {

    }

    public static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    public static String queryLike(String string) {
        return MessageFormat.format("%{0}%", string);
    }
}
