package com.example.annadaan.repository;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.annadaan.models.responses.ApiResponse;
import com.example.annadaan.models.responses.FoodListingsResponse;
import com.example.annadaan.network.ApiService;
import com.example.annadaan.network.RetrofitClient;
import com.example.annadaan.utils.SessionManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Food Repository
 * Handles food listing-related API calls
 */
public class FoodRepository {

    private static final String TAG = "FoodRepository";
    private ApiService apiService;
    private SessionManager sessionManager;

    public FoodRepository(Context context) {
        apiService = RetrofitClient.getInstance(context).getApiService();
        sessionManager = SessionManager.getInstance(context);
    }

    /**
     * Get all food listings
     */
    public MutableLiveData<ApiResult<FoodListingsResponse>> getListings() {
        MutableLiveData<ApiResult<FoodListingsResponse>> result = new MutableLiveData<>();
        result.setValue(ApiResult.loading());

        String token = sessionManager.getToken();
        String authHeader = token != null ? "Bearer " + token : null;

        apiService.getListings(authHeader).enqueue(new Callback<FoodListingsResponse>() {
            @Override
            public void onResponse(Call<FoodListingsResponse> call, Response<FoodListingsResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(ApiResult.success(response.body()));
                } else {
                    String errorMsg = "Failed to fetch listings";
                    if (response.code() == 401) {
                        errorMsg = "Unauthorized. Please login again";
                    }
                    result.setValue(ApiResult.error(errorMsg));
                }
            }

            @Override
            public void onFailure(Call<FoodListingsResponse> call, Throwable t) {
                Log.e(TAG, "Failed to fetch listings", t);
                result.setValue(ApiResult.error("Network error: " + t.getMessage()));
            }
        });

        return result;
    }

    /**
     * Create new food listing
     */
    public MutableLiveData<ApiResult<ApiResponse>> createListing(
            String title, String description, String foodType,
            String quantity, String expiryDate, String pickupLocation,
            String contactInfo) {

        MutableLiveData<ApiResult<ApiResponse>> result = new MutableLiveData<>();
        result.setValue(ApiResult.loading());

        String token = sessionManager.getToken();
        String authHeader = "Bearer " + token;

        ApiService.CreateListingRequest request = new ApiService.CreateListingRequest(
                title, description, foodType, quantity, expiryDate, pickupLocation, contactInfo
        );

        apiService.createListing(authHeader, request).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();

                    if (apiResponse.isSuccess()) {
                        result.setValue(ApiResult.success(apiResponse));
                    } else {
                        result.setValue(ApiResult.error(apiResponse.getMessage()));
                    }
                } else {
                    String errorMsg = "Failed to create listing";
                    if (response.code() == 401) {
                        errorMsg = "Unauthorized. Please login again";
                    }
                    result.setValue(ApiResult.error(errorMsg));
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Log.e(TAG, "Failed to create listing", t);
                result.setValue(ApiResult.error("Network error: " + t.getMessage()));
            }
        });

        return result;
    }
}

