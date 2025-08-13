package com.aman.school.projects.School_portal.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "student_details")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id" , nullable = false)
    private Long id;

    @Column(name = "student_name", nullable = false)
    private String name;

    @Column(name = "student_email", nullable = false, unique = true)
    private String email;

    @Column(name = "student_password")
    private String password;

    @Column(name = "student_result", columnDefinition = "LONGBLOB")
    private byte[] result;

    @Column(name = "student_fee")
    private boolean feeStatus;

    @Column(name = "student_attendance")
    private float attendance;

    @Column(name = "student_timetable", columnDefinition = "LONGBLOB")
    private byte[] timeTable;

    @Column(name = "contact_number")
    private long contactNumber;

    @Column(name = "address")
    private String address;

    @Column(name = "gender")
    private String gender;

    @Column(name = "father_name")
    private String fatherName;

    @Column(name = "date_of_birth")
    private LocalDate dob;

    @Column(name = "role", nullable = false)
    private String role = "STUDENT";
}