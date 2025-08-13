package com.aman.school.projects.School_portal.Service;

import com.aman.school.projects.School_portal.Dto.StudentAttendanceDto;
import com.aman.school.projects.School_portal.Dto.StudentDto;
import com.aman.school.projects.School_portal.Dto.StudentFeesDto;
import com.aman.school.projects.School_portal.Dto.StudentMarksDto;
import com.aman.school.projects.School_portal.Entity.Student;
import com.aman.school.projects.School_portal.Exception.UserNotFoundException;
import com.aman.school.projects.School_portal.Mapper.StudentMapper;
import com.aman.school.projects.School_portal.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentrepo;

    public Student saveStudent(StudentDto studentDto) {
        Student student = StudentMapper.toEntity(studentDto);
        return studentrepo.save(student);
    }

    public List<Student> showAll() {
        return studentrepo.findAll();
    }

    public Optional<Student> showById(Long id) {
        return studentrepo.findById(id);
    }

    public List<StudentMarksDto> showmarks() {
        return studentrepo.findmarks();
    }

    public Optional<StudentMarksDto> showmarksbyid(long id) {
        return studentrepo.findmarksbyid(id);
    }

    public List<StudentAttendanceDto> showAllAttendance() {
        return studentrepo.findAllNameAttendance();
    }

    public Optional<StudentAttendanceDto> showAttendancebyid(Long id) {
        return studentrepo.findAttendanceById(id);
    }

    public List<StudentFeesDto> showAllFees() {
        return studentrepo.findAllNameFees();
    }

    public Optional<StudentFeesDto> showFeesById(Long id) {
        return studentrepo.findfeesbyid(id);
    }

    public Student updateAttendance(StudentAttendanceDto dto) {
        Student student = studentrepo.findById(dto.getId())
                .orElseThrow(() -> new UserNotFoundException(dto.getId()));
        student.setAttendance(dto.getAttendance());
        return studentrepo.save(student);
    }

    public Student updateFees(StudentFeesDto dto) {
        Student student = studentrepo.findById(dto.getId())
                .orElseThrow(() -> new UserNotFoundException(dto.getId()));
        student.setFeeStatus(dto.isFeeStatus());
        return studentrepo.save(student);
    }

    public Student updateMarks(StudentMarksDto dto) {
        Student student = studentrepo.findById(dto.getId())
                .orElseThrow(() -> new UserNotFoundException(dto.getId()));
        student.setResult(dto.getResult());
        return studentrepo.save(student);
    }

    public Optional<Student> findByEmail(String email) {
        return studentrepo.findByEmail(email);
    }
}
 