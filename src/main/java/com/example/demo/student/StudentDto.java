package com.example.demo.student;


//validasyon eklememiz gereken yer, restapimiz ile interaction yaptığımız studentdto.
// oyüzden validation ı buraya ekliyoruz
// daha sonra; bu studentdto nerede kullanacağız? studentcontroller içinde, client'tan requestbody olarak bu studentdto'yu bekleyeceğiz. client bize bir student oluşturmak istediğinde bize bir studentdto gönderecek ve biz de bu studentdto'yu alıp içindeki bilgileri kullanarak bir student entity'si oluşturacağız ve bunu db'ye kaydedeceğiz. bu yüzden validation ı buraya ekliyoruz.
// işte bu yüzden studentcontroller içinde de studentdto nun validation işlemlerinin yapılması gerektiğini söylememiz gerek
import jakarta.validation.constraints.NotEmpty;
// folderstructure'da external libraries kısmından jakarta.validaiton constraints içerisinden tüm constraintleri notempty decimalmax falan gibi hepsini görebilirsin. İstediğin constraint için üzerine command ile click yapım dıcumantation ı indirip incelersin.
public record StudentDto(
        // validationlarımıza custom messajlar eklemek için...
        @NotEmpty(message = "isim bos olamaz")
        String firstName,
        @NotEmpty(message = "soyisim bos olamaz")
        String lastName,
        String email,
        //ilave olara schoolId ekleyelim, bu yeterli olacatır.
        Integer schoolId
) {
}

// artık kontroller tarafından client'tan requestbody olarak bu studentdto'yu bekleyeceğiz. studentdto'nun içinde sadece client'ın göndermesi gereken alanlar var. bu sayede client'ın göndermesi gerekmeyen alanları istemeyerek de olsa göndermesinin önüne geçmiş olduk.
