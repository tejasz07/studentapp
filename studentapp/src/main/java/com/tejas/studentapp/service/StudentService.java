package com.tejas.studentapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejas.studentapp.dto.StudentDTO;
import com.tejas.studentapp.entity.Student;
import com.tejas.studentapp.exception.ResourceNotFoundException;
import com.tejas.studentapp.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student addStudent(StudentDTO dto) {

        Student s = new Student();
        s.setName(dto.getName());
        s.setCourse(dto.getCourse());
        return repo.save(s);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public StudentDTO getStudentById(int id) {

        Student s = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Not found"));

        StudentDTO dto = new StudentDTO();
        dto.setName(s.getName());
        dto.setCourse(s.getCourse());

        return dto; // ✅ correct
    }

    public String deleteStudent(int id) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        repo.delete(s);
        return "Student deleted successfully";
    }

}
