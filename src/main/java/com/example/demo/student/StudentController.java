package com.example.demo.student;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    public StudentResponseDto saveStudent(
            @RequestBody StudentDto dto
    ){
        return this.studentService.saveStudent(dto);
    }

    @GetMapping("/students")
    public List<StudentResponseDto> findAll(){
        return this.studentService.findAllStudents();
    }

    @GetMapping("/students/{student-id}")
    public StudentResponseDto getStudent(
            @PathVariable("student-id") Integer studentId
    ){
        return this.studentService.findStudentById(studentId);
    }
    // JPA' da custom query'ye örnek olarak bu endpoint i yapalım.
    @GetMapping("/students/search/{student-name}")
    public List<StudentResponseDto> findStudentsByName(
            @PathVariable("student-name") String studentName
    ){
        return this.studentService.findStudentByName(studentName);
    }

    @DeleteMapping ("/students/{student-id}")
    @ResponseStatus(HttpStatus.OK)
    public StudentResponseDto deleteById(
            @PathVariable("student-id") Integer id
    ){
        return this.studentService.deleteById(id);
    }

}
