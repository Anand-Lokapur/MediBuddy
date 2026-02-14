package com.airtribe.meditrack.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DateUtil {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private DateUtil() {
    }

    public static LocalDateTime parseDateTime(String input) {
        try {
            return LocalDateTime.parse(input, FORMATTER);
        } catch (RuntimeException ex) {
            LocalDate date = LocalDate.parse(input);
            return date.atStartOfDay();
        }
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime.format(FORMATTER);
    }
}
