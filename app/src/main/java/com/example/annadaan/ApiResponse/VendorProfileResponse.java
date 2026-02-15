package com.example.annadaan.ApiResponse;

public class VendorProfileResponse {
    private String vendor_name;
    private String email;
    private String business_name;
    private String phone;
    private int total_food;
    private int pending_food;
    String status;

    public String getStatus() {
        return status;
    }

    private int accepted_food;

    public String getVendorName() {
        return vendor_name;
    }

    public String getEmail() {
        return email;
    }

    public String getBusinessName() {
        return business_name;
    }

    public String getPhone() {
        return phone;
    }

    public int getTotalFood() {
        return total_food;
    }

    public int getPendingFood() {
        return pending_food;
    }

    public int getAcceptedFood() {
        return accepted_food;
    }


}
