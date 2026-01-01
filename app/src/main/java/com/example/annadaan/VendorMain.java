package com.example.annadaan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.annadaan.VendorMainBottomFragments.AddFoodFragment;
import com.example.annadaan.VendorMainBottomFragments.AllSharingFragment;
import com.example.annadaan.VendorMainBottomFragments.HomeFragment;
import com.example.annadaan.VendorMainBottomFragments.ProfileFragment;
import com.example.annadaan.databinding.ActivityVendorMainBinding;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class VendorMain extends AppCompatActivity {
ActivityVendorMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityVendorMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Fragmentstransition();
        setSupportActionBar(binding.toolbar);


    }

    private void Fragmentstransition() {

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.home);
        bottomNav.setOnItemSelectedListener(navListener);

        Fragment selectedFragment = new HomeFragment();

        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                selectedFragment).commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarmenu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId()==R.id.logout){
            SharedPreferences sp = getSharedPreferences("session", MODE_PRIVATE);
            sp.edit().clear().apply();
            Intent intent=new Intent(VendorMain.this,MainActivity.class);
            startActivity(intent);

        }


        return super.onOptionsItemSelected(item);
    }
    private NavigationBarView.OnItemSelectedListener navListener =
            item -> {
                int itemId = item.getItemId(); /* obtain the selected item ID from your source */
                Fragment selectedFragment = null;

                if (itemId == R.id.home) {
                    selectedFragment = new HomeFragment();
                } else if (itemId == R.id.add) {
                    selectedFragment = new AddFoodFragment();
                } else if (itemId == R.id.profile) {
                    // Handle the profile case
                    selectedFragment = new ProfileFragment();

                }
                else if (itemId == R.id.shared) {
                    // Handle the profile case
                    selectedFragment = new AllSharingFragment();

                } else {
                    selectedFragment = new HomeFragment();
                }
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, selectedFragment).commit();
                return true;
            };
}
