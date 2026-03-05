package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AppointmentService {
    private final DataStore<Appointment> store = new DataStore<>();

    public Appointment createAppointment(Doctor doctor, Patient patient, LocalDateTime dateTime) {
        Validator.requireNonNull(doctor, "Doctor");
        Validator.requireNonNull(patient, "Patient");
        Validator.requireNonNull(dateTime, "Date/time");
        String id = IdGenerator.getLazyInstance().nextId("A");
        Appointment appointment = new Appointment(id, doctor, patient, dateTime, AppointmentStatus.PENDING);
        store.add(id, appointment);
        return appointment;
    }

    public Appointment getById(String id) {
        Appointment appointment = store.get(id);
        if (appointment == null) {
            throw new AppointmentNotFoundException("Appointment not found: " + id);
        }
        return appointment;
    }

    public List<Appointment> listAll() {
        return store.getAll();
    }

    public void cancelAppointment(String id) {
        Appointment appointment = getById(id);
        appointment.setStatus(AppointmentStatus.CANCELLED);
    }

    public List<Appointment> findByStatus(AppointmentStatus status) {
        return store.getAll().stream()
                .filter(appointment -> appointment.getStatus() == status)
                .collect(Collectors.toList());
    }

    public Map<String, Long> appointmentsPerDoctor() {
        return store.getAll().stream()
                .collect(Collectors.groupingBy(a -> a.getDoctor().getId(), Collectors.counting()));
    }

    public List<Appointment> findByDoctorId(String doctorId) {
        List<Appointment> matches = new ArrayList<>();
        for (Appointment appointment : store.getAll()) {
            if (appointment.getDoctor().getId().equals(doctorId)) {
                matches.add(appointment);
            }
        }
        return matches;
    }
}

