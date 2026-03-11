package com.example.annadaan.models.responses;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Verification Response Model
 * Response from GET /api/admin/verification
 */
public class VerificationResponse {

    @SerializedName("users")
    private List<PendingUser> users;

    @SerializedName("message")
    private String message;

    @SerializedName("success")
    private boolean success;

    // Constructors
    public VerificationResponse() {}

    // Getters
    public List<PendingUser> getUsers() {
        return users;
    }

    public void setUsers(List<PendingUser> users) {
        this.users = users;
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
     * Pending User Model
     */
    public static class PendingUser {
        @SerializedName("id")
        private int id;

        @SerializedName("name")
        private String name;

        @SerializedName("full_name")
        private String fullName;

        @SerializedName("email")
        private String email;

        @SerializedName("phone")
        private String phone;

        @SerializedName("role")
        private String role;

        @SerializedName("address")
        private String address;

        @SerializedName("status")
        private String status;

        @SerializedName("created_at")
        private String createdAt;

        @SerializedName("verification_status")
        private String verificationStatus;

        @SerializedName("admin_notes")
        private String adminNotes;

        @SerializedName("reviewed_by")
        private Integer reviewedBy;

        @SerializedName("reviewed_at")
        private String reviewedAt;

        // Vendor fields
        @SerializedName("business_name")
        private String businessName;

        @SerializedName("business_type")
        private String businessType;

        @SerializedName("business_description")
        private String businessDescription;

        @SerializedName("website")
        private String website;

        @SerializedName("average_daily_available")
        private Integer averageDailyAvailable;

        // NGO fields
        @SerializedName("organization_name")
        private String organizationName;

        @SerializedName("registration_number")
        private String registrationNumber;

        @SerializedName("focus_area")
        private String focusArea;

        @SerializedName("capacity")
        private Integer capacity;

        @SerializedName("service_area_radius")
        private Integer serviceAreaRadius;

        @SerializedName("organization_description")
        private String organizationDescription;

        @SerializedName("documents")
        private List<VerificationDocument> documents;

        // Getters
        public int getId() {
            return id;
        }

        public String getName() {
            return name;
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

        public String getRole() {
            return role;
        }

        public String getAddress() {
            return address;
        }

        public String getStatus() {
            return status;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public String getVerificationStatus() {
            return verificationStatus;
        }

        public String getAdminNotes() {
            return adminNotes;
        }

        public Integer getReviewedBy() {
            return reviewedBy;
        }

        public String getReviewedAt() {
            return reviewedAt;
        }

        public String getBusinessName() {
            return businessName;
        }

        public String getBusinessType() {
            return businessType;
        }

        public String getBusinessDescription() {
            return businessDescription;
        }

        public String getWebsite() {
            return website;
        }

        public Integer getAverageDailyAvailable() {
            return averageDailyAvailable;
        }

        public String getOrganizationName() {
            return organizationName;
        }

        public String getRegistrationNumber() {
            return registrationNumber;
        }

        public String getFocusArea() {
            return focusArea;
        }

        public Integer getCapacity() {
            return capacity;
        }

        public Integer getServiceAreaRadius() {
            return serviceAreaRadius;
        }

        public String getOrganizationDescription() {
            return organizationDescription;
        }

        public List<VerificationDocument> getDocuments() {
            return documents;
        }
    }

    /**
     * Verification Document Model
     */
    public static class VerificationDocument {
        @SerializedName("id")
        private int id;

        @SerializedName("document_type")
        private String documentType;

        @SerializedName("status")
        private String status;

        @SerializedName("document_filename")
        private String documentFilename;

        @SerializedName("admin_notes")
        private String adminNotes;

        @SerializedName("created_at")
        private String createdAt;

        @SerializedName("updated_at")
        private String updatedAt;

        // Getters
        public int getId() {
            return id;
        }

        public String getDocumentType() {
            return documentType;
        }

        public String getStatus() {
            return status;
        }

        public String getDocumentFilename() {
            return documentFilename;
        }

        public String getAdminNotes() {
            return adminNotes;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public String getUpdatedAt() {
            return updatedAt;
        }
    }
}

