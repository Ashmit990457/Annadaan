package com.example.annadaan.models.responses;

import com.example.annadaan.models.PickupRequest;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Pickup Requests Response Model
 * Response from GET /api/pickup-requests
 */
public class PickupRequestsResponse {

    @SerializedName("requests")
    private List<PickupRequest> requests;

    @SerializedName("message")
    private String message;

    @SerializedName("success")
    private boolean success;

    // Constructors
    public PickupRequestsResponse() {}

    // Getters and Setters
    public List<PickupRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<PickupRequest> requests) {
        this.requests = requests;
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

