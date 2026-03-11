package com.example.annadaan.models.responses;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Gallery Photos Response Model
 * Response from GET /api/gallery or GET /api/admin/gallery
 */
public class GalleryPhotosResponse {

    @SerializedName("photos")
    private List<GalleryPhoto> photos;

    @SerializedName("message")
    private String message;

    @SerializedName("success")
    private boolean success;

    // Constructors
    public GalleryPhotosResponse() {}

    // Getters
    public List<GalleryPhoto> getPhotos() {
        return photos;
    }

    public void setPhotos(List<GalleryPhoto> photos) {
        this.photos = photos;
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
     * Gallery Photo Model
     */
    public static class GalleryPhoto {
        @SerializedName("id")
        private int id;

        @SerializedName("userId")
        private int userId;

        @SerializedName("title")
        private String title;

        @SerializedName("description")
        private String description;

        @SerializedName("location")
        private String location;

        @SerializedName("photoUrl")
        private String photoUrl;

        @SerializedName("photoFilename")
        private String photoFilename;

        @SerializedName("peopleHelped")
        private int peopleHelped;

        @SerializedName("tags")
        private String tags; // JSON string

        @SerializedName("dateShared")
        private String dateShared;

        @SerializedName("isApproved")
        private boolean isApproved;

        @SerializedName("isPublic")
        private boolean isPublic;

        @SerializedName("likes")
        private int likes;

        @SerializedName("createdAt")
        private String createdAt;

        @SerializedName("updatedAt")
        private String updatedAt;

        @SerializedName("userFullName")
        private String userFullName;

        @SerializedName("userType")
        private String userType;

        @SerializedName("organizationName")
        private String organizationName;

        // Getters
        public int getId() {
            return id;
        }

        public int getUserId() {
            return userId;
        }

        public String getTitle() {
            return title;
        }

        public String getDescription() {
            return description;
        }

        public String getLocation() {
            return location;
        }

        public String getPhotoUrl() {
            return photoUrl;
        }

        public String getPhotoFilename() {
            return photoFilename;
        }

        public int getPeopleHelped() {
            return peopleHelped;
        }

        public String getTags() {
            return tags;
        }

        public String getDateShared() {
            return dateShared;
        }

        public boolean isApproved() {
            return isApproved;
        }

        public boolean isPublic() {
            return isPublic;
        }

        public int getLikes() {
            return likes;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public String getUpdatedAt() {
            return updatedAt;
        }

        public String getUserFullName() {
            return userFullName;
        }

        public String getUserType() {
            return userType;
        }

        public String getOrganizationName() {
            return organizationName;
        }
    }
}

