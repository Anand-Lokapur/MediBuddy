package com.airtribe.meditrack;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.AIHelper;
import com.airtribe.meditrack.util.DateUtil;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private final DoctorService doctorService = new DoctorService();
    private final PatientService patientService = new PatientService();
    private final AppointmentService appointmentService = new AppointmentService();

    public static void main(String[] args) {
        Main app = new Main();
        app.bootstrap(args);
        app.runMenu();
    }

    private void bootstrap(String[] args) {
        for (String arg : args) {
            if ("--loadData".equalsIgnoreCase(arg)) {
                try {
                    doctorService.loadFromCsv(Constants.DOCTORS_CSV);
                    patientService.loadFromCsv(Constants.PATIENTS_CSV);
                } catch (IOException e) {
                    System.out.println("Failed to load data: " + e.getMessage());
                }
            }
        }
    }

    private void runMenu() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Select option: ");
            try {
                switch (choice) {
                    case 1:
                        createDoctor(scanner);
                        break;
                    case 2:
                        createPatient(scanner);
                        break;
                    case 3:
                        createAppointment(scanner);
                        break;
                    case 4:
                        listDoctors();
                        break;
                    case 5:
                        listPatients();
                        break;
                    case 6:
                        listAppointments();
                        break;
                    case 7:
                        cancelAppointment(scanner);
                        break;
                    case 8:
                        generateBill(scanner);
                        break;
                    case 9:
                        saveData();
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InvalidDataException ex) {
                System.out.println("Validation error: " + ex.getMessage());
            } catch (RuntimeException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== MediTrack Menu ===");
        System.out.println("1. Add Doctor");
        System.out.println("2. Add Patient");
        System.out.println("3. Create Appointment");
        System.out.println("4. List Doctors");
        System.out.println("5. List Patients");
        System.out.println("6. List Appointments");
        System.out.println("7. Cancel Appointment");
        System.out.println("8. Generate Bill");
        System.out.println("9. Save Data (CSV)");
        System.out.println("0. Exit");
    }

    private void createDoctor(Scanner scanner) {
        String name = readString(scanner, "Name: ");
        int age = readInt(scanner, "Age: ");
        String phone = readString(scanner, "Phone: ");
        Specialization specialization = readSpecialization(scanner);
        double fee = readDouble(scanner, "Consultation fee: ");
        Doctor doctor = doctorService.createDoctor(name, age, phone, specialization, fee);
        System.out.println("Created: " + doctor);
    }

    private void createPatient(Scanner scanner) {
        String name = readString(scanner, "Name: ");
        int age = readInt(scanner, "Age: ");
        String phone = readString(scanner, "Phone: ");
        String gender = readString(scanner, "Gender: ");
        boolean insured = readBoolean(scanner, "Insured (true/false): ");
        List<String> symptoms = readSymptoms(scanner);
        Patient patient = patientService.createPatient(name, age, phone, gender, insured, symptoms);
        System.out.println("Created: " + patient);
    }

    private void createAppointment(Scanner scanner) {
        String doctorId = readString(scanner, "Doctor ID: ");
        String patientId = readString(scanner, "Patient ID: ");
        String dateTimeInput = readString(scanner, "Date/time (yyyy-MM-dd HH:mm or yyyy-MM-dd): ");
        Doctor doctor = doctorService.getDoctorById(doctorId);
        Patient patient = patientService.getPatientById(patientId);
        if (doctor == null || patient == null) {
            System.out.println("Doctor or Patient not found.");
            return;
        }
        LocalDateTime dateTime = DateUtil.parseDateTime(dateTimeInput);
        Appointment appointment = appointmentService.createAppointment(doctor, patient, dateTime);
        appointment.setStatus(AppointmentStatus.CONFIRMED);
        System.out.println("Created: " + appointment);
        Specialization suggestion = AIHelper.recommendSpecialization(String.join(" ", patient.getSymptoms()));
        System.out.println("AI suggestion for symptoms: " + suggestion);
    }

    private void listDoctors() {
        List<Doctor> doctors = doctorService.listAll();
        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }
        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
        System.out.println("Average fee: " + doctorService.averageFee());
    }

    private void listPatients() {
        List<Patient> patients = patientService.listAll();
        if (patients.isEmpty()) {
            System.out.println("No patients available.");
            return;
        }
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    private void listAppointments() {
        List<Appointment> appointments = appointmentService.listAll();
        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }
        for (Appointment appointment : appointments) {
            System.out.println(appointment);
        }
        Map<String, Long> analytics = appointmentService.appointmentsPerDoctor();
        System.out.println("Appointments per doctor: " + analytics);
    }

    private void cancelAppointment(Scanner scanner) {
        String id = readString(scanner, "Appointment ID: ");
        appointmentService.cancelAppointment(id);
        System.out.println("Cancelled appointment: " + id);
    }

    private void generateBill(Scanner scanner) {
        String appointmentId = readString(scanner, "Appointment ID: ");
        Appointment appointment = appointmentService.getById(appointmentId);
        Bill bill = appointment.getPatient().generateBill(appointment);
        System.out.println("Generated: " + bill);
    }

    private void saveData() {
        try {
            // Ensure data directory exists
            java.io.File dataDir = new java.io.File(Constants.DATA_DIR);
            if (!dataDir.exists()) {
                dataDir.mkdirs();
            }
            doctorService.saveToCsv(Constants.DOCTORS_CSV);
            patientService.saveToCsv(Constants.PATIENTS_CSV);
            System.out.println("Saved data to CSV.");
        } catch (IOException e) {
            System.out.println("Failed to save data: " + e.getMessage());
        }
    }

    private Specialization readSpecialization(Scanner scanner) {
        System.out.println("Specializations:");
        for (Specialization specialization : Specialization.values()) {
            System.out.println("- " + specialization.name());
        }
        String value = readString(scanner, "Enter specialization: ");
        return Specialization.valueOf(value.trim().toUpperCase());
    }

    private List<String> readSymptoms(Scanner scanner) {
        List<String> symptoms = new ArrayList<>();
        String raw = readString(scanner, "Symptoms (comma separated): ");
        for (String symptom : raw.split(",")) {
            if (!symptom.trim().isEmpty()) {
                symptoms.add(symptom.trim());
            }
        }
        return symptoms;
    }

    private int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private boolean readBoolean(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Boolean.parseBoolean(scanner.nextLine().trim());
    }

    private String readString(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
