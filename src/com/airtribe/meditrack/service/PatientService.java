package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PatientService {
    private final DataStore<Patient> store = new DataStore<>();

    public Patient createPatient(String name, int age, String phone, String gender, boolean insured, List<String> symptoms) {
        String id = IdGenerator.getLazyInstance().nextId("P");
        Patient patient = new Patient(id, name, age, phone, gender, insured, symptoms);
        store.add(id, patient);
        return patient;
    }

    public void addPatient(Patient patient) {
        Validator.requireNonNull(patient, "Patient");
        store.add(patient.getId(), patient);
    }

    public Patient getPatientById(String id) {
        return store.get(id);
    }

    public List<Patient> listAll() {
        return store.getAll();
    }

    public Patient removePatient(String id) {
        return store.remove(id);
    }

    public List<Patient> searchPatient(String id) {
        List<Patient> matches = new ArrayList<>();
        Patient patient = store.get(id);
        if (patient != null) {
            matches.add(patient);
        }
        return matches;
    }

    public List<Patient> searchPatientByName(String name) {
        return store.getAll().stream()
                .filter(patient -> patient.matches(name))
                .collect(Collectors.toList());
    }

    public List<Patient> searchPatient(int age) {
        return store.getAll().stream()
                .filter(patient -> patient.getAge() == age)
                .collect(Collectors.toList());
    }

    public List<Patient> searchByQuery(String query) {
        return store.getAll().stream()
                .filter(patient -> patient.matches(query))
                .collect(Collectors.toList());
    }

    public void loadFromCsv(String filePath) throws IOException {
        for (String[] row : CSVUtil.readCsv(filePath)) {
            if (row.length < 7) {
                continue;
            }
            String id = row[0];
            String name = row[1];
            int age = Integer.parseInt(row[2]);
            String phone = row[3];
            String gender = row[4];
            boolean insured = Boolean.parseBoolean(row[5]);
            List<String> symptoms = new ArrayList<>();
            for (int i = 6; i < row.length; i++) {
                if (!row[i].trim().isEmpty()) {
                    symptoms.add(row[i].trim());
                }
            }
            store.add(id, new Patient(id, name, age, phone, gender, insured, symptoms));
        }
    }

    public void saveToCsv(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Patient patient : store.getAll()) {
            List<String> columns = new ArrayList<>();
            columns.add(patient.getId());
            columns.add(patient.getName());
            columns.add(String.valueOf(patient.getAge()));
            columns.add(patient.getPhone());
            columns.add(patient.getGender());
            columns.add(String.valueOf(patient.isInsured()));
            columns.addAll(patient.getSymptoms());
            lines.add(String.join(",", columns));
        }
        CSVUtil.writeCsv(filePath, lines);
    }
}

