package com.example.annadaan.ApiResponse;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AcceptedFoodDataArray {

    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private List<AcceptedFoodModel> data;

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public List<AcceptedFoodModel> getData() {
        return data;
    }
}
