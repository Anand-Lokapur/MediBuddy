package com.airtribe.meditrack.constants;

public final class Constants {
    public static final double TAX_RATE = 0.1; // 10% tax
    public static final double SENIOR_DISCOUNT = 0.05; // 5% discount
    public static final double CHILD_DISCOUNT = 0.05; // 5% discount

    public static final String DATA_DIR = "data";
    public static final String DOCTORS_CSV = DATA_DIR + "/doctors.csv";
    public static final String PATIENTS_CSV = DATA_DIR + "/patients.csv";
    public static final String APPOINTMENTS_CSV = DATA_DIR + "/appointments.csv";

    private Constants() {
    }
}

