# MediBuddy - Medical Appointment Management System

[![Java](https://img.shields.io/badge/Java-17+-blue.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)
MediBuddy is a comprehensive Java-based console application designed to manage medical appointments, doctors, patients, and billing in healthcare clinics. The system provides a complete solution for healthcare providers to efficiently manage their operations.

## Features

### Core Functionality

- **Doctor Management**: Add, view, and manage doctor profiles with specializations and consultation fees
- **Patient Management**: Register patients with demographics, symptoms, and insurance status
- **Appointment Scheduling**: Create and manage appointments between doctors and patients
- **Billing System**: Generate bills with tax calculations and senior citizen discounts
- **AI-Powered Recommendations**: Get specialization suggestions based on patient symptoms (Currently Just a placeholder)

### Advanced Features

- **Data Persistence**: CSV-based data storage for doctors and patients
- **Search & Analytics**: Search functionality and appointment analytics per doctor
- **Validation**: Comprehensive input validation and error handling
- **Memory Management**: Efficient in-memory data storage with thread-safe operations

## Table of Contents

- [Installation](#installation)
- [Usage](#usage)
- [Project Structure](#project-structure)
- [Architecture](#architecture)
- [API Reference](#api-reference)
- [Contributing](#contributing)
- [License](#license)

## Installation

### Prerequisites

- **Java Development Kit (JDK)**: Version 17 or higher
- **Operating System**: Windows 10/11, macOS, or Linux
- **Memory**: Minimum 512MB RAM (1GB recommended)

### Setup Steps

1. **Clone the repository**:
   `ash git clone https://github.com/your-username/MediBuddy.git cd MediBuddy `
2. **Compile the project**:
   `ash# Compile all Java files

   javac -d bin -cp . src/com/airtribe/meditrack/*.java src/com/airtribe/meditrack/*/*.java
   `
3. **Run the application**:
   `ash# Run the main application

   java -cp bin com.airtribe.meditrack.Main# Or run with data loading

   java -cp bin com.airtribe.meditrack.Main --loadData
   `


## Usage

### Starting the Application

Run the application using:
`ash java -cp bin com.airtribe.meditrack.Main `

### Main Menu Options

`
=== MediTrack Menu ===

1. Add Doctor
2. Add Patient
3. Create Appointment
4. List Doctors
5. List Patients
6. List Appointments
7. Cancel Appointment
8. Generate Bill
9. Save Data (CSV)
10. Exit
    `

### Example Workflow

1. **Add a Doctor**:
   `Name: Dr. Sarah Johnson Age: 45 Phone: 555-0123 Specialization: CARDIOLOGY Consultation fee: 500.0`
2. **Add a Patient**:
   `Name: John Smith Age: 35 Phone: 555-0456 Gender: M Insured (true/false): true Symptoms (comma separated): chest pain, shortness of breath`
3. **Create an Appointment**:
   `Doctor ID: D1001 Patient ID: P1001 Date/time (yyyy-MM-dd HH:mm or yyyy-MM-dd): 2026-02-15 10:00`
4. **Generate Bill**:
   `Appointment ID: A1001`

### Data Files

The application creates CSV files in the data/ directory:

- doctors.csv: Doctor information
- patients.csv: Patient information
- ppointments.csv: Appointment data (planned for future implementation)

## Project Structure

`MediBuddy/ +-- src/ �   +-- com/airtribe/meditrack/ �       +-- Main.java                    # Application entry point �       +-- constants/ �       �   +-- Constants.java          # Application constants �       +-- entity/                     # Domain entities �       �   +-- Appointment.java �       �   +-- AppointmentStatus.java �       �   +-- Bill.java �       �   +-- BillSummary.java �       �   +-- Doctor.java �       �   +-- MedicalEntity.java �       �   +-- Patient.java �       �   +-- Person.java �       �   +-- Specialization.java �       +-- exception/                  # Custom exceptions �       �   +-- AppointmentNotFoundException.java �       �   +-- InvalidDataException.java �       +-- interface/                  # Interfaces �       �   +-- Payable.java �       �   +-- Searchable.java �       +-- service/                    # Business logic �       �   +-- AppointmentService.java �       �   +-- DoctorService.java �       �   +-- PatientService.java �       +-- test/ �       �   +-- TestRunner.java        # Test cases �       +-- util/                      # Utility classes �           +-- AIHelper.java �           +-- CSVUtil.java �           +-- DataStore.java �           +-- DateUtil.java �           +-- IdGenerator.java �           +-- Validator.java +-- data/                              # Data storage directory +-- docs/                              # Documentation �   +-- Setup_Instructions.md �   +-- JVM_Report.md +-- MediBuddy.iml                      # IntelliJ IDEA project file +-- PROJECT_ANALYSIS.md               # Project analysis document +-- README.md                         # This file`

# Architecture

### Design Patterns Used

- **Service Layer Pattern**: Business logic separated into service classes
- **Data Access Object (DAO) Pattern**: DataStore provides unified data access
- **Factory Pattern**: IdGenerator for unique ID creation
- **Strategy Pattern**: Different billing strategies for doctors and patients
- **Observer Pattern**: Event-driven appointment management

### Key Components

#### Entity Layer

- **Person**: Base class for individuals in the system
- **Doctor**: Extends Person with specialization and fees
- **Patient**: Extends Person with symptoms and insurance
- **Appointment**: Links doctors and patients with scheduling
- **Bill**: Handles billing calculations with taxes and discounts

#### Service Layer

- **DoctorService**: Doctor CRUD operations and analytics
- **PatientService**: Patient management and search
- **AppointmentService**: Appointment scheduling and management

#### Utility Layer

- **DataStore**: Generic in-memory data storage
- **CSVUtil**: CSV file operations
- **Validator**: Input validation utilities
- **AIHelper**: Symptom-based specialization recommendations

### Data Flow

`User Input ? Main.java ? Service Layer ? DataStore/CSV ? Response`

## API Reference

### Core Classes

#### DoctorService

`java Doctor createDoctor(String name, int age, String phone, Specialization spec, double fee) List<Doctor> listAll() Doctor getDoctorById(String id) double averageFee() `

#### PatientService

`java Patient createPatient(String name, int age, String phone, String gender, boolean insured, List<String> symptoms) List<Patient> listAll() Patient getPatientById(String id) List<Patient> searchPatientByName(String name) `

#### AppointmentService

`java Appointment createAppointment(Doctor doctor, Patient patient, LocalDateTime dateTime) List<Appointment> listAll() void cancelAppointment(String id) Map<String, Long> appointmentsPerDoctor() `

### Enums

#### Specialization

- GENERAL, CARDIOLOGY, DERMATOLOGY, ORTHOPEDICS, NEUROLOGY, PEDIATRICS

#### AppointmentStatus

- PENDING, CONFIRMED, CANCELLED

### Constants

`java double TAX_RATE = 0.1;           // 10% tax double SENIOR_DISCOUNT = 0.05;   // 5% senior discount double CHILD_DISCOUNT = 0.05;    // 5% child discount `

## Testing

Run the test suite:
`ash java -cp bin com.airtribe.meditrack.test.TestRunner `
The test runner includes:

- Doctor creation and management tests
- Patient registration tests
- Appointment scheduling tests
- Billing calculation tests

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- Oracle JDK for Java runtime environment
- OpenJDK community for alternative implementations
- Healthcare professionals for domain insights


---

**MediBuddy** - Empowering Healthcare Management through Technology
