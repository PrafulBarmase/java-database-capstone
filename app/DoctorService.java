package com.project.back_end.services;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.project.back_end.models.Doctor;

@Service
public class DoctorService {

    private final List<Doctor> doctors = new CopyOnWriteArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Doctor> getAllDoctors() {
        return List.copyOf(doctors);
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return doctors.stream()
                .filter(doctor -> id != null && id.equals(doctor.getId()))
                .findFirst();
    }

    public List<Doctor> findBySpecialtyAndTime(String specialty, String time) {
        return doctors.stream()
                .filter(doctor -> specialty == null || specialty.isBlank()
                        || (doctor.getSpecialty() != null && doctor.getSpecialty().equalsIgnoreCase(specialty)))
                .filter(doctor -> time == null || time.isBlank()
                        || (doctor.getAvailableTimes() != null && doctor.getAvailableTimes().contains(time)))
                .toList();
    }

    public Doctor saveDoctor(Doctor doctor) {
        if (doctor.getId() == null) {
            doctor.setId(idGenerator.getAndIncrement());
        }
        doctors.removeIf(existing -> existing.getId() != null && existing.getId().equals(doctor.getId()));
        doctors.add(doctor);
        return doctor;
    }

    public Optional<Doctor> updateDoctor(Long id, Doctor updated) {
        return getDoctorById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setSpecialty(updated.getSpecialty());
            existing.setEmail(updated.getEmail());
            existing.setAvailableTimes(updated.getAvailableTimes());
            return existing;
        });
    }

    public boolean deleteDoctor(Long id) {
        return doctors.removeIf(doctor -> id != null && id.equals(doctor.getId()));
    }
}
