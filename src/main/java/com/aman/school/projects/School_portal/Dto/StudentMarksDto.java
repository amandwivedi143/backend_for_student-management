package com.aman.school.projects.School_portal.Dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentMarksDto {
    private Long id;
    private String name;
    private byte[] result;
}