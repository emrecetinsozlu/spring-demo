package com.example.demo.student;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


//Repository katmanımız bizim data access layer'ımız oluyor yani db ile ilgili işlemlerin yapıldığı katman
 // biz burda JpaRepository'i extend ediyoruz. JpaRepository bize hazır olarak birçok method sunar. Örneğin save, findAll, findById, deleteById gibi methodlar zaten JpaRepository tarafından sağlanır. Biz bu methodları kullanarak db işlemlerimizi yapabiliriz. Ayrıca JpaRepository'i extend ettiğimiz için kendi custom methodlarımızı da ekleyebiliriz. Örneğin findAllByFirstNameContaining gibi bir method ekleyerek belli bir isimdeki tüm studentları getirebiliriz. Bu methodun signature'ını yazarken dikkat etmemiz gereken bazı kurallar var. Bu kurallara dikkat edersek Hibernate bizim için bu signature'a bakarak otomatik query'i oluşturur. Biz student ismine göre tüm studentları getirmek istiyoruz, student ismi entity'mizde firstName olarak kayıtlı, query oluştururken like ve containing kullandığımız için onu da signature'da geçirelim.
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // belli bir isimdeki tüm studentları getiren custom bir method yazalım.
    // bu methodun signuture'ını yazarken dikkat etmemiz gereken bazı kurallar var.
    //Bu kurallara dikkat edersek hibarnate bizim için bu signutre a bakarak otomatik queryi oluşturur
    // biz student ismine göre tüm studentları getirmek isityoruz student ismi entitymiz'de firstname olarak kayıtlı
    // query oluştururken like ve containing kullandığımız için onu da signute da geçirelim
     List<Student> findAllByFirstNameContaining(String firstName);
}
