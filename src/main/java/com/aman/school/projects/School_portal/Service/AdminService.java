package com.aman.school.projects.School_portal.Service;

import com.aman.school.projects.School_portal.Dto.AdminLoginDto;
import com.aman.school.projects.School_portal.Dto.AdminResponseDto;
import com.aman.school.projects.School_portal.Entity.Admin;
import com.aman.school.projects.School_portal.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public AdminResponseDto authenticateAdmin(AdminLoginDto loginDto) {
        Optional<Admin> adminOptional = adminRepository.findByAdminName(loginDto.getAdminName());
        
        if (adminOptional.isPresent()) {
            Admin admin = adminOptional.get();
            
            // For now, we'll do plain text comparison since the existing database might not have encoded passwords
            // In production, you should use passwordEncoder.matches(loginDto.getPassword(), admin.getPassword())
            if (admin.getPassword().equals(loginDto.getPassword()) && admin.isActive()) {
                return new AdminResponseDto(
                    "Login successful", 
                    true, 
                    admin.getAdminName(), 
                    admin.getRole()
                );
            }
        }
        
        return new AdminResponseDto("Invalid credentials", false, null, null);
    }

    public Admin getAdminByUsername(String adminName) {
        return adminRepository.findByAdminName(adminName).orElse(null);
    }

    public boolean isAdminExists(String adminName) {
        return adminRepository.existsByAdminName(adminName);
    }
}
