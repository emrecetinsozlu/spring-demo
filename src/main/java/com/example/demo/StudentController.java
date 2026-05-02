package com.example.demo;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentRepository studentRepository;
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping("/students")
    public StudentResponseDto    postStudent(
            @RequestBody StudentDto dto
    ){
        // artık clienttan sadece dto olarak (entity mizin sadece belli field'larını içeren) bir request body bekliyoruz.
        var student = toStudent(dto);
        // tip dönüşümü yapıp data persist etmeye uygun hale getirdik. mapper methodumuzu controller içinde tanımladık fakat bu best practice değil.
        // bu arada var kullanımı java 10 ile gelen bir özellikti. Java 10'dan itibaren local variable'larda tip belirtmek yerine var kullanarak derleyicinin tip çıkarımı yapmasını sağlayabiliyoruz. Bu kodun okunabilirliğini artırabilir, ancak aşırı kullanımı kodun anlaşılmasını zorlaştırabilir. Bu yüzden var kullanırken dikkatli olmakta fayda var.
        //var = compiler type inference sağlıyor yani sağ tarafın tipine bakarak soldaki değişkenin tipini belirliyor. Bizim örneğimizde toStudent(dto) methodu Student döndürüyor, bu yüzden var student ifadesi Student student ile aynı anlama geliyor.

        var savedStudent = studentRepository.save(student);
        return toStudentResponseDto(savedStudent);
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


    // ----- MAPPER KULLANARAK DTO'YA DÖNÜŞTÜRME -----
    // DTO: Data Transfer Object, entity'lerimizi client'a dönerken kullanacağımız bir yapıdır. Entity'lerimiz genellikle veritabanı ile birebir ilişkili
    private Student toStudent(StudentDto dto){
        Student student = new Student();
        student.setFirstName(dto.firstName());
        student.setLastName(dto.lastName());
        student.setEmail(dto.email());
        School school = new School();
        school.setId(dto.schoolId());
        student.setSchool(school);
        return student;
    }

    // ----- MAPPER METHOD BU KEZ RESPONSE DTO'YA DÖNÜŞTÜRME -----
    private StudentResponseDto toStudentResponseDto(Student student){
        return new StudentResponseDto(
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }
}
