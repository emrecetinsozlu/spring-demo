package com.example.demo;


//request response dto'ları için record kullan çünkü immutable
// setter'a ihtiyaç da duyduğun entityler için ise lombok @data @allargsconstructor @getter @setter annotaionlarını kullan.
public record OrderRecord(
        String customerName,
        String productName,
        int quantity
) {
}
