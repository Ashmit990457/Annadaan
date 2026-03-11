package com.example.annadaan.models.responses;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Donations Response Model
 * Response from GET /api/admin/donations
 */
public class DonationsResponse {

    @SerializedName("upiDonations")
    private List<UPIDonation> upiDonations;

    @SerializedName("itemDonations")
    private List<ItemDonation> itemDonations;

    @SerializedName("pagination")
    private Pagination pagination;

    @SerializedName("message")
    private String message;

    @SerializedName("success")
    private boolean success;

    // Constructors
    public DonationsResponse() {}

    // Getters
    public List<UPIDonation> getUpiDonations() {
        return upiDonations;
    }

    public void setUpiDonations(List<UPIDonation> upiDonations) {
        this.upiDonations = upiDonations;
    }

    public List<ItemDonation> getItemDonations() {
        return itemDonations;
    }

    public void setItemDonations(List<ItemDonation> itemDonations) {
        this.itemDonations = itemDonations;
    }

    public Pagination getPagination() {
        return pagination;
    }

    public void setPagination(Pagination pagination) {
        this.pagination = pagination;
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

    /**
     * UPI Donation Model
     */
    public static class UPIDonation {
        @SerializedName("id")
        private int id;

        @SerializedName("donor_id")
        private int donorId;

        @SerializedName("amount")
        private double amount;

        @SerializedName("transaction_id")
        private String transactionId;

        @SerializedName("payment_screenshot")
        private String paymentScreenshot;

        @SerializedName("status")
        private String status;

        @SerializedName("created_at")
        private String createdAt;

        @SerializedName("reviewed_at")
        private String reviewedAt;

        @SerializedName("reviewed_by")
        private Integer reviewedBy;

        @SerializedName("receipt_sent")
        private int receiptSent;

        @SerializedName("full_name")
        private String fullName;

        @SerializedName("email")
        private String email;

        @SerializedName("phone")
        private String phone;

        // Getters
        public int getId() {
            return id;
        }

        public int getDonorId() {
            return donorId;
        }

        public double getAmount() {
            return amount;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public String getPaymentScreenshot() {
            return paymentScreenshot;
        }

        public String getStatus() {
            return status;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public String getReviewedAt() {
            return reviewedAt;
        }

        public Integer getReviewedBy() {
            return reviewedBy;
        }

        public int getReceiptSent() {
            return receiptSent;
        }

        public String getFullName() {
            return fullName;
        }

        public String getEmail() {
            return email;
        }

        public String getPhone() {
            return phone;
        }
    }

    /**
     * Item Donation Model
     */
    public static class ItemDonation {
        @SerializedName("id")
        private int id;

        @SerializedName("donor_id")
        private int donorId;

        @SerializedName("item_title")
        private String itemTitle;

        @SerializedName("quantity")
        private int quantity;

        @SerializedName("pickup_datetime")
        private String pickupDatetime;

        @SerializedName("pickup_address")
        private String pickupAddress;

        @SerializedName("status")
        private String status;

        @SerializedName("created_at")
        private String createdAt;

        @SerializedName("reviewed_at")
        private String reviewedAt;

        @SerializedName("reviewed_by")
        private Integer reviewedBy;

        @SerializedName("collected_at")
        private String collectedAt;

        @SerializedName("approval_photo")
        private String approvalPhoto;

        @SerializedName("full_name")
        private String fullName;

        @SerializedName("email")
        private String email;

        @SerializedName("phone")
        private String phone;

        // Getters
        public int getId() {
            return id;
        }

        public int getDonorId() {
            return donorId;
        }

        public String getItemTitle() {
            return itemTitle;
        }

        public int getQuantity() {
            return quantity;
        }

        public String getPickupDatetime() {
            return pickupDatetime;
        }

        public String getPickupAddress() {
            return pickupAddress;
        }

        public String getStatus() {
            return status;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public String getReviewedAt() {
            return reviewedAt;
        }

        public Integer getReviewedBy() {
            return reviewedBy;
        }

        public String getCollectedAt() {
            return collectedAt;
        }

        public String getApprovalPhoto() {
            return approvalPhoto;
        }

        public String getFullName() {
            return fullName;
        }

        public String getEmail() {
            return email;
        }

        public String getPhone() {
            return phone;
        }
    }

    /**
     * Pagination Model
     */
    public static class Pagination {
        @SerializedName("total")
        private int total;

        @SerializedName("page")
        private int page;

        @SerializedName("limit")
        private int limit;

        @SerializedName("totalPages")
        private int totalPages;

        // Getters
        public int getTotal() {
            return total;
        }

        public int getPage() {
            return page;
        }

        public int getLimit() {
            return limit;
        }

        public int getTotalPages() {
            return totalPages;
        }
    }
}

