// feature based development yapacağız.
//Yani her feature/belki de entity için bir folder açıp içerisine controller, service, mapper, dto gibi class'ları koyacağız. Bu sayede projemiz daha düzenli ve okunabilir olacak. Mesela School entity'si için school adında bir folder açıp içerisine SchoolController, SchoolService, SchoolMapper, SchoolDto class'larını koyacağız. Student entity'si için de student adında bir folder açıp içerisine StudentController, StudentService, StudentMapper, StudentDto class'larını koyacağız. Bu sayede hangi class'ın hangi entity ile ilgili olduğunu kolayca anlayabileceğiz.
// bunu basitçe yapmak için package kısmına .school yazarak extradan bir klasör oluşturup iligili dosyayı bunun içine taşımasını intelj den istebiliriz.

package com.example.demo.school;


import com.example.demo.student.Student;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class School {
    @Id
    @GeneratedValue
    private Integer id;
    private String name;


    // burdaki mappedBy ile Student entity'sinde school'un tutulduğu field ile aynı isimde olmalı. Yani student entity'sinde school diye bir field var ve o field'ın ismi school, o zaman burada da mappedBy = "school" yazmalıyız.
    @OneToMany(
            mappedBy = "school",
            cascade = CascadeType.ALL)
    //parent'level List in tutulduğu entit oluyor. Yani bu durumda school parent level oluyor.
    //yani artık serialize ederken school'u serialize ederken students'ı da serialize edecek ama student'ı serialize ederken school'u serialize etmeyecek. bu sayede sonsuz döngüye girmemiş oluyoruz.
    @JsonManagedReference
    private List<Student> students;

    public School() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Student> getStudents() {
        return students;
    }
    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
