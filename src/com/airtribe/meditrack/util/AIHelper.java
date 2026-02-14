package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.Specialization;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class AIHelper {
    private static final Map<String, Specialization> RULES = new HashMap<>();

    static {
        RULES.put("skin", Specialization.DERMATOLOGY);
        RULES.put("rash", Specialization.DERMATOLOGY);
        RULES.put("heart", Specialization.CARDIOLOGY);
        RULES.put("chest", Specialization.CARDIOLOGY);
        RULES.put("bone", Specialization.ORTHOPEDICS);
        RULES.put("joint", Specialization.ORTHOPEDICS);
        RULES.put("headache", Specialization.NEUROLOGY);
        RULES.put("child", Specialization.PEDIATRICS);
    }

    private AIHelper() {
    }

    public static Specialization recommendSpecialization(String symptom) {
        if (symptom == null) {
            return Specialization.GENERAL;
        }
        String key = symptom.toLowerCase(Locale.ROOT);
        for (Map.Entry<String, Specialization> entry : RULES.entrySet()) {
            if (key.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return Specialization.GENERAL;
    }
}

