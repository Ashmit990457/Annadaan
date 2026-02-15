package com.example.annadaan.ApiResponse;

import com.google.gson.annotations.SerializedName;

public class AcceptedFoodModel {

    @SerializedName("food_id")
    private String foodId;

    @SerializedName("food_name")
    private String foodName;

    @SerializedName("quantity")
    private String quantity;

    @SerializedName("created_at")
    private String createdAt;

    public String getVendorName() {
        return vendorName;
    }

    @SerializedName("vendor_name")
    private String vendorName;

    public AcceptedFoodModel() {
    }

    public String getFoodId() {
        return foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getCreatedAt() {
        return createdAt;
    }


}
