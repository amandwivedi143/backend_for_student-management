package com.aman.school.projects.School_portal.Dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private String name;
    private String email;
    private String password;
    private long contactNumber;
    private String address;
    private String gender;
    private LocalDate dob;
    private String fatherName;
    private String role;
}