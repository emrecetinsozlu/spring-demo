package com.example.demo.student;


//Benzer bir yapıyı response için de yapalım.
//Çünkü biz client'a biz db de persist ettiğimiz entity'nin tüm fieldlarını dönmek istemiyiz.
// Bu kez student'tan response dto üretip bunu döneceğiz bu dönüşüm mapper methoduzumuzu yine controller içinde tanımlayacız fakat bu best practice değil. Mapper methodlarımızı ayrı bir class içinde tutmak daha iyi olurdu.İlerde bunu yapacağız.
public record StudentResponseDto(
        String firstName,
        String lastName,
        String email
) {
}
