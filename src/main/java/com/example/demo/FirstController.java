package com.example.demo;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FirstController {
    /*
    private final StudentRepository studentRepository;

    public FirstController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping("/students")
    public Student  postStudent(
            @RequestBody Student student
    ){
        return studentRepository.save(student);
    }

    @GetMapping("/students")
    public List<Student> findAll(){
        return studentRepository.findAll();
    }

    @GetMapping("/students/{student-id}")
    public Student getStudent(
            @PathVariable("student-id") Integer studentId
    ){
        return studentRepository.findById(studentId).orElse(null);
    }
    // JPA' da custom query'ye örnek olarak bu endpoint i yapalım.
    @GetMapping("/students/search/{student-name}")
    public List<Student> findStudentsByName(
            @PathVariable("student-name") String studentName
    ){
        return studentRepository.findAllByFirstNameContaining(studentName);
    }

    @DeleteMapping ("/students/{student-id}")
    @ResponseStatus(HttpStatus.OK)
    public Student deleteById(
            @PathVariable("student-id") Integer id
    ){
        Student student = studentRepository.findById(id).orElse(null);
        studentRepository.delete(student);
        return student;
    }

    */
    //  ----------- - ------------------ --------------


    // @RequestBody ile body'den gönderilen veriyi istersek java objeye dönüştürebiliyoruz.
    //bunlara dto data transfer object deniyor
    @PostMapping("/post")
    public String post(@RequestBody String message){
        return "Received message: " + message;
    }

    @PostMapping("/post-order")
    public String post(@RequestBody Order order){
        return "Received message: " + order.toString();
    }

    @PostMapping("/post-record-order")
    public String post(@RequestBody OrderRecord order){
        return "Received message: " + order.toString();
    }
    //localhost:8080/hello/emre
    @GetMapping("/hello/{userName}")
    public String pathVar (
            @PathVariable("userName") String userName
    ){
        return "Hello from first controller" + userName;
    }
    //localhost:8080/hello?userName=emre&age=30
    @GetMapping("/hello")
    public String paramVar (
            @RequestParam("userName") String userName,
            @RequestParam("age") String age
    ){
        return "Hello from first controller" + userName + "age: " + age;
    }
}
