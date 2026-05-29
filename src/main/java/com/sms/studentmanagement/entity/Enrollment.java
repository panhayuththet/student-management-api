package com.sms.studentmanagement.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "enrollments")
@Data
@AllArgsConstructor
@NoArgsConstructor


public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "student_id" , nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "coures_id", nullable = false)
    private Course course;

    @Column(name = "enrolled_at")
    private LocalDateTime enrollAt;

    @Column(name = "grade", length = 5)
    private String grade;

    @Column(name = "status", length = 20)
    private String status= "ACTIVE";

    @PrePersist
    public void prePersist()
    {
        this.enrollAt = LocalDateTime.now();
    }



}
