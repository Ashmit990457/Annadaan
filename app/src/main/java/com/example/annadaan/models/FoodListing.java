package com.example.annadaan.models;

import com.google.gson.annotations.SerializedName;

/**
 * Food Listing Model
 * Represents a food donation listing from vendors
 */
public class FoodListing {

    @SerializedName("id")
    private int id;

    @SerializedName("vendor_id")
    private int vendorId;

    @SerializedName("title")
    private String title;

    @SerializedName("description")
    private String description;

    @SerializedName("food_type")
    private String foodType; // cooked, raw, packaged, dairy, bakery, etc.

    @SerializedName("quantity")
    private String quantity;

    @SerializedName("unit")
    private String unit; // kg, pieces, servings, liters, boxes, bags

    @SerializedName("expiry_date")
    private String expiryDate;

    @SerializedName("expiry_datetime")
    private String expiryDateTime;

    @SerializedName("pickup_location")
    private String pickupLocation;

    @SerializedName("pickup_address")
    private String pickupAddress;

    @SerializedName("contact_info")
    private String contactInfo;

    @SerializedName("phone_number")
    private String phoneNumber;

    @SerializedName("status")
    private String status; // available, reserved, collected, expired, cancelled

    @SerializedName("food_image")
    private String foodImage;

    @SerializedName("images")
    private String[] images;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    // Vendor information (joined data)
    @SerializedName("vendor_name")
    private String vendorName;

    @SerializedName("business_name")
    private String businessName;

    // Constructors
    public FoodListing() {}

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVendorId() {
        return vendorId;
    }

    public void setVendorId(int vendorId) {
        this.vendorId = vendorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getExpiryDate() {
        return expiryDate != null ? expiryDate : expiryDateTime;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getExpiryDateTime() {
        return expiryDateTime;
    }

    public void setExpiryDateTime(String expiryDateTime) {
        this.expiryDateTime = expiryDateTime;
    }

    public String getPickupLocation() {
        return pickupLocation != null ? pickupLocation : pickupAddress;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getContactInfo() {
        return contactInfo != null ? contactInfo : phoneNumber;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFoodImage() {
        return foodImage;
    }

    public void setFoodImage(String foodImage) {
        this.foodImage = foodImage;
    }

    public String[] getImages() {
        return images;
    }

    public void setImages(String[] images) {
        this.images = images;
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

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public boolean isAvailable() {
        return "available".equals(status);
    }

    public boolean isExpired() {
        return "expired".equals(status);
    }

    public String getDisplayName() {
        if (businessName != null && !businessName.isEmpty()) {
            return businessName;
        }
        return vendorName != null ? vendorName : "Unknown Vendor";
    }
}

