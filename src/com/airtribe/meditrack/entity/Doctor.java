package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.util.Validator;

public class Doctor extends Person implements Cloneable {
    private Specialization specialization;
    private double consultationFee;

    public Doctor(String id, String name, int age, String phone, Specialization specialization, double consultationFee) {
        super(id, name, age, phone);
        setSpecialization(specialization);
        setConsultationFee(consultationFee);
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        Validator.requireNonNull(specialization, "Specialization");
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        Validator.requireNonNegative(consultationFee, "Consultation fee");
        this.consultationFee = consultationFee;
    }

    @Override
    public Bill generateBill(Appointment appointment) {
        return new Bill(appointment.getId(), consultationFee, Constants.TAX_RATE);
    }

    @Override
    public Doctor clone() {
        return new Doctor(getId(), getName(), getAge(), getPhone(), specialization, consultationFee);
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id='" + getId() + "', name='" + getName() + "', age=" + getAge() +
                ", phone='" + getPhone() + "', specialization=" + specialization +
                ", consultationFee=" + consultationFee +
                "}";
    }

    @Override
    public boolean matches(String query) {
        if (super.matches(query)) {
            return true;
        }
        return specialization != null && matchesIgnoreCase(specialization.name(), query);
    }
}
