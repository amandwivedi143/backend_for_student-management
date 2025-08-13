package com.aman.school.projects.School_portal.Mapper;

import com.aman.school.projects.School_portal.Dto.StudentAttendanceDto;
import com.aman.school.projects.School_portal.Dto.StudentDto;
import com.aman.school.projects.School_portal.Dto.StudentFeesDto;
import com.aman.school.projects.School_portal.Dto.StudentMarksDto;
import com.aman.school.projects.School_portal.Entity.Student;
import org.modelmapper.ModelMapper;

public class StudentMapper {
    private static final ModelMapper studentmap = new ModelMapper();

    static {
        studentmap.getConfiguration().setSkipNullEnabled(true);
    }

    public static Student toEntity(StudentDto dto) {
        return studentmap.map(dto, Student.class);
    }

    public static StudentDto toDTO(Student entity) {
        return studentmap.map(entity, StudentDto.class);
    }

    public static Student toEntity(StudentMarksDto dto) {
        return studentmap.map(dto, Student.class);
    }

    public static Student toEntity(StudentAttendanceDto dto) {
        return studentmap.map(dto, Student.class);
    }

    public static Student toEntity(StudentFeesDto dto) {
        return studentmap.map(dto, Student.class);
    }
}