package com.example.demo;


// buna dto diyoruz ve serialization için getter setter methodlar koyuyoruzki post methodu ile body'den gönderilen değerleri eşleştirebilsin
// bu getter setter'lar ile uğraşmak istemiyorsak Record sınıfını kullanarak basitçe çözebiliriz


public class Order {

    private String customerName;
    private String productName;
    private int quantity;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Order{" +
                "customerName='" + customerName + '\'' +
                ", productName='" + productName + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
