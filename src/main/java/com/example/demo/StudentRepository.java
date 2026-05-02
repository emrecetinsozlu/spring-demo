package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    // belli bir isimdeki tüm studentları getiren custom bir method yazalım.
    // bu methodun signuture'ını yazarken dikkat etmemiz gereken bazı kurallar var.
    //Bu kurallara dikkat edersek hibarnate bizim için bu signutre a bakarak otomatik queryi oluşturur
    // biz student ismine göre tüm studentları getirmek isityoruz student ismi entitymiz'de firstname olarak kayıtlı
    // query oluştururken like ve containing kullandığımız için onu da signute da geçirelim
     List<Student> findAllByFirstNameContaining(String firstName);
}
