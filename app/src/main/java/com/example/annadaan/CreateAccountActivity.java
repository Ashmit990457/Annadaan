package com.example.annadaan;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.ViewPager;

import com.example.annadaan.Adapters.fragmentAdapter;
import com.google.android.material.tabs.TabLayout;

import java.util.Arrays;
import java.util.List;

public class CreateAccountActivity extends AppCompatActivity {

ViewPager viewPager;
TabLayout tabLayout;
    public Bundle vendorBundle = new Bundle();
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_account);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        checkLoginSession();
        viewPager=findViewById(R.id.viewPager2);
        tabLayout=findViewById(R.id.tableLayout2);
        viewPager.setAdapter(new fragmentAdapter(getSupportFragmentManager()));
        tabLayout.setupWithViewPager(viewPager);
    }
    private void checkLoginSession() {
        SharedPreferences sp = getSharedPreferences("session", MODE_PRIVATE);

        boolean isLoggedIn = sp.getBoolean("isLoggedIn", false);

        if(isLoggedIn) {

            Intent intent = new Intent(CreateAccountActivity.this, VendorMain.class);
            startActivity(intent);
            finish();
        }
    }

}