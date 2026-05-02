package com.example.demo.student;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    public StudentResponseDto saveStudent(
            // buraya valid koyuyoruz ki dto'da verdiğimiz constraintlere göre validasyon yapsın
           @Valid @RequestBody StudentDto dto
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
        return this.studentService.findStudentByName( studentName);
    }

    @DeleteMapping ("/students/{student-id}")
    @ResponseStatus(HttpStatus.OK)
    public StudentResponseDto deleteById(
            @PathVariable("student-id") Integer id
    ){
        return this.studentService.deleteById(id);
    }

    // ---- Exception handling ----
    // Validation hatasından doğan exception ı handle edeceğiz fakat bu best practice değil ilerde daha iyisini yazacağız.
    // StudentDto da @NotEmpty eklediğimiz için eğer firstName yada lastName verilmezse MethodArgumentNotValidException hatası fırlatılacak. Biz de bu exception'ı handle edeceğiz.
    
    // bu method bir exception handler methodu olacak, bu methodun exception handler olduğunu belirtmek için @ExceptionHandler anotasyonunu kullanacağız. bu anotasyonun içine hangi exception'ı handle edeceğimizi yazacağız. biz MethodArgumentNotValidException'ı handle edeceğiz.
    // bu exception handler single class'da alabilir bir list of exception da alabilir biz methodArgumentNotValidException'ı handle edeceğimiz için bu exception'ı alacak şekilde yazacağız.
    // burdaki amaç şu; ne zaman bu controller içinde MethodArgumentNotValidException hatası fırlatılırsa bu method çalışsın ve biz de bu methodun içinde istediğimiz şekilde bir response dönelim. mesela biz client'a bir error message dönmek isteyebiliriz. bu error message'ı da exp objesinden alabiliriz. exp objesi bize hatanın detaylarını verir.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exp
    ){
        // hashmap key value, ilk String  field name i ikincisi message name tutacak.
        var errors = new HashMap<String,String>();
        // validasyon verdiğimiz tüm fieldlara ait tüm validation hatalarını al.
        // exp.getBindingResult() bize validasyon hatalarının detaylarını verir. getAllErrors() ise bize tüm hataları verir. bu hataların her birini forEach ile dönelim ve her bir hata için field name ve message name'i alalım ve bunları errors hashmap'ine ekleyelim.
        exp.getBindingResult().getAllErrors()
                .forEach( error -> {
                    var fieldName = ((FieldError) error).getField();
                    var message = error.getDefaultMessage();
                    errors.put(fieldName,message);
                });

        // böylelikle client'a response olarak gönderdiğimiz json objesinin validastyondan geçemeyen fieldlarının karşısında hata mesajlarını görebiliriz.
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

}
