package com.example.annadaan.network;

import com.example.annadaan.models.responses.ApiResponse;
import com.example.annadaan.models.responses.FoodListingsResponse;
import com.example.annadaan.models.responses.GalleryPhotosResponse;
import com.example.annadaan.models.responses.LoginResponse;
import com.example.annadaan.models.responses.PickupRequestsResponse;
import com.example.annadaan.models.responses.RegisterResponse;
import com.example.annadaan.models.responses.VerificationResponse;
import com.example.annadaan.models.responses.DonationsResponse;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

/**
 * API Service Interface
 * Defines all API endpoints matching backend /api directory structure
 */
public interface ApiService {

    // ================= AUTHENTICATION (api/auth/) =================

    /**
     * Login endpoint
     * POST /api/auth/login
     * Backend: app/api/auth/login/route.ts
     */
    @POST("api/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    /**
     * Register endpoint
     * POST /api/auth/register
     * Backend: app/api/auth/register/route.ts
     */
    @POST("api/auth/register")
    Call<RegisterResponse> register(@Body RegisterRequest request);

    // ================= FOOD LISTINGS (api/listings/) =================

    /**
     * Get all food listings (role-based)
     * GET /api/listings
     * Backend: app/api/listings/route.ts
     * - No auth: public available listings
     * - Vendor: own listings
     * - NGO: all available listings
     * - Admin: all listings
     */
    @GET("api/listings")
    Call<FoodListingsResponse> getListings(@Header("Authorization") String token);

    /**
     * Create new food listing (vendor only)
     * POST /api/listings
     * Backend: app/api/listings/route.ts
     */
    @POST("api/listings")
    Call<ApiResponse> createListing(
        @Header("Authorization") String token,
        @Body CreateListingRequest request
    );

    // ================= PICKUP REQUESTS (api/pickup-requests/) =================

    /**
     * Get all pickup requests (role-based)
     * GET /api/pickup-requests
     * Backend: app/api/pickup-requests/route.ts
     * - NGO: own requests
     * - Vendor: requests for their listings
     * - Admin: all requests
     */
    @GET("api/pickup-requests")
    Call<PickupRequestsResponse> getPickupRequests(@Header("Authorization") String token);

    /**
     * Create pickup request (NGO only)
     * POST /api/pickup-requests
     * Backend: app/api/pickup-requests/route.ts
     */
    @POST("api/pickup-requests")
    Call<ApiResponse> createPickupRequest(
        @Header("Authorization") String token,
        @Body CreatePickupRequest request
    );

    // ================= GALLERY (api/gallery/) =================

    /**
     * Get approved gallery photos
     * GET /api/gallery
     * Backend: app/api/gallery/route.ts
     */
    @GET("api/gallery")
    Call<GalleryPhotosResponse> getGalleryPhotos();

    /**
     * Upload impact photo
     * POST /api/gallery
     * Backend: app/api/gallery/route.ts
     */
    @POST("api/gallery")
    Call<ApiResponse> uploadImpactPhoto(
        @Header("Authorization") String token,
        @Body UploadPhotoRequest request
    );

    // ================= PHOTO UPLOAD (api/upload-photo/) =================

    /**
     * Upload photo file
     * POST /api/upload-photo
     * Backend: app/api/upload-photo/route.ts
     * Returns base64 data URL
     */
    @Multipart
    @POST("api/upload-photo")
    Call<UploadResponse> uploadPhoto(
        @Header("Authorization") String token,
        @Part MultipartBody.Part photo
    );

    // ================= ADMIN - VERIFICATION (api/admin/verification/) =================

    /**
     * Get pending verifications (admin only)
     * GET /api/admin/verification
     * Backend: app/api/admin/verification/route.ts
     */
    @GET("api/admin/verification")
    Call<VerificationResponse> getPendingVerifications(@Header("Authorization") String token);

    /**
     * Approve or reject user verification (admin only)
     * PUT /api/admin/verification/{userId}
     * Backend: app/api/admin/verification/route.ts
     */
    @PUT("api/admin/verification/{userId}")
    Call<ApiResponse> updateVerification(
        @Header("Authorization") String token,
        @Path("userId") int userId,
        @Body VerificationActionRequest request
    );

    // ================= ADMIN - DONATIONS (api/admin/donations/) =================

    /**
     * Get all donations (admin only)
     * GET /api/admin/donations
     * Backend: app/api/admin/donations/route.ts
     */
    @GET("api/admin/donations")
    Call<DonationsResponse> getDonations(
        @Header("Authorization") String token,
        @Query("page") int page,
        @Query("limit") int limit,
        @Query("export") boolean export
    );

    // ================= ADMIN - GALLERY (api/admin/gallery/) =================

    /**
     * Get pending gallery photos (admin only)
     * GET /api/admin/gallery
     * Backend: app/api/admin/gallery/route.ts
     */
    @GET("api/admin/gallery")
    Call<GalleryPhotosResponse> getPendingGalleryPhotos(@Header("Authorization") String token);

    /**
     * Approve or reject gallery photo (admin only)
     * PUT /api/admin/gallery/{photoId}
     * Backend: app/api/admin/gallery/route.ts
     */
    @PUT("api/admin/gallery/{photoId}")
    Call<ApiResponse> updateGalleryPhoto(
        @Header("Authorization") String token,
        @Path("photoId") int photoId,
        @Body GalleryActionRequest request
    );

    // ================= HEALTH CHECK =================

    /**
     * Health check endpoint
     * GET /api/health
     * Backend: app/api/health/route.ts
     */
    @GET("api/health")
    Call<ApiResponse> healthCheck();

    // ================= REQUEST MODELS =================

    /**
     * Login Request Model
     * Matches POST /api/auth/login request body
     */
    class LoginRequest {
        private String email;
        private String password;

        public LoginRequest(String email, String password) {
            this.email = email;
            this.password = password;
        }

        public String getEmail() {
            return email;
        }

        public String getPassword() {
            return password;
        }
    }

    /**
     * Register Request Model
     * Matches POST /api/auth/register request body
     */
    class RegisterRequest {
        private String email;
        private String password;
        private String name;
        private String role; // vendor, ngo, admin
        private String phone;
        private String address;
        private String full_name;

        // Vendor specific fields
        private String businessName;
        private String businessType;
        private String businessDescription;
        private String website;
        private Integer averageDailyAvailable;

        // NGO specific fields
        private String organizationName;
        private String registrationNumber;
        private String focusArea;
        private Integer capacity;
        private Integer serviceAreaRadius;
        private String areaOfOperation;
        private String organizationDescription;

        public RegisterRequest(String email, String password, String name, String role, String phone) {
            this.email = email;
            this.password = password;
            this.name = name;
            this.full_name = name; // Backend uses both name and full_name
            this.role = role;
            this.phone = phone;
        }

        // Setters
        public void setAddress(String address) {
            this.address = address;
        }

        public void setBusinessName(String businessName) {
            this.businessName = businessName;
        }

        public void setBusinessType(String businessType) {
            this.businessType = businessType;
        }

        public void setBusinessDescription(String businessDescription) {
            this.businessDescription = businessDescription;
        }

        public void setWebsite(String website) {
            this.website = website;
        }

        public void setAverageDailyAvailable(Integer averageDailyAvailable) {
            this.averageDailyAvailable = averageDailyAvailable;
        }

        public void setOrganizationName(String organizationName) {
            this.organizationName = organizationName;
        }

        public void setRegistrationNumber(String registrationNumber) {
            this.registrationNumber = registrationNumber;
        }

        public void setFocusArea(String focusArea) {
            this.focusArea = focusArea;
        }

        public void setCapacity(Integer capacity) {
            this.capacity = capacity;
        }

        public void setServiceAreaRadius(Integer serviceAreaRadius) {
            this.serviceAreaRadius = serviceAreaRadius;
        }

        public void setAreaOfOperation(String areaOfOperation) {
            this.areaOfOperation = areaOfOperation;
        }

        public void setOrganizationDescription(String organizationDescription) {
            this.organizationDescription = organizationDescription;
        }
    }

    /**
     * Create Listing Request Model
     * Matches POST /api/listings request body
     */
    class CreateListingRequest {
        private String title;
        private String description;
        private String food_type;
        private String quantity;
        private String expiry_date;
        private String pickup_location;
        private String contact_info;

        public CreateListingRequest(String title, String description, String foodType,
                                   String quantity, String expiryDate, String pickupLocation,
                                   String contactInfo) {
            this.title = title;
            this.description = description;
            this.food_type = foodType;
            this.quantity = quantity;
            this.expiry_date = expiryDate;
            this.pickup_location = pickupLocation;
            this.contact_info = contactInfo;
        }
    }

    /**
     * Create Pickup Request Model
     * Matches POST /api/pickup-requests request body
     */
    class CreatePickupRequest {
        private int listing_id;
        private String message;
        private String requested_pickup_time;

        public CreatePickupRequest(int listingId, String message, String requestedPickupTime) {
            this.listing_id = listingId;
            this.message = message;
            this.requested_pickup_time = requestedPickupTime;
        }
    }

    /**
     * Upload Photo Request Model
     * Matches POST /api/gallery request body
     */
    class UploadPhotoRequest {
        private String title;
        private String description;
        private String location;
        private Integer peopleHelped;
        private String[] tags;
        private String photoUrl;
        private String photoFilename;

        public UploadPhotoRequest(String title, String description, String photoUrl, String photoFilename) {
            this.title = title;
            this.description = description;
            this.photoUrl = photoUrl;
            this.photoFilename = photoFilename;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public void setPeopleHelped(Integer peopleHelped) {
            this.peopleHelped = peopleHelped;
        }

        public void setTags(String[] tags) {
            this.tags = tags;
        }
    }

    /**
     * Upload Response Model
     * Matches POST /api/upload-photo response
     */
    class UploadResponse {
        private String message;
        private String filename;
        private String url; // base64 data URL
        private long size;
        private String type;

        public String getMessage() {
            return message;
        }

        public String getFilename() {
            return filename;
        }

        public String getUrl() {
            return url;
        }

        public long getSize() {
            return size;
        }

        public String getType() {
            return type;
        }
    }

    /**
     * Verification Action Request Model
     * Matches PUT /api/admin/verification/{userId} request body
     */
    class VerificationActionRequest {
        private String action; // approve or reject
        private String notes;

        public VerificationActionRequest(String action, String notes) {
            this.action = action;
            this.notes = notes;
        }
    }

    /**
     * Gallery Action Request Model
     * Matches PUT /api/admin/gallery/{photoId} request body
     */
    class GalleryActionRequest {
        private String action; // approve or reject
        private String notes;

        public GalleryActionRequest(String action, String notes) {
            this.action = action;
            this.notes = notes;
        }
    }
}




