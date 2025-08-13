package com.aman.school.projects.School_portal.Controller;

import com.aman.school.projects.School_portal.Dto.AdminLoginDto;
import com.aman.school.projects.School_portal.Dto.AdminResponseDto;
import com.aman.school.projects.School_portal.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public ResponseEntity<AdminResponseDto> login(@RequestBody AdminLoginDto loginDto, HttpServletRequest request) {
        AdminResponseDto response = adminService.authenticateAdmin(loginDto);
        
        if (response.isSuccess()) {
            java.util.List<org.springframework.security.core.GrantedAuthority> authorities = java.util.List.of(
                new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + response.getRole())
            );
            org.springframework.security.authentication.UsernamePasswordAuthenticationToken authentication =
                new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                    response.getAdminName(), null, authorities
                );
            org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(authentication);
            // Ensure session is created so the context is persisted
            request.getSession(true);
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/check/{adminName}")
    public ResponseEntity<Boolean> checkAdminExists(@PathVariable String adminName) {
        boolean exists = adminService.isAdminExists(adminName);
        return ResponseEntity.ok(exists);
    }
}
