package com.aman.school.projects.School_portal.Repository;

import com.aman.school.projects.School_portal.Dto.StudentAttendanceDto;
import com.aman.school.projects.School_portal.Dto.StudentFeesDto;
import com.aman.school.projects.School_portal.Dto.StudentMarksDto;
import com.aman.school.projects.School_portal.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT new com.aman.school.projects.School_portal.Dto.StudentAttendanceDto(s.id, s.name, s.attendance) FROM Student s")
    List<StudentAttendanceDto> findAllNameAttendance();

    @Query("SELECT new com.aman.school.projects.School_portal.Dto.StudentAttendanceDto(s.id, s.name, s.attendance) FROM Student s WHERE s.id = :id")
    Optional<StudentAttendanceDto> findAttendanceById(@Param("id") Long id);

    @Query("SELECT new com.aman.school.projects.School_portal.Dto.StudentFeesDto(s.id, s.name, s.feeStatus) FROM Student s")
    List<StudentFeesDto> findAllNameFees();

    @Query("SELECT new com.aman.school.projects.School_portal.Dto.StudentMarksDto(s.id, s.name, s.result) FROM Student s")
    List<StudentMarksDto> findmarks();

    @Query("SELECT new com.aman.school.projects.School_portal.Dto.StudentMarksDto(s.id, s.name, s.result) FROM Student s WHERE s.id = :id")
    Optional<StudentMarksDto> findmarksbyid(@Param("id") Long id);

    @Query("SELECT new com.aman.school.projects.School_portal.Dto.StudentFeesDto(s.id, s.name, s.feeStatus) FROM Student s WHERE s.id = :id")
    Optional<StudentFeesDto> findfeesbyid(@Param("id") Long id);

    Optional<Student> findByEmail(String email);
}