package com.sms.studentmanagement.controller;

import com.sms.studentmanagement.dto.EnrollmentDTO;
import com.sms.studentmanagement.dto.EnrollmentRequestDTO;
import com.sms.studentmanagement.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    // GET ALL ENROLLMENTS
    @GetMapping
    public ResponseEntity<List<EnrollmentDTO>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }

    // GET ENROLLMENTS BY STUDENT
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<EnrollmentDTO>> getByStudent(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                enrollmentService.getEnrollmentsByStudent(studentId));
    }

    // ENROLL STUDENT INTO COURSE
    @PostMapping
    public ResponseEntity<EnrollmentDTO> enrollStudent(
            @RequestBody EnrollmentRequestDTO request) {
        EnrollmentDTO created = enrollmentService.enrollStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // UPDATE ENROLLMENT (grade / status)
    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentDTO> updateEnrollment(
            @PathVariable Long id,
            @RequestBody EnrollmentDTO request) {
        return ResponseEntity.ok(
                enrollmentService.updateEnrollment(id, request));
    }

    // DELETE ENROLLMENT
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return ResponseEntity.noContent().build();
    }
}