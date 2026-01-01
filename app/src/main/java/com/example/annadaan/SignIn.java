package com.example.annadaan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.annadaan.ApiResponse.siginngoresponse;
import com.example.annadaan.ApiResponse.siginresponse;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;
import com.example.annadaan.databinding.ActivitySignInBinding;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class SignIn extends AppCompatActivity {

    private ActivitySignInBinding binding;
    private Apiinterface apiinterface;
    private String selectedText = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivitySignInBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        checkAutoLogin();   // ✅ AUTO LOGIN FIRST

        setupCheckBoxes();

        binding.next.setOnClickListener(v -> loginUser());
    }

    // ================= AUTO LOGIN =================
    private void checkAutoLogin() {
        SharedPreferences sp = getSharedPreferences("session", MODE_PRIVATE);

        if (!sp.getBoolean("isLoggedIn", false)) return;

        String userType = sp.getString("user_type", "");

        if ("vendor".equals(userType)) {
            startActivity(new Intent(this, VendorMain.class));
            finish();
        } else if ("ngo".equals(userType)) {
            startActivity(new Intent(this, NgoMain.class));
            finish();
        }
    }

    // ================= CHECKBOX LOGIC =================
    private void setupCheckBoxes() {
        CheckBox vendor = binding.checkBox;
        CheckBox ngo = binding.checkBox2;

        CheckBox[] boxes = {vendor, ngo};

        for (CheckBox cb : boxes) {
            cb.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    for (CheckBox other : boxes) {
                        if (other != cb) other.setChecked(false);
                    }
                    selectedText = cb.getText().toString();
                }
            });
        }
    }

    // ================= LOGIN =================
    private void loginUser() {

        if (selectedText == null) {
            Toast.makeText(this, "Please select account type", Toast.LENGTH_SHORT).show();
            return;
        }

        String email = binding.email.getText().toString().trim();
        String password = binding.password.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email and Password required", Toast.LENGTH_SHORT).show();
            return;
        }

        Retrofit retrofit = Retrofitinstance.getInstance();
        apiinterface = retrofit.create(Apiinterface.class);

        if ("Vendor Account".equals(selectedText)) {
            vendorLogin(email, password);
        } else if ("Ngo Account".equals(selectedText)) {
            ngoLogin(email, password);
        }
    }

    // ================= VENDOR LOGIN =================
    private void vendorLogin(String email, String password) {

        apiinterface.Vendorsignin(email, password)
                .enqueue(new Callback<siginresponse>() {
                    @Override
                    public void onResponse(Call<siginresponse> call,
                                           Response<siginresponse> response) {

                        if (response != null && response.body() != null
                                && "success".equals(response.body().getStatus())) {

                            int vendorId = response.body().getVendor_id();

                            SharedPreferences sp =
                                    getSharedPreferences("session", MODE_PRIVATE);
                            sp.edit()
                                    .putBoolean("isLoggedIn", true)
                                    .putInt("vendor_id", vendorId)
                                    .putString("user_type", "vendor")
                                    .apply();

                            startActivity(new Intent(SignIn.this, VendorMain.class));
                            finish();

                        } else {
                            Toast.makeText(SignIn.this,
                                    "Invalid Vendor Credentials",
                                    Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<siginresponse> call, Throwable t) {
                        Toast.makeText(SignIn.this,
                                t.getLocalizedMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    // ================= NGO LOGIN =================
    private void ngoLogin(String email, String password) {

        apiinterface.Ngosignin(email, password)
                .enqueue(new Callback<siginngoresponse>() {
                    @Override
                    public void onResponse(Call<siginngoresponse> call,
                                           Response<siginngoresponse> response) {

                        if (response != null && response.body() != null
                                && "success".equals(response.body().getStatus())) {

                            int ngoId = response.body().getNgo_id();

                            SharedPreferences sp =
                                    getSharedPreferences("session", MODE_PRIVATE);
                            sp.edit()
                                    .putBoolean("isLoggedIn", true)
                                    .putInt("ngo_id", ngoId)
                                    .putString("user_type", "ngo")
                                    .apply();

                            startActivity(new Intent(SignIn.this, NgoMain.class));
                            finish();

                        } else {
                            Toast.makeText(SignIn.this,
                                    "Invalid NGO Credentials",
                                    Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<siginngoresponse> call, Throwable t) {
                        Toast.makeText(SignIn.this,
                                t.getLocalizedMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}
