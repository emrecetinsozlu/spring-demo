package com.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SchoolController {

    private final SchoolRepository schoolRepository;
    //Constructor injection için private final yaparız ve constructor oluştururuz.
    public SchoolController(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    @PostMapping("/schools")
    public SchoolDto create(
            @RequestBody SchoolDto dto
    ){
        var school = toSchool(dto);
        var savedSchool =  schoolRepository.save(school);
        // burda direkt dto yu return edebiliriz çünkü response tarafında zaten sadece ismi dönecektik. bir daha bir response dto tanımlamaya gerek yok aynı seç olacak zaten.
        return dto;

    }
    // persist ettiğimiz school entitysini client'a tamamen dönmek yerine dto olarak döneceğiz.
    private SchoolDto toSchoolDto(School school) {
        return new SchoolDto(school.getName());
    }

    @GetMapping("/schools")
    public List<SchoolDto> findAll(){
        // bu bir liste liste içerisindeki tüm school entitylerini dtoya dönüştürmek için önce streams'e çevirelim ki map gibi methodları kullanabilelim.
        // burdaki this::toSchoolDto ifadesi toSchoolDto methodunu referans olarak veriyor. Yani stream içerisindeki her bir school entity'si için toSchoolDto methodunu çağırarak onu dtoya dönüştürüyor.
        // buna method refrence deniyor.bunun yerine (school) -> toSchoolDto(school) şeklinde lambda ifadesi de kullanabilirdik ama method reference daha kısa ve okunabilir olduğu için tercih edilir.
        // son olarak da bizden return type olarak bir liste beklediği için stream'i tekrar listeye çevirmemiz gerekiyor. Java 16'dan itibaren toList() methodu geldiği için artık collect(Collectors.toList()) kullanmak zorunda değiliz.
        // .collect(Collectors.toList()) kullanmanın bir avantajı var o da stream'i mutable bir listeye dönüştürmesi. toList() ise immutable bir liste döndürüyor. Yani toList() ile oluşturulan listeye eleman ekleyemez veya çıkaramazsınız, collect(Collectors.toList()) ile oluşturulan listeye ise eleman ekleyebilir veya çıkarabilirsiniz. Eğer listenin değiştirilebilir olmasını istiyorsanız collect(Collectors.toList()) kullanmalısınız, eğer listenin değiştirilemez olmasını istiyorsanız toList() kullanabilirsiniz.
        return schoolRepository.findAll()
                .stream()
                .map(this::toSchoolDto)
                .toList() ; 
    }

    // ---- DTO MAPPER ----
    private School toSchool(SchoolDto dto) {
        var school = new School();
        school.setName(dto.name());
        return school;
    }


}
