package com.example.annadaan.models;

import com.google.gson.annotations.SerializedName;

/**
 * Pickup Request Model
 * Represents a pickup request from NGOs for food listings
 */
public class PickupRequest {

    @SerializedName("id")
    private int id;

    @SerializedName("listing_id")
    private int listingId;

    @SerializedName("food_id")
    private int foodId;

    @SerializedName("ngo_id")
    private int ngoId;

    @SerializedName("message")
    private String message;

    @SerializedName("requested_pickup_time")
    private String requestedPickupTime;

    @SerializedName("status")
    private String status; // pending, approved, rejected, completed

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    // Joined data
    @SerializedName("listing_title")
    private String listingTitle;

    @SerializedName("listing_quantity")
    private String listingQuantity;

    @SerializedName("vendor_name")
    private String vendorName;

    @SerializedName("ngo_name")
    private String ngoName;

    @SerializedName("organization_name")
    private String organizationName;

    // Constructors
    public PickupRequest() {}

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getListingId() {
        return listingId > 0 ? listingId : foodId;
    }

    public void setListingId(int listingId) {
        this.listingId = listingId;
    }

    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public int getNgoId() {
        return ngoId;
    }

    public void setNgoId(int ngoId) {
        this.ngoId = ngoId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRequestedPickupTime() {
        return requestedPickupTime;
    }

    public void setRequestedPickupTime(String requestedPickupTime) {
        this.requestedPickupTime = requestedPickupTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getListingTitle() {
        return listingTitle;
    }

    public void setListingTitle(String listingTitle) {
        this.listingTitle = listingTitle;
    }

    public String getListingQuantity() {
        return listingQuantity;
    }

    public void setListingQuantity(String listingQuantity) {
        this.listingQuantity = listingQuantity;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getNgoName() {
        return ngoName;
    }

    public void setNgoName(String ngoName) {
        this.ngoName = ngoName;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getDisplayNgoName() {
        if (organizationName != null && !organizationName.isEmpty()) {
            return organizationName;
        }
        return ngoName != null ? ngoName : "Unknown NGO";
    }
}

