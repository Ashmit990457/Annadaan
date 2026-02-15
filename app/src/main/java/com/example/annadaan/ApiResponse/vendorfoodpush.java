package com.example.annadaan.ApiResponse;

import com.google.gson.annotations.SerializedName;

public class vendorfoodpush {

    private int food_id;
    private int vendor_id;
    @SerializedName("vendor_name")
    private String vendorName;


    private String food_name;
    private String phone_number;
    private String quantity;
    private String food_image;
    private String expiry_datetime;
    private String pickup_address;
    private String status;
    private String created_at;

    public int getFood_id() {
        return food_id;
    }
    public String getVendorName() {
        return vendorName;
    }
    public int getVendor_id() {
        return vendor_id;
    }

    public void setFood_id(int food_id) {
        this.food_id = food_id;
    }

    public void setVendor_id(int vendor_id) {
        this.vendor_id = vendor_id;
    }

    public void setFood_name(String food_name) {
        this.food_name = food_name;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public void setFood_image(String food_image) {
        this.food_image = food_image;
    }

    public void setExpiry_datetime(String expiry_datetime) {
        this.expiry_datetime = expiry_datetime;
    }

    public void setPickup_address(String pickup_address) {
        this.pickup_address = pickup_address;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getFood_name() {
        return food_name;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getFood_image() {
        return food_image;
    }

    public String getExpiry_datetime() {
        return expiry_datetime;
    }

    public String getPickup_address() {
        return pickup_address;
    }

    public String getStatus() {
        return status;
    }

    public String getCreated_at() {
        return created_at;
    }
}
