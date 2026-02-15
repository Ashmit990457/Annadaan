package com.example.annadaan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.annadaan.NgoMainBottomFragments.NgoAllAccepted;
import com.example.annadaan.NgoMainBottomFragments.Ngohome;
import com.example.annadaan.NgoMainBottomFragments.Ngoprofile;
import com.example.annadaan.VendorMainBottomFragments.AddFoodFragment;
import com.example.annadaan.VendorMainBottomFragments.AllSharingFragment;
import com.example.annadaan.VendorMainBottomFragments.HomeFragment;
import com.example.annadaan.VendorMainBottomFragments.ProfileFragment;
import com.example.annadaan.databinding.ActivityNgoMainBinding;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class NgoMain extends AppCompatActivity {
ActivityNgoMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityNgoMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setSupportActionBar(binding.toolbar);
        Fragmentstransition();
    }
    private void Fragmentstransition() {

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation1);
        bottomNav.setSelectedItemId(R.id.home1);
        bottomNav.setOnItemSelectedListener(navListener);

        Fragment selectedFragment = new Ngohome();

        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container1,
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
            Intent intent=new Intent(NgoMain.this,MainActivity.class);
            startActivity(intent);

        }

        return super.onOptionsItemSelected(item);
    }
    private NavigationBarView.OnItemSelectedListener navListener =
            item -> {
                int itemId = item.getItemId(); /* obtain the selected item ID from your source */
                Fragment selectedFragment = null;

                if (itemId == R.id.home1) {
                    selectedFragment = new Ngohome();
                } else if (itemId == R.id.profile1) {
                    // Handle the profile case
                    selectedFragment = new Ngoprofile();

                }
                else if (itemId == R.id.Recived1) {
                    // Handle the profile case
                    selectedFragment = new NgoAllAccepted();

                } else {
                    selectedFragment = new Ngohome();
                }
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container1, selectedFragment).commit();
                return true;
            };
}