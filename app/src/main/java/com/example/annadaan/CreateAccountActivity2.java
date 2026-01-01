package com.example.annadaan;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.transition.Fade;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.ViewPager;

import com.example.annadaan.Adapters.ngoFragmentAdapter;
import com.google.android.material.tabs.TabLayout;

import java.util.Arrays;
import java.util.List;

public class CreateAccountActivity2 extends AppCompatActivity {

TabLayout tabLayout;
public Bundle bundle=new Bundle();
ViewPager viewPager;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_create_account2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


checkLoginSession();
        viewPager=findViewById(R.id.viewPager2);
        tabLayout=findViewById(R.id.tableLayout2);
        viewPager.setAdapter(new ngoFragmentAdapter(getSupportFragmentManager()));
        tabLayout.setupWithViewPager(viewPager);

    }
    private void checkLoginSession() {
        SharedPreferences sp = getSharedPreferences("session", MODE_PRIVATE);

        boolean isLoggedIn = sp.getBoolean("isLoggedIn", false);
        int vendorId = sp.getInt("vendor_id", -1);
        if(vendorId!=-1){
            return;
        }
        else if (isLoggedIn) {
            Intent intent=new Intent(CreateAccountActivity2.this,NgoMain.class);
            startActivity(intent);
finish();        }
    }

}