package com.HospitalManagementSystem.backend.appointment;

import com.HospitalManagementSystem.backend.common.ResourceNotFoundException;
import com.HospitalManagementSystem.backend.doctor.DoctorRepository;
import com.HospitalManagementSystem.backend.patient.PatientRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    public record AppointmentRequest(@NotNull Long patientId, @NotNull Long doctorId, @NotNull LocalDateTime appointmentTime, String reason) {}
    private final AppointmentRepository appointments;
    private final PatientRepository patients;
    private final DoctorRepository doctors;
    public AppointmentController(AppointmentRepository appointments, PatientRepository patients, DoctorRepository doctors) {
        this.appointments = appointments; this.patients = patients; this.doctors = doctors;
    }
    @GetMapping public List<Appointment> all() { return appointments.findAll(); }
    @GetMapping("/{id}") public Appointment get(@PathVariable Long id) { return find(id); }
    @PostMapping public Appointment create(@Valid @RequestBody AppointmentRequest request) { return appointments.save(toAppointment(new Appointment(), request)); }
    @PutMapping("/{id}") public Appointment update(@PathVariable Long id, @Valid @RequestBody AppointmentRequest request) { return appointments.save(toAppointment(find(id), request)); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { appointments.delete(find(id)); }
    private Appointment toAppointment(Appointment appointment, AppointmentRequest request) {
        appointment.setPatient(patients.findById(request.patientId()).orElseThrow(() -> new ResourceNotFoundException("Patient " + request.patientId() + " not found")));
        appointment.setDoctor(doctors.findById(request.doctorId()).orElseThrow(() -> new ResourceNotFoundException("Doctor " + request.doctorId() + " not found")));
        appointment.setAppointmentTime(request.appointmentTime()); appointment.setReason(request.reason()); return appointment;
    }
    private Appointment find(Long id) { return appointments.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment " + id + " not found")); }
}
