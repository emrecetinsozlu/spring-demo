package com.example.demo.student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

class StudentServiceTest {

    //hangi service i test etmek istiyorsak onu tanımlıyoruz
    // inject mocks, bu instance ı init ederken sayfadaki @mock ile işaretlii bağımlılıkları da inject eder. yani studentservice i oluştururken studentrepository ve studentmapper ı da inject eder.
    @InjectMocks
    private StudentService studentService;
    // test etmek istediğimiz service'in bağımlılıkları/dependency'leri var mı onu kontrol et
    // studentrepository ve studentmapper bağımlıklarımız var. bu bağımlılıkları mock'lamak için Mockito kütüphanesini kullanabiliriz. Mockito bize bağımlılıkları mock'lamak için kolay bir yol sağlar. Mockito ile bağımlılıkları mock'lamak için @Mock annotationunu kullanabiliriz. @Mock annotationunu kullanarak bağımlılıkları mock'layabiliriz. @InjectMocks annotationunu kullanarak test etmek istediğimiz service'i oluşturabiliriz. @InjectMocks annotationu, test etmek istediğimiz service'i oluştururken bağımlılıklarını da inject eder. bu şekilde test etmek istediğimiz service'i oluştururken bağımlılıklarını da mock'lamış oluruz.
    // onları da declare edelim
    // Mockito kütüphanesini kullanarak bağımlılıkları mock'lamak için @Mock annotationunu kullanabiliriz. @Mock annotationunu kullanarak bağımlılıkları mock'layabiliriz. @InjectMocks annotationunu kullanarak test etmek istediğimiz service'i oluşturabiliriz. @InjectMocks annotationu, test etmek istediğimiz service'i oluştururken bağımlılıklarını da inject eder. bu şekilde test etmek istediğimiz service'i oluştururken bağımlılıklarını da mock'lamış oluruz.
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private StudentMapper studentMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    public void shouldSaveStudent() {
        // test etmek istediğimiz methodu çağırarak onun sonucunu beklediğimiz sonuçla karşılaştırıyoruz. eğer beklediğimiz sonuçla gerçek sonuç aynı ise testimiz başarılı olmuş oluyor. eğer beklediğimiz sonuçla gerçek sonuç farklı ise testimiz başarısız olmuş oluyor.
        StudentDto dto = new StudentDto(
                "John",
                "Doe",
                "doe@gmail.com",
                1);
        Student student = new Student(
                1,
                "John",
                "Doe",
                "doe@gmail.com",
                20);

        Student savedStudent = new Student(
                1,
                "John",
                "Doe",
                "doe@gmail.com",
                20);

        // burda repo ve mapper ı mock'ladığımz için içindeki methodları da mocklamamız gerek. hepsini olmasa da savestudent kısmındakileri.
         //Mock calls /Method mocking
        //çünkü studentservice imızı isolation modda test ediyoruz yani studentrepository ve student mapper'a bağımlı olmamalı onları mocklamış ve dönüşlerini belirlemiş olmalıyız.
        // studentservice class ına bakarsan repo ve studentmapper ın ayrı ayrı student döndüğünü görürsün.
        Mockito.when(studentMapper.toStudent(dto)).thenReturn(student);
        Mockito.when(studentRepository.save(student)).thenReturn(savedStudent);
        Mockito.when(studentMapper.toStudentResponseDto(savedStudent)).thenReturn(new StudentResponseDto(
                "John",
                "Doe",
                "doe@gmail.com"
        ));

        StudentResponseDto studentResponseDto = studentService.saveStudent(dto);
        assertEquals(studentResponseDto.firstName(), dto.firstName());
        assertEquals(studentResponseDto.lastName(), dto.lastName());
        assertEquals(studentResponseDto.email(), dto.email());

        //mockito bize bir service içerisindeki bir methodu test ederken içindeki methodların kaç kere çağrıldığını da kontrol etme imkanı sağlar. Mockito ile bir methodun kaç kere çağrıldığını kontrol etmek için verify methodunu kullanabiliriz. verify methodu ile bir methodun kaç kere çağrıldığını kontrol edebiliriz. verify methodu ile bir methodun kaç kere çağrıldığını kontrol etmek için times methodunu kullanabiliriz. times methodu ile bir methodun kaç kere çağrıldığını kontrol edebiliriz. times methodu ile bir methodun kaç kere çağrıldığını kontrol etmek için atLeastOnce methodunu kullanabiliriz. atLeastOnce methodu ile bir methodun en az bir kere çağrıldığını kontrol edebiliriz.
        //yada methodun çalışma süresini de kontorl edebiliriz timeout ile
        Mockito.verify(studentMapper, Mockito.times(1)).toStudent(dto);
        Mockito.verify(studentRepository, Mockito.times(1)).save(student);
        Mockito.verify(studentMapper, Mockito.times(1)).toStudentResponseDto(savedStudent);
    }



    @Test
    public void shouldFindAllStudents() {
        // test etmek istediğimiz methodu çağırarak onun sonucunu beklediğimiz sonuçla karşılaştırıyoruz. eğer beklediğimiz sonuçla gerçek sonuç aynı ise testimiz başarılı olmuş oluyor. eğer beklediğimiz sonuçla gerçek sonuç farklı ise testimiz başarısız olmuş oluyor.

        // test etmek istediğimiz service methodu içindeki call'ları mock'lamamız gerek çünkü isolation modda test ediyoruz yani studentrepository ve student mapper'a bağımlı olmamalı onları mocklamış ve dönüşlerini belirlemiş olmalıyız.
        List<Student> students = new ArrayList<>();
        students.add(new Student(
                1,
                "John",
                "Doe",
                "doe@gmail.com",
                20));
        Mockito.when(studentRepository.findAll()).thenReturn(students);
        Mockito.when(studentMapper.toStudentResponseDto(any(Student.class))).thenReturn(new StudentResponseDto(
                "John",
                "Doe",
                "doe@gmail.com"
                 ));

        //when:
        List<StudentResponseDto> studentResponseDtos = studentService.findAllStudents();
        assertEquals(studentResponseDtos.size(), students.size());
    }

}