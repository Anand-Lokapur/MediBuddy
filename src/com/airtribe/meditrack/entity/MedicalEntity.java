package com.airtribe.meditrack.entity;

public abstract class MedicalEntity {
    protected String id;

    protected MedicalEntity(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public abstract Bill generateBill(Appointment appointment);
}

