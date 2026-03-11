package com.example.annadaan.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.annadaan.models.responses.LoginResponse;
import com.example.annadaan.models.responses.RegisterResponse;
import com.example.annadaan.network.ApiService;
import com.example.annadaan.repository.ApiResult;
import com.example.annadaan.repository.AuthRepository;
import com.example.annadaan.utils.ValidationUtils;

/**
 * Authentication ViewModel
 * Manages authentication-related UI data and business logic
 */
public class AuthViewModel extends AndroidViewModel {

    private AuthRepository authRepository;
    private MutableLiveData<ApiResult<LoginResponse>> loginResult;
    private MutableLiveData<ApiResult<RegisterResponse>> registerResult;
    private MutableLiveData<String> validationError;

    public AuthViewModel(@NonNull Application application) {
        super(application);
        authRepository = new AuthRepository(application);
        loginResult = new MutableLiveData<>();
        registerResult = new MutableLiveData<>();
        validationError = new MutableLiveData<>();
    }

    /**
     * Login user
     */
    public void login(String email, String password) {
        // Validate inputs
        String emailError = ValidationUtils.validateEmail(email);
        if (emailError != null) {
            validationError.setValue(emailError);
            return;
        }

        String passwordError = ValidationUtils.validatePassword(password);
        if (passwordError != null) {
            validationError.setValue(passwordError);
            return;
        }

        // Sanitize inputs
        email = ValidationUtils.sanitizeEmail(email);

        // Call repository
        LiveData<ApiResult<LoginResponse>> result = authRepository.login(email, password);
        loginResult.setValue(result.getValue());

        // Observe result
        result.observeForever(apiResult -> {
            loginResult.setValue(apiResult);
        });
    }

    /**
     * Register user
     */
    public void register(String email, String password, String name, String role, String phone,
                        String address, String businessName, String businessType,
                        String businessDescription, String organizationName,
                        String registrationNumber, String focusArea) {

        // Validate required fields
        String emailError = ValidationUtils.validateEmail(email);
        if (emailError != null) {
            validationError.setValue(emailError);
            return;
        }

        String passwordError = ValidationUtils.validatePassword(password);
        if (passwordError != null) {
            validationError.setValue(passwordError);
            return;
        }

        String nameError = ValidationUtils.validateRequired(name, "Name");
        if (nameError != null) {
            validationError.setValue(nameError);
            return;
        }

        String phoneError = ValidationUtils.validatePhone(phone);
        if (phoneError != null) {
            validationError.setValue(phoneError);
            return;
        }

        if (ValidationUtils.isEmpty(role)) {
            validationError.setValue("Please select account type");
            return;
        }

        // Sanitize inputs
        email = ValidationUtils.sanitizeEmail(email);
        phone = ValidationUtils.sanitizePhone(phone);

        // Create request
        ApiService.RegisterRequest request = new ApiService.RegisterRequest(
                email, password, name, role, phone
        );

        request.setAddress(address);

        if ("vendor".equals(role)) {
            request.setBusinessName(businessName);
            request.setBusinessType(businessType);
            request.setBusinessDescription(businessDescription);
        } else if ("ngo".equals(role)) {
            request.setOrganizationName(organizationName);
            request.setRegistrationNumber(registrationNumber);
            request.setFocusArea(focusArea);
        }

        // Call repository
        LiveData<ApiResult<RegisterResponse>> result = authRepository.register(request);
        registerResult.setValue(result.getValue());

        // Observe result
        result.observeForever(apiResult -> {
            registerResult.setValue(apiResult);
        });
    }

    /**
     * Logout user
     */
    public void logout() {
        authRepository.logout();
    }

    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return authRepository.isLoggedIn();
    }

    // Getters for LiveData
    public LiveData<ApiResult<LoginResponse>> getLoginResult() {
        return loginResult;
    }

    public LiveData<ApiResult<RegisterResponse>> getRegisterResult() {
        return registerResult;
    }

    public LiveData<String> getValidationError() {
        return validationError;
    }
}

