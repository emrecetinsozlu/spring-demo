package com.example.demo.school;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SchoolMapperTest {

    @BeforeAll
    static void beforeAll() {
        System.out.println("Tüm test methodlardan önce sadece bi kez calısır");
    }

    // her bir test çalışmadan önce çalışacak bir setup methodu generate edelim. right click generate
    @BeforeEach
    void setUp() {
         System.out.println("setup method her test methodundan önce calısır");
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDown method her test methodundan sonra calısır");
    }

    // test methoddu yazarken her zaman public void olarak yazıyoruz. methodun ismi ise test etmek istediğimiz methodun ismiyle aynı oluyor. methodun içerisinde ise test etmek istediğimiz methodu çağırarak onun sonucunu beklediğimiz sonuçla karşılaştırıyoruz. eğer beklediğimiz sonuçla gerçek sonuç aynı ise testimiz başarılı olmuş oluyor. eğer beklediğimiz sonuçla gerçek sonuç farklı ise testimiz başarısız olmuş oluyor.
    // Bunu bir test methodu olduğunu belirtmek için @Test annotation koyuyoruz.
    @Test
    public void testMethod1(){
         System.out.println("first test method");
     }
    @Test
    public void testMethod2(){
        System.out.println("second test method");
    }
}