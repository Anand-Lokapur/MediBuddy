package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.util.Validator;

import java.util.ArrayList;
import java.util.List;

public class Patient extends Person implements Cloneable {
    private String gender;
    private boolean insured;
    private List<String> symptoms;

    public Patient(String id, String name, int age, String phone, String gender, boolean insured, List<String> symptoms) {
        super(id, name, age, phone);
        setGender(gender);
        this.insured = insured;
        this.symptoms = new ArrayList<>(symptoms == null ? new ArrayList<String>() : symptoms);
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        Validator.requireNonBlank(gender, "Gender");
        this.gender = gender;
    }

    public boolean isInsured() {
        return insured;
    }

    public void setInsured(boolean insured) {
        this.insured = insured;
    }

    public List<String> getSymptoms() {
        return new ArrayList<>(symptoms);
    }

    public void addSymptom(String symptom) {
        Validator.requireNonBlank(symptom, "Symptom");
        this.symptoms.add(symptom);
    }

    @Override
    public Bill generateBill(Appointment appointment) {
        double base = appointment.getDoctor().getConsultationFee();
        double discount = (getAge() >= 60) ? Constants.SENIOR_DISCOUNT : 0.0;
        Bill bill = new Bill(appointment.getId(), base, Constants.TAX_RATE);
        bill.applyDiscount(discount);
        return bill;
    }

    @Override
    public Patient clone() {
        return new Patient(getId(), getName(), getAge(), getPhone(), gender, insured, symptoms);
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id='" + getId() + "', name='" + getName() + "', age=" + getAge() +
                ", phone='" + getPhone() + "', gender='" + gender + "', insured=" + insured +
                ", symptoms=" + symptoms +
                "}";
    }
}

