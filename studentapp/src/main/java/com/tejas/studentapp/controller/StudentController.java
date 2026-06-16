package com.tejas.studentapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tejas.studentapp.dto.StudentDTO;
import com.tejas.studentapp.entity.Student;
import com.tejas.studentapp.service.StudentService;
import com.tejas.studentapp.util.ApiResponse;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public Student addStudent(@RequestBody StudentDTO dto) {
        return service.addStudent(dto);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
public ApiResponse<StudentDTO> getStudent(@PathVariable int id) {
    StudentDTO dto = service.getStudentById(id);
    return new ApiResponse<>(true, "Student fetched", dto);
}

}
