package com.example.demo.student;



//jpa java persistence api, java objelerini db'ye kaydetmek için kullanılır
//class ımızı bir entity'ye dönüştüreceğiz
//jpa bir entity oluşturmak için no-args consturctor'ı zorunlu kılar.

import com.example.demo.school.School;
import com.example.demo.studentprofile.StudentProfile;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name="T_STUDENTT")
public class Student {
    @Id
    @GeneratedValue
    private Integer id;
    private String firstName;
    private String lastName;
    @Column(unique = true)
    private String email;
    @Column(updatable = false)
    private Integer age;
    //mapped by ile StudentProfile'da student'ın tutulduğu field ile aynı isimde olmalı
    @OneToOne(
            mappedBy = "student",
            cascade = CascadeType.ALL)
    private StudentProfile studentProfile;


    // burda get atıldığında recursive bir yapı oluşuyor.
    //örnek olarak student'ları getir dediğimde her bir student'ın içinde school da var school içinde student list tutuyor her bir student içinde yine shcool var o schoolun içinde de stundet var... recursive loop oldu!
    // bunu önlemek için hem parent hem de child level da @json annotationları kullanmalıyız. Bir diğer yöntem de DTO(RECORD) kullanmak.
    //parent'level List in tutulduğu entit oluyor. Yani bu durumda school parent level oluyor.
    @ManyToOne
    @JoinColumn(name = "school_id")
    @JsonBackReference
    private School school;

    public Student(){

    }

    public Student(Integer id, String firstName, String lastName, String email, Integer age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }

    public StudentProfile getStudentProfile() {
        return studentProfile;
    }

    public void setStudentProfile(StudentProfile studentProfile) {
        this.studentProfile = studentProfile;
    }

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
