package com.example.demo.student;


import com.example.demo.school.School;
import org.springframework.stereotype.Service;

@Service
public class StudentMapper {

    // ----- MAPPER KULLANARAK DTO'YA DÖNÜŞTÜRME -----
    // DTO: Data Transfer Object, entity'lerimizi client'a dönerken kullanacağımız bir yapıdır. Entity'lerimiz genellikle veritabanı ile birebir ilişkili
    public Student toStudent(StudentDto dto){
        //dto nun null check'ini yapalım
        if(dto == null){
           throw new NullPointerException(" ");
        }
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
    // methodlarımızı artık public'e çevirelim çünkü bunları service katmanında kullanacağız. Mapper'larımızı ayrı bir class'ta tutmak genellikle best practice olarak kabul edilir çünkü bu sayede kodumuz daha modular ve okunabilir olur. Ayrıca mapper'larımızı ayrı bir class'ta tutarak test yazmak da daha kolay olur. Mapper'larımızı ayrı bir class'ta tutarken genellikle @Component veya @Service anotasyonunu kullanırız. Bu sayede Spring tarafından yönetilen bir bean haline gelirler ve diğer class'larda dependency injection ile kullanabiliriz.
    public StudentResponseDto toStudentResponseDto(Student student){
        return new StudentResponseDto(
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }
}
