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
