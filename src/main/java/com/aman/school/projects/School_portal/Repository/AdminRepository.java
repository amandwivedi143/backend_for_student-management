package com.aman.school.projects.School_portal.Repository;

import com.aman.school.projects.School_portal.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    
    Optional<Admin> findByAdminName(String adminName);
    
    Optional<Admin> findByAdminNameAndPassword(String adminName, String password);
    
    boolean existsByAdminName(String adminName);
}
