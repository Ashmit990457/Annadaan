package com.example.annadaan.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.annadaan.databinding.ActivityLoginBinding;
import com.example.annadaan.utils.SessionManager;
import com.example.annadaan.utils.UiUtils;
import com.example.annadaan.utils.ValidationUtils;
import com.example.annadaan.viewmodel.AuthViewModel;
import com.google.android.material.snackbar.Snackbar;

/**
 * Login Activity
 * Material 3 design with MVVM architecture
 */
public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private AuthViewModel authViewModel;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Check if already logged in
        sessionManager = SessionManager.getInstance(this);
        if (sessionManager.isLoggedIn()) {
            navigateToHome();
            return;
        }

        // Setup view binding
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize ViewModel
        authViewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        // Setup observers
        setupObservers();

        // Setup click listeners
        setupClickListeners();
    }

    private void setupObservers() {
        // Observe login result
        authViewModel.getLoginResult().observe(this, result -> {
            if (result == null) return;

            if (result.isLoading()) {
                showLoading(true);
            } else if (result.isSuccess()) {
                showLoading(false);
                UiUtils.showToast(this, "Login successful!");
                navigateToHome();
            } else if (result.isError()) {
                showLoading(false);
                showError(result.getMessage());
            }
        });

        // Observe validation errors
        authViewModel.getValidationError().observe(this, error -> {
            if (error != null) {
                showError(error);
            }
        });
    }

    private void setupClickListeners() {
        // Login button
        binding.loginButton.setOnClickListener(v -> {
            UiUtils.hideKeyboard(this);
            performLogin();
        });

        // Sign up button
        binding.signUpButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegisterActivity.class);
            startActivity(intent);
        });

        // Forgot password button
        binding.forgotPasswordButton.setOnClickListener(v -> {
            UiUtils.showToast(this, "Forgot password feature coming soon");
        });
    }

    private void performLogin() {
        String email = binding.emailEditText.getText().toString().trim();
        String password = binding.passwordEditText.getText().toString().trim();

        // Clear previous errors
        binding.emailInputLayout.setError(null);
        binding.passwordInputLayout.setError(null);

        // Validate email
        String emailError = ValidationUtils.validateEmail(email);
        if (emailError != null) {
            binding.emailInputLayout.setError(emailError);
            binding.emailEditText.requestFocus();
            return;
        }

        // Validate password
        String passwordError = ValidationUtils.validatePassword(password);
        if (passwordError != null) {
            binding.passwordInputLayout.setError(passwordError);
            binding.passwordEditText.requestFocus();
            return;
        }

        // Perform login
        authViewModel.login(email, password);
    }

    private void showLoading(boolean show) {
        binding.progressIndicator.setVisibility(show ? View.VISIBLE : View.GONE);
        binding.loginButton.setEnabled(!show);
        binding.emailEditText.setEnabled(!show);
        binding.passwordEditText.setEnabled(!show);
    }

    private void showError(String message) {
        Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_LONG)
                .setBackgroundTint(getColor(com.example.annadaan.R.color.md_theme_light_error))
                .show();
    }

    private void navigateToHome() {
        Intent intent;
        if (sessionManager.isVendor()) {
            intent = new Intent(this, VendorMainActivity.class);
        } else if (sessionManager.isNgo()) {
            intent = new Intent(this, NgoMainActivity.class);
        } else {
            intent = new Intent(this, AdminMainActivity.class);
        }
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}

