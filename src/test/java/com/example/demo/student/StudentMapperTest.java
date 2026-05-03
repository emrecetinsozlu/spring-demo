package com.example.demo.student;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentMapperTest {

    // test etmek istediğimiz service i declare edelim.
    private StudentMapper mapper;

    // yukardaki service i test methodundan önce initialize edelim. bunun için @BeforeEach annotationunu kullanarak bir setup methodu oluşturabiliriz.


    @BeforeEach
    void setUp() {
        mapper = new StudentMapper();
    }

    //StudentMapper sınıfımız içindeki toStudent methodumuzu test edebilmek için öncelikte studentdto oluşturmamız gerek.
    @Test
    public void shouldMapStudentDtoToStudent(){
        StudentDto dto = new StudentDto(
                "John",
                "Doe",
                "doe@gmail.com",
                99
        );
        Student student = mapper.toStudent(dto);
        // şimdi student objemizin fieldlarının dto objemizin fieldlarıyla aynı olup olmadığını kontrol edelim.
        Assertions.assertEquals(dto.firstName(), student.getFirstName());
        assertEquals(dto.lastName(), student.getLastName());
        assertEquals(dto.email(), student.getEmail());
        assertNotNull(student.getSchool());
        assertEquals(dto.schoolId(), student.getSchool().getId());
    }

    // exception durumlarını da test'e ekleyebiliriz.
    @Test
    public void should_map_studentdto_to_student_when_studentdto_null(){
        Student student = mapper.toStudent(null);
        assertEquals("", student.getFirstName());
        assertEquals("", student.getLastName());
        // bu şekilde test ettiğimde StudentMapper sınıfımızda studentdto null olması için bir kontrol yapmadık o yüzden hata verdi
    }
    @Test
    public void should_throw_null_pointer_exception_when_studentdto_null(){
        var message = assertThrows(NullPointerException.class, () -> mapper.toStudent(null)).getMessage();
        //assertThrows(NullPointerException.class, () -> mapper.toStudent(null));
        assertEquals(message, "the student dto should not be null ");
   }



    @Test
    public void shouldMapStudentToStudentResponseDto() {
        Student student = new Student(
                1,
                "John",
                "Doe",
                "doe@gmail.com",
                99);
        StudentResponseDto responseDto = mapper.toStudentResponseDto(student);
        assertEquals(student.getFirstName(), responseDto.firstName());
        assertEquals(student.getLastName(), responseDto.lastName());
        assertEquals(student.getEmail(), responseDto.email());

    }
}