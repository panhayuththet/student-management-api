package com.sms.studentmanagement.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "date_of_birth",  nullable = false)
    private LocalDate DateOfBirth;

    @Column(name = "enrollment_date")
    private LocalDateTime enrollmentDate;

    @Column(name = "is_active")
    private boolean isActive=true;

    @PrePersist
    public void prePersist()
    {
        this.enrollmentDate = LocalDateTime.now();
    }

}
