package com.project.back_end.controllers;

import com.project.back_end.models.Prescription;
import com.project.back_end.services.PrescriptionService;
import com.project.back_end.services.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("${api.path}" + "prescription")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;
    private final Service service;

    @Autowired
    public PrescriptionController(PrescriptionService prescriptionService, Service service) {
        this.prescriptionService = prescriptionService;
        this.service = service;
    }

    @PostMapping("/{token}")
    public ResponseEntity<Map<String, String>> savePrescription(
            @PathVariable String token,
            @RequestBody Prescription prescription) {
        ResponseEntity<Map<String, String>> auth = service.validateToken(token, "doctor");
        if (!auth.getStatusCode().is2xxSuccessful()) {
            Map<String, String> err = new HashMap<>();
            err.put("message", "Unauthorized access");
            return new ResponseEntity<>(err, HttpStatus.UNAUTHORIZED);
        }
        return prescriptionService.savePrescription(prescription);
    }

    @GetMapping("/{appointmentId}/{token}")
    public ResponseEntity<Map<String, Object>> getPrescription(
            @PathVariable Long appointmentId,
            @PathVariable String token) {
        ResponseEntity<Map<String, String>> auth = service.validateToken(token, "doctor");
        if (!auth.getStatusCode().is2xxSuccessful()) {
            Map<String, Object> err = new HashMap<>();
            err.put("message", "Unauthorized access");
            return new ResponseEntity<>(err, HttpStatus.UNAUTHORIZED);
        }
        return prescriptionService.getPrescription(appointmentId);
    }
}
