package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.util.Validator;

import java.time.LocalDateTime;

public class Appointment implements Cloneable {
    private String id;
    private Doctor doctor;
    private Patient patient;
    private LocalDateTime dateTime;
    private AppointmentStatus status;

    public Appointment(String id, Doctor doctor, Patient patient, LocalDateTime dateTime, AppointmentStatus status) {
        this.id = id;
        setDoctor(doctor);
        setPatient(patient);
        setDateTime(dateTime);
        setStatus(status);
    }

    public String getId() {
        return id;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        Validator.requireNonNull(doctor, "Doctor");
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        Validator.requireNonNull(patient, "Patient");
        this.patient = patient;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        Validator.requireNonNull(dateTime, "Date/time");
        this.dateTime = dateTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        Validator.requireNonNull(status, "Status");
        this.status = status;
    }

    @Override
    public Appointment clone() {
        return new Appointment(id, doctor.clone(), patient.clone(), dateTime, status);
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id='" + id + "', doctor=" + doctor.getName() +
                ", patient=" + patient.getName() +
                ", dateTime=" + dateTime +
                ", status=" + status +
                "}";
    }
}

