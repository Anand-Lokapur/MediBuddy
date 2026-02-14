package com.airtribe.meditrack.interfaces;

public interface Searchable {
    boolean matches(String query);

    default boolean matchesIgnoreCase(String source, String query) {
        if (source == null || query == null) {
            return false;
        }
        return source.toLowerCase().contains(query.toLowerCase());
    }
}
