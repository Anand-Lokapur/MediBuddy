package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.Validator;

public class Person extends MedicalEntity implements Searchable {
    private String name;
    private int age;
    private String phone;

    public Person(String id, String name, int age, String phone) {
        super(id);
        setName(name);
        setAge(age);
        setPhone(phone);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        Validator.requireNonBlank(name, "Name");
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        Validator.requireInRange(age, 0, 120, "Age");
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        Validator.requireNonBlank(phone, "Phone");
        this.phone = phone;
    }

    @Override
    public Bill generateBill(Appointment appointment) {
        return new Bill(appointment.getId(), 0.0);
    }

    @Override
    public String toString() {
        return "Person{id='" + id + "', name='" + name + "', age=" + age + ", phone='" + phone + "'}";
    }

    @Override
    public boolean matches(String query) {
        return matchesIgnoreCase(id, query) || matchesIgnoreCase(name, query) || matchesIgnoreCase(phone, query);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Person person = (Person) obj;
        return id != null && id.equals(person.id);
    }

    @Override
    public int hashCode() {
        return id == null ? 0 : id.hashCode();
    }
}
