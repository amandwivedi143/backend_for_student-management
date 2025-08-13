package com.aman.school.projects.School_portal.Controller;

import com.aman.school.projects.School_portal.Dto.StudentAttendanceDto;
import com.aman.school.projects.School_portal.Dto.StudentDto;
import com.aman.school.projects.School_portal.Dto.StudentFeesDto;
import com.aman.school.projects.School_portal.Dto.StudentMarksDto;
import com.aman.school.projects.School_portal.Entity.Student;
import com.aman.school.projects.School_portal.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public Student addStudent(@RequestBody StudentDto studentDto) {
        return studentService.saveStudent(studentDto);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody StudentDto loginDto, HttpServletRequest request) {
        Optional<Student> studentOpt = studentService.findByEmail(loginDto.getEmail());
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            if (student.getPassword().equals(loginDto.getPassword())) {
                java.util.List<org.springframework.security.core.GrantedAuthority> authorities = java.util.List.of(
                    new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + (student.getRole() != null ? student.getRole() : "STUDENT"))
                );
                org.springframework.security.authentication.UsernamePasswordAuthenticationToken authentication =
                    new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                        student.getEmail(), null, authorities
                    );
                org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(authentication);
                request.getSession(true);
                return ResponseEntity.ok(student);
            }
        }
        return ResponseEntity.badRequest().body("Invalid credentials");
    }

    @GetMapping("/allStudents")
    public List<Student> getAllStudents() {
        return studentService.showAll();
    }

    @GetMapping("/allStudents/{id}")
    public Optional<Student> getUserbyid(@PathVariable Long id) {
        return studentService.showById(id);
    }

    @GetMapping("/marks")
    public List<StudentMarksDto> getMarks() {
        return studentService.showmarks();
    }

    @GetMapping("/marks/{id}")
    public Optional<StudentMarksDto> getMarksbyid(@PathVariable long id) {
        return studentService.showmarksbyid(id);
    }

    @GetMapping("/attendance")
    public List<StudentAttendanceDto> getAttendance() {
        return studentService.showAllAttendance();
    }

    @GetMapping("/attendance/{id}")
    public Optional<StudentAttendanceDto> getAttendancebyid(@PathVariable Long id) {
        return studentService.showAttendancebyid(id);
    }
@PreAuthorize("hasRole('admin')")
    @GetMapping("/fees")
    public List<StudentFeesDto> getfees() {
        return studentService.showAllFees();
    }

    @GetMapping("/fees/{id}")
    public Optional<StudentFeesDto> getfeesbyid(@PathVariable Long id) {
        return studentService.showFeesById(id);
    }

    @PutMapping("/attendance")
    public Student updateAttendance(@RequestBody StudentAttendanceDto dto) {
        return studentService.updateAttendance(dto);
    }

    @PutMapping("/fees")
    public Student updateFees(@RequestBody StudentFeesDto dto) {
        return studentService.updateFees(dto);
    }

    @PutMapping("/marks")
    public Student updateMarks(@RequestBody StudentMarksDto dto) {
        return studentService.updateMarks(dto);
    }
}