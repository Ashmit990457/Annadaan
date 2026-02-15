package com.example.annadaan.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.annadaan.models.responses.ApiResponse;
import com.example.annadaan.models.responses.FoodListingsResponse;
import com.example.annadaan.repository.ApiResult;
import com.example.annadaan.repository.FoodRepository;
import com.example.annadaan.utils.ValidationUtils;

/**
 * Food ViewModel
 * Manages food listing-related UI data and business logic
 */
public class FoodViewModel extends AndroidViewModel {

    private FoodRepository foodRepository;
    private MutableLiveData<ApiResult<FoodListingsResponse>> listingsResult;
    private MutableLiveData<ApiResult<ApiResponse>> createListingResult;
    private MutableLiveData<String> validationError;

    public FoodViewModel(@NonNull Application application) {
        super(application);
        foodRepository = new FoodRepository(application);
        listingsResult = new MutableLiveData<>();
        createListingResult = new MutableLiveData<>();
        validationError = new MutableLiveData<>();
    }

    /**
     * Load food listings
     */
    public void loadListings() {
        LiveData<ApiResult<FoodListingsResponse>> result = foodRepository.getListings();
        listingsResult.setValue(result.getValue());

        result.observeForever(apiResult -> {
            listingsResult.setValue(apiResult);
        });
    }

    /**
     * Create new food listing
     */
    public void createListing(String title, String description, String foodType,
                             String quantity, String expiryDate, String pickupLocation,
                             String contactInfo) {

        // Validate inputs
        String titleError = ValidationUtils.validateRequired(title, "Title");
        if (titleError != null) {
            validationError.setValue(titleError);
            return;
        }

        String descError = ValidationUtils.validateRequired(description, "Description");
        if (descError != null) {
            validationError.setValue(descError);
            return;
        }

        String quantityError = ValidationUtils.validateRequired(quantity, "Quantity");
        if (quantityError != null) {
            validationError.setValue(quantityError);
            return;
        }

        String expiryError = ValidationUtils.validateRequired(expiryDate, "Expiry date");
        if (expiryError != null) {
            validationError.setValue(expiryError);
            return;
        }

        String locationError = ValidationUtils.validateRequired(pickupLocation, "Pickup location");
        if (locationError != null) {
            validationError.setValue(locationError);
            return;
        }

        // Call repository
        LiveData<ApiResult<ApiResponse>> result = foodRepository.createListing(
                title, description, foodType, quantity, expiryDate, pickupLocation, contactInfo
        );
        createListingResult.setValue(result.getValue());

        result.observeForever(apiResult -> {
            createListingResult.setValue(apiResult);
        });
    }

    /**
     * Refresh listings
     */
    public void refreshListings() {
        loadListings();
    }

    // Getters for LiveData
    public LiveData<ApiResult<FoodListingsResponse>> getListingsResult() {
        return listingsResult;
    }

    public LiveData<ApiResult<ApiResponse>> getCreateListingResult() {
        return createListingResult;
    }

    public LiveData<String> getValidationError() {
        return validationError;
    }
}

