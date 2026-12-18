package com.HospitalManagementSystem.backend.doctor;

import com.HospitalManagementSystem.backend.common.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorRepository repository;
    public DoctorController(DoctorRepository repository) { this.repository = repository; }
    @GetMapping public List<Doctor> all() { return repository.findAll(); }
    @GetMapping("/{id}") public Doctor get(@PathVariable Long id) { return find(id); }
    @PostMapping public Doctor create(@Valid @RequestBody Doctor doctor) { doctor.setName(doctor.getName().trim()); doctor.setSpecialty(doctor.getSpecialty().trim()); return repository.save(doctor); }
    @PutMapping("/{id}") public Doctor update(@PathVariable Long id, @Valid @RequestBody Doctor input) {
        Doctor doctor = find(id); doctor.setName(input.getName().trim()); doctor.setSpecialty(input.getSpecialty().trim()); doctor.setPhone(input.getPhone()); return repository.save(doctor);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { repository.delete(find(id)); }
    private Doctor find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor " + id + " not found")); }
}
