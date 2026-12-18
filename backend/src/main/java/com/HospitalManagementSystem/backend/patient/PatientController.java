package com.HospitalManagementSystem.backend.patient;

import com.HospitalManagementSystem.backend.common.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientRepository repository;
    public PatientController(PatientRepository repository) { this.repository = repository; }
    @GetMapping public List<Patient> all() { return repository.findAll(); }
    @GetMapping("/{id}") public Patient get(@PathVariable Long id) { return find(id); }
    @PostMapping public Patient create(@Valid @RequestBody Patient patient) { patient.setName(patient.getName().trim()); return repository.save(patient); }
    @PutMapping("/{id}") public Patient update(@PathVariable Long id, @Valid @RequestBody Patient input) {
        Patient patient = find(id); patient.setName(input.getName().trim()); patient.setDateOfBirth(input.getDateOfBirth()); patient.setPhone(input.getPhone()); patient.setEmail(input.getEmail());
        return repository.save(patient);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { repository.delete(find(id)); }
    private Patient find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient " + id + " not found")); }
}
