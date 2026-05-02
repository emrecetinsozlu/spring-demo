

package com.example.demo.studentprofile;

import com.example.demo.student.Student;
import jakarta.persistence.*;

@Entity
public class StudentProfile {
    @Id
    @GeneratedValue
    private Integer id;
    private String bio;

    @OneToOne
    //joincolumn'da verdiğimiz şey işe bize database'de ekstra bir column olarak student'ın tutulacağı bir foreign key alanı sağlar.
    @JoinColumn( name = "student_id")
    private Student student;

    public StudentProfile() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

}
