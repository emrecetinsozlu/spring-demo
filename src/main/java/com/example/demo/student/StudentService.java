package com.example.demo.student;

import org.springframework.stereotype.Service;

import java.util.List;


// business logic'imizin olduğu katman service katmanıdır. Service katmanında genellikle repository'lerimizi kullanarak db işlemlerimizi yaparız. Ayrıca service katmanında mapper'larımızı kullanarak entity'lerimizi dto'lara dönüştürürüz. Service katmanında genellikle transaction yönetimi de yapılır. Transaction yönetimi sayesinde bir işlem sırasında bir hata oluşursa tüm işlemi geri alabiliriz. Service katmanında genellikle @Transactional anotasyonu kullanılır. Bu anotasyon sayesinde method seviyesinde transaction yönetimi yapabiliriz. Eğer methodumuzda bir hata oluşursa tüm işlemi geri alırız. Eğer methodumuzda bir hata oluşmazsa işlemi commit ederiz.
// oyzüden bu zaman kadar controller'da yazdığımız mapper methodlarımız ve repository işlemlerimizi bu katmana taşıyoruz.
@Service
public class StudentService {

    private final StudentMapper studentMapper;
    private final StudentRepository studentRepository;

    public StudentService(StudentMapper studentMapper, StudentRepository studentRepository) {
        this.studentMapper = studentMapper;
        this.studentRepository = studentRepository;
    }

        public StudentResponseDto saveStudent(StudentDto dto){
            // artık clienttan sadece dto olarak (entity mizin sadece belli field'larını içeren) bir request body bekliyoruz.

            var student = studentMapper.toStudent(dto);
            // tip dönüşümü yapıp data persist etmeye uygun hale getirdik. mapper methodumuzu controller içinde tanımladık fakat bu best practice değil.
            // bu arada var kullanımı java 10 ile gelen bir özellikti. Java 10'dan itibaren local variable'larda tip belirtmek yerine var kullanarak derleyicinin tip çıkarımı yapmasını sağlayabiliyoruz. Bu kodun okunabilirliğini artırabilir, ancak aşırı kullanımı kodun anlaşılmasını zorlaştırabilir. Bu yüzden var kullanırken dikkatli olmakta fayda var.
            //var = compiler type inference sağlıyor yani sağ tarafın tipine bakarak soldaki değişkenin tipini belirliyor. Bizim örneğimizde toStudent(dto) methodu Student döndürüyor, bu yüzden var student ifadesi Student student ile aynı anlama geliyor.
            var savedStudent = studentRepository.save(student);
            return studentMapper.toStudentResponseDto(savedStudent);
        }
        public List<StudentResponseDto> findAllStudents(){
            return studentRepository.findAll()
                    .stream()
                    .map(studentMapper::toStudentResponseDto)
                    .toList();
        }
        public StudentResponseDto findStudentById(Integer id){
            var student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
            return studentMapper.toStudentResponseDto(student);
        }

        public List<StudentResponseDto> findStudentByName(String name){
            var students = studentRepository.findAllByFirstNameContaining(name).stream().map(studentMapper::toStudentResponseDto).toList();
            return students;
        }

        public StudentResponseDto deleteById(Integer id){
            var student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
            studentRepository.deleteById(id);
            return studentMapper.toStudentResponseDto(student);
        }
}
