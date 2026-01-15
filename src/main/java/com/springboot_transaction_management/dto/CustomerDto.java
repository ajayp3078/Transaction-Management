package com.springboot_transaction_management.dto;

public class CustomerDto {

    private String customerName;
    private String website;
    private String area;
    private String city;
    private String country;
    private String pinCode;

    public CustomerDto() {
    }

    public CustomerDto(String customerName, String website, String area, String city, String country, String pinCode) {
        this.customerName = customerName;
        this.website = website;
        this.area = area;
        this.city = city;
        this.country = country;
        this.pinCode = pinCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }
}
