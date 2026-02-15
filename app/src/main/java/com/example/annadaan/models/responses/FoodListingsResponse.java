package com.example.annadaan.models.responses;

import com.example.annadaan.models.FoodListing;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Food Listings Response Model
 * Response from GET /api/listings
 */
public class FoodListingsResponse {

    @SerializedName("listings")
    private List<FoodListing> listings;

    @SerializedName("message")
    private String message;

    @SerializedName("success")
    private boolean success;

    // Constructors
    public FoodListingsResponse() {}

    // Getters and Setters
    public List<FoodListing> getListings() {
        return listings;
    }

    public void setListings(List<FoodListing> listings) {
        this.listings = listings;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}

