package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;

import java.time.LocalDateTime;
import java.util.Arrays;

public class TestRunner {
    public static void main(String[] args) {
        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();

        Doctor doctor = doctorService.createDoctor("Dr. Rao", 45, "9999999999", Specialization.CARDIOLOGY, 500.0);
        Patient patient = patientService.createPatient("Amit", 30, "8888888888", "M", false, Arrays.asList("chest pain"));
        Appointment appointment = appointmentService.createAppointment(doctor, patient, LocalDateTime.now().plusDays(1));

        System.out.println("Doctor: " + doctor);
        System.out.println("Patient: " + patient);
        System.out.println("Appointment: " + appointment);
        System.out.println("Bill: " + patient.generateBill(appointment));
        System.out.println("Search by name: " + patientService.searchPatientByName("Amit"));
        System.out.println("Search by age: " + patientService.searchPatient(30));
        System.out.println("Appointments per doctor: " + appointmentService.appointmentsPerDoctor());
    }
}

