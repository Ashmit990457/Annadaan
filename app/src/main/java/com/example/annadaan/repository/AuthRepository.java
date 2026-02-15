package com.example.annadaan.repository;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.annadaan.models.responses.LoginResponse;
import com.example.annadaan.models.responses.RegisterResponse;
import com.example.annadaan.network.ApiService;
import com.example.annadaan.network.RetrofitClient;
import com.example.annadaan.utils.SessionManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Authentication Repository
 * Handles authentication-related API calls
 */
public class AuthRepository {

    private static final String TAG = "AuthRepository";
    private ApiService apiService;
    private SessionManager sessionManager;

    public AuthRepository(Context context) {
        apiService = RetrofitClient.getInstance(context).getApiService();
        sessionManager = SessionManager.getInstance(context);
    }

    /**
     * Login user
     */
    public MutableLiveData<ApiResult<LoginResponse>> login(String email, String password) {
        MutableLiveData<ApiResult<LoginResponse>> result = new MutableLiveData<>();
        result.setValue(ApiResult.loading());

        ApiService.LoginRequest request = new ApiService.LoginRequest(email, password);

        apiService.login(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse loginResponse = response.body();

                    if (loginResponse.isSuccess()) {
                        // Save session
                        sessionManager.createLoginSession(
                                loginResponse.getToken(),
                                loginResponse.getUser()
                        );
                        result.setValue(ApiResult.success(loginResponse));
                    } else {
                        result.setValue(ApiResult.error(loginResponse.getMessage()));
                    }
                } else {
                    String errorMsg = "Login failed";
                    if (response.code() == 401) {
                        errorMsg = "Invalid email or password";
                    } else if (response.code() >= 500) {
                        errorMsg = "Server error. Please try again later";
                    }
                    result.setValue(ApiResult.error(errorMsg));
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Log.e(TAG, "Login failed", t);
                result.setValue(ApiResult.error("Network error: " + t.getMessage()));
            }
        });

        return result;
    }

    /**
     * Register user
     */
    public MutableLiveData<ApiResult<RegisterResponse>> register(ApiService.RegisterRequest request) {
        MutableLiveData<ApiResult<RegisterResponse>> result = new MutableLiveData<>();
        result.setValue(ApiResult.loading());

        apiService.register(request).enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    RegisterResponse registerResponse = response.body();

                    if (registerResponse.isSuccess()) {
                        // Save session
                        sessionManager.createLoginSession(
                                registerResponse.getToken(),
                                registerResponse.getUser()
                        );
                        result.setValue(ApiResult.success(registerResponse));
                    } else {
                        result.setValue(ApiResult.error(registerResponse.getMessage()));
                    }
                } else {
                    String errorMsg = "Registration failed";
                    if (response.code() == 400) {
                        errorMsg = "Invalid input. Please check your details";
                    } else if (response.code() >= 500) {
                        errorMsg = "Server error. Please try again later";
                    }
                    result.setValue(ApiResult.error(errorMsg));
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {
                Log.e(TAG, "Registration failed", t);
                result.setValue(ApiResult.error("Network error: " + t.getMessage()));
            }
        });

        return result;
    }

    /**
     * Logout user
     */
    public void logout() {
        sessionManager.logout();
    }

    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return sessionManager.isLoggedIn();
    }
}

