package com.example.demo.student;

public record StudentDto(
        String firstName,
        String lastName,
        String email,
        //ilave olara schoolId ekleyelim, bu yeterli olacatır.
        Integer schoolId
) {
}

// artık kontroller tarafından client'tan requestbody olarak bu studentdto'yu bekleyeceğiz. studentdto'nun içinde sadece client'ın göndermesi gereken alanlar var. bu sayede client'ın göndermesi gerekmeyen alanları istemeyerek de olsa göndermesinin önüne geçmiş olduk.
