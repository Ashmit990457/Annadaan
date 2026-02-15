package com.example.annadaan.ApiResponse;



import java.util.List;

public class AcceptedFoodNgoResponse {

    private String status;
    private List<AcceptedFoodNgoModel> data;

    public String getStatus() {
        return status;
    }

    public List<AcceptedFoodNgoModel> getData() {
        return data;
    }
}
