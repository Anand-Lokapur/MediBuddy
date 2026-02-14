package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class DoctorService {
    private final DataStore<Doctor> store = new DataStore<>();

    public Doctor createDoctor(String name, int age, String phone, Specialization specialization, double fee) {
        String id = IdGenerator.getLazyInstance().nextId("D");
        Doctor doctor = new Doctor(id, name, age, phone, specialization, fee);
        store.add(id, doctor);
        return doctor;
    }

    public void addDoctor(Doctor doctor) {
        Validator.requireNonNull(doctor, "Doctor");
        store.add(doctor.getId(), doctor);
    }

    public Doctor getDoctorById(String id) {
        return store.get(id);
    }

    public List<Doctor> listAll() {
        return store.getAll();
    }

    public Doctor removeDoctor(String id) {
        return store.remove(id);
    }

    public List<Doctor> searchByQuery(String query) {
        if (query == null) {
            return new ArrayList<>();
        }
        return store.getAll().stream()
                .filter(doctor -> doctor.matches(query))
                .collect(Collectors.toList());
    }

    public List<Doctor> findBySpecialization(Specialization specialization) {
        return store.getAll().stream()
                .filter(doctor -> doctor.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }

    public List<Doctor> sortByFeeAscending() {
        List<Doctor> doctors = new ArrayList<>(store.getAll());
        doctors.sort(Comparator.comparingDouble(Doctor::getConsultationFee));
        return doctors;
    }

    public double averageFee() {
        return store.getAll().stream()
                .mapToDouble(Doctor::getConsultationFee)
                .average()
                .orElse(0.0);
    }

    public void loadFromCsv(String filePath) throws IOException {
        for (String[] row : CSVUtil.readCsv(filePath)) {
            if (row.length < 6) {
                continue;
            }
            String id = row[0];
            String name = row[1];
            int age = Integer.parseInt(row[2]);
            String phone = row[3];
            Specialization specialization = Specialization.valueOf(row[4].toUpperCase(Locale.ROOT));
            double fee = Double.parseDouble(row[5]);
            store.add(id, new Doctor(id, name, age, phone, specialization, fee));
        }
    }

    public void saveToCsv(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Doctor doctor : store.getAll()) {
            lines.add(String.join(",",
                    doctor.getId(),
                    doctor.getName(),
                    String.valueOf(doctor.getAge()),
                    doctor.getPhone(),
                    doctor.getSpecialization().name(),
                    String.valueOf(doctor.getConsultationFee())));
        }
        CSVUtil.writeCsv(filePath, lines);
    }
}

