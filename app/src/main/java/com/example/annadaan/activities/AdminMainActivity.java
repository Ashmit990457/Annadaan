package com.example.annadaan.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.annadaan.R;
import com.example.annadaan.databinding.ActivityAdminMainBinding;
import com.example.annadaan.models.responses.DonationsResponse;
import com.example.annadaan.models.responses.VerificationResponse;
import com.example.annadaan.network.ApiService;
import com.example.annadaan.network.RetrofitClient;
import com.example.annadaan.utils.SessionManager;
import com.example.annadaan.utils.UiUtils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Admin Main Activity
 * Home screen for admin users
 * Matches backend admin endpoints: /api/admin/*
 */
public class AdminMainActivity extends AppCompatActivity {

    private ActivityAdminMainBinding binding;
    private SessionManager sessionManager;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAdminMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize
        sessionManager = SessionManager.getInstance(this);
        apiService = RetrofitClient.getInstance(this).getApiService();

        // Setup toolbar
        setSupportActionBar(binding.toolbar);

        // Load dashboard data
        loadDashboardData();

        // Setup click listeners
        setupClickListeners();
    }

    private void setupClickListeners() {
        binding.verificationCard.setOnClickListener(v -> {
            UiUtils.showToast(this, "Loading verification requests...");
        });

        binding.donationsCard.setOnClickListener(v -> {
            UiUtils.showToast(this, "Loading donations...");
        });

        binding.galleryCard.setOnClickListener(v -> {
            UiUtils.showToast(this, "Loading gallery...");
        });

        binding.listingsCard.setOnClickListener(v -> {
            UiUtils.showToast(this, "Loading all listings...");
        });

        binding.pickupRequestsCard.setOnClickListener(v -> {
            UiUtils.showToast(this, "Loading pickup requests...");
        });
    }

    private void loadDashboardData() {
        showLoading(true);
        loadPendingVerifications();
        loadPendingDonations();
    }

    private void loadPendingVerifications() {
        String token = "Bearer " + sessionManager.getToken();

        apiService.getPendingVerifications(token).enqueue(new Callback<VerificationResponse>() {
            @Override
            public void onResponse(@NonNull Call<VerificationResponse> call,
                                 @NonNull Response<VerificationResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    VerificationResponse verificationResponse = response.body();

                    if (verificationResponse.getUsers() != null) {
                        int count = verificationResponse.getUsers().size();
                        binding.pendingVerificationsCount.setText(String.valueOf(count));
                    }
                } else {
                    binding.pendingVerificationsCount.setText("?
                    if (response.code() == 401) {
                        handleUnauthorized();
                    }
                }
                showLoading(false);
            }

            @Override
            public void onFailure(@NonNull Call<VerificationResponse> call,
                                @NonNull Throwable t) {
                binding.pendingVerificationsCount.setText("?");
                showLoading(false);
                UiUtils.showToast(AdminMainActivity.this,
                    "Failed to load verifications: " + t.getMessage());
            }
        });
    }

    private void loadPendingDonations() {
        String token = "Bearer " + sessionManager.getToken();

        apiService.getDonations(token, 1, 1, false).enqueue(new Callback<DonationsResponse>() {
            @Override
            public void onResponse(@NonNull Call<DonationsResponse> call,
                                 @NonNull Response<DonationsResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    DonationsResponse donationsResponse = response.body();

                    int upiCount = donationsResponse.getUpiDonations() != null ?
                        donationsResponse.getUpiDonations().size() : 0;
                    int itemCount = donationsResponse.getItemDonations() != null ?
                        donationsResponse.getItemDonations().size() : 0;

                    int totalCount = upiCount + itemCount;
                    binding.pendingDonationsCount.setText(String.valueOf(totalCount));
                } else {
                    binding.pendingDonationsCount.setText("?
                    if (response.code() == 401) {
                        handleUnauthorized();
                    }
                }
            }

            @Override
            public void onFailure(@NonNull Call<DonationsResponse> call,
                                @NonNull Throwable t) {
                binding.pendingDonationsCount.setText("?");
                UiUtils.showToast(AdminMainActivity.this,
                    "Failed to load donations: " + t.getMessage());
            }
        });
    }

    private void showLoading(boolean show) {
        binding.progressIndicator.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    private void handleUnauthorized() {
        sessionManager.logout();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_refresh) {
            loadDashboardData();
            return true;
        } else if (id == R.id.action_logout) {
            sessionManager.logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.action_settings) {
            UiUtils.showToast(this, "Settings coming soon");
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
