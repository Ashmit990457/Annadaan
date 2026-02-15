package com.example.annadaan.ApiResponse;

import com.google.gson.annotations.SerializedName;

public class AcceptedFoodNgoModel {

    @SerializedName("vendor_name")
    private String vendorName;

    @SerializedName("phonenumber")
    private String phone;

    @SerializedName("food_name")
    private String foodName;

    @SerializedName("quantity")
    private String quantity;

    @SerializedName("pickup_address")
    private String pickupAddress;

    @SerializedName("created_at")
    private String createdAt;

    public String getVendorName() {
        return vendorName;
    }

    public String getPhone() {
        return phone;
    }

    public String getFoodName() {
        return foodName;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
