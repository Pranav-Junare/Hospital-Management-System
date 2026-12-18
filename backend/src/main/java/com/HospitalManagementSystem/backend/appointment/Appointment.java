package com.HospitalManagementSystem.backend.appointment;

import com.HospitalManagementSystem.backend.doctor.Doctor;
import com.HospitalManagementSystem.backend.patient.Patient;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) private Patient patient;
    @ManyToOne(optional = false) private Doctor doctor;
    @NotNull private LocalDateTime appointmentTime;
    private String reason;

    protected Appointment() {}
    public Appointment(Patient patient, Doctor doctor, LocalDateTime appointmentTime, String reason) {
        this.patient = patient; this.doctor = doctor; this.appointmentTime = appointmentTime; this.reason = reason;
    }
    public Long getId() { return id; }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public LocalDateTime getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(LocalDateTime appointmentTime) { this.appointmentTime = appointmentTime; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
