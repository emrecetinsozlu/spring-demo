package com.example.demo.school;


import org.springframework.stereotype.Service;

@Service
public class SchoolMapper {
    // ---- DTO MAPPER ----
    public School toSchool(SchoolDto dto) {
        var school = new School();
        school.setName(dto.name());
        return school;
    }
    // db'den gelen School entity'sini SchoolDto'ya dönüştürmek için:
    // böylece client'a sadece name'i göndermiş oluyoruz, id'yi ve students'ı göndermiyoruz. Bu da client'ın ihtiyacı olmayan bilgileri görmesini engelliyor.
    public SchoolDto toSchoolDto(School school) {
        return new SchoolDto(
                school.getName()
        );
    }
}


// Class'larımız içerisindeki methodlara test yazabiliyoruz.
// folder structure'da main ve test olmak üzere iki tane folder var. main'in altında yazdığımız class'ların aynısını test'in altında da oluşturuyoruz. test'in altındaki class'larda ise main'deki class'ların methodlarını test ediyoruz. Bu şekilde yazdığımız kodun doğru çalışıp çalışmadığını kontrol edebiliyoruz.
// aynı folder structure ı koruyacağız.
// test yazmak istediğimiz sınıfın adına sağ tıklayıp generate diyerek test class oluşturabiliriz
