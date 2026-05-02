package com.example.demo.school;


import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolService {
    //Constructor injection için private final yaparız ve constructor oluştururuz.
    private final SchoolRepository schoolRepository;
    private final SchoolMapper schoolMapper;

    public SchoolService(SchoolRepository schoolRepository, SchoolMapper schoolMapper) {
        this.schoolRepository = schoolRepository;
        this.schoolMapper = schoolMapper;
    }

    public SchoolDto createSchool(SchoolDto dto) {
        var school = schoolMapper.toSchool(dto);
        // burda direkt dto yu return edebiliriz çünkü response tarafında zaten sadece ismi dönecektik. bir daha bir response dto tanımlamaya gerek yok aynı seç olacak zaten.
        schoolRepository.save(school);
        return dto;
    }

    public List<SchoolDto> findAllSchools() {
        // bu bir liste liste içerisindeki tüm school entitylerini dtoya dönüştürmek için önce streams'e çevirelim ki map gibi methodları kullanabilelim.
        // burdaki this::toSchoolDto ifadesi toSchoolDto methodunu referans olarak veriyor. Yani stream içerisindeki her bir school entity'si için toSchoolDto methodunu çağırarak onu dtoya dönüştürüyor.
        // buna method refrence deniyor.bunun yerine (school) -> toSchoolDto(school) şeklinde lambda ifadesi de kullanabilirdik ama method reference daha kısa ve okunabilir olduğu için tercih edilir.
        // son olarak da bizden return type olarak bir liste beklediği için stream'i tekrar listeye çevirmemiz gerekiyor. Java 16'dan itibaren toList() methodu geldiği için artık collect(Collectors.toList()) kullanmak zorunda değiliz.
        // .collect(Collectors.toList()) kullanmanın bir avantajı var o da stream'i mutable bir listeye dönüştürmesi. toList() ise immutable bir liste döndürüyor. Yani toList() ile oluşturulan listeye eleman ekleyemez veya çıkaramazsınız, collect(Collectors.toList()) ile oluşturulan listeye ise eleman ekleyebilir veya çıkarabilirsiniz. Eğer listenin değiştirilebilir olmasını istiyorsanız collect(Collectors.toList()) kullanmalısınız, eğer listenin değiştirilemez olmasını istiyorsanız toList() kullanabilirsiniz.

        return schoolRepository.findAll()
                .stream()
                .map(schoolMapper::toSchoolDto)
                .toList() ;

    }
}
