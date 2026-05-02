package com.example.demo;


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
