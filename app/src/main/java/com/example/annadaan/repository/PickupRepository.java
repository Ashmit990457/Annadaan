package com.example.annadaan.repository;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.annadaan.models.responses.ApiResponse;
import com.example.annadaan.models.responses.PickupRequestsResponse;
import com.example.annadaan.network.ApiService;
import com.example.annadaan.network.RetrofitClient;
import com.example.annadaan.utils.SessionManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Pickup Repository
 * Handles pickup request-related API calls
 */
public class PickupRepository {

    private static final String TAG = "PickupRepository";
    private ApiService apiService;
    private SessionManager sessionManager;

    public PickupRepository(Context context) {
        apiService = RetrofitClient.getInstance(context).getApiService();
        sessionManager = SessionManager.getInstance(context);
    }

    /**
     * Get all pickup requests
     */
    public MutableLiveData<ApiResult<PickupRequestsResponse>> getPickupRequests() {
        MutableLiveData<ApiResult<PickupRequestsResponse>> result = new MutableLiveData<>();
        result.setValue(ApiResult.loading());

        String token = sessionManager.getToken();
        String authHeader = "Bearer " + token;

        apiService.getPickupRequests(authHeader).enqueue(new Callback<PickupRequestsResponse>() {
            @Override
            public void onResponse(Call<PickupRequestsResponse> call, Response<PickupRequestsResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(ApiResult.success(response.body()));
                } else {
                    String errorMsg = "Failed to fetch pickup requests";
                    if (response.code() == 401) {
                        errorMsg = "Unauthorized. Please login again";
                    }
                    result.setValue(ApiResult.error(errorMsg));
                }
            }

            @Override
            public void onFailure(Call<PickupRequestsResponse> call, Throwable t) {
                Log.e(TAG, "Failed to fetch pickup requests", t);
                result.setValue(ApiResult.error("Network error: " + t.getMessage()));
            }
        });

        return result;
    }

    /**
     * Create pickup request
     */
    public MutableLiveData<ApiResult<ApiResponse>> createPickupRequest(
            int listingId, String message, String requestedPickupTime) {

        MutableLiveData<ApiResult<ApiResponse>> result = new MutableLiveData<>();
        result.setValue(ApiResult.loading());

        String token = sessionManager.getToken();
        String authHeader = "Bearer " + token;

        ApiService.CreatePickupRequest request = new ApiService.CreatePickupRequest(
                listingId, message, requestedPickupTime
        );

        apiService.createPickupRequest(authHeader, request).enqueue(new Callback<ApiResponse>() {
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
                    String errorMsg = "Failed to create pickup request";
                    if (response.code() == 401) {
                        errorMsg = "Unauthorized. Please login again";
                    }
                    result.setValue(ApiResult.error(errorMsg));
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Log.e(TAG, "Failed to create pickup request", t);
                result.setValue(ApiResult.error("Network error: " + t.getMessage()));
            }
        });

        return result;
    }
}

