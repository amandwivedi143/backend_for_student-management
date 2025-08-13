package com.aman.school.projects.School_portal.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminResponseDto {
    private String message;
    private boolean success;
    private String adminName;
    private String role;
}
