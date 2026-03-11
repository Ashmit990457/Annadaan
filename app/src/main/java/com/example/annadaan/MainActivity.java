package com.example.annadaan;

import android.app.ActivityOptions;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.transition.Fade;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.material.card.MaterialCardView;

import com.example.annadaan.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
Button provider,Ngo_shel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        Fade fade = new Fade();
        fade.setDuration(300);

        getWindow().setExitTransition(fade);
        getWindow().setReenterTransition(fade);
        binding=ActivityMainBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());
        SharedPreferences sp=getSharedPreferences("session",MODE_PRIVATE);
        initalization();
        cardanimation();

        provider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int ngoId = sp.getInt("ngo_id", -1);
                if(ngoId!=-1){
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Already Signed In")
                            .setMessage("You are already signed in with a Ngo account. To continue with an Vendor account, please sign out from the NGO account first.")
                            .setPositiveButton("OK", null)
                            .show();

                } else
                {
                Intent intent = new Intent(MainActivity.this, CreateAccountActivity.class);
                startActivity(intent);
            }
            }
        });
        Ngo_shel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
int vendorid=sp.getInt("vendor_id",-1);
                if(vendorid!=-1){
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Already Signed In")
                            .setMessage("You are already signed in with a Vendor account. To continue with an NGO account, please sign out from the Vendor account first.")
                            .setPositiveButton("OK", null)
                            .show();

                } else
                {
                    Intent intent = new Intent(MainActivity.this, CreateAccountActivity2.class);
                    startActivity(intent);
                }
            }
        });


    }

    private void initalization() {
        provider=findViewById(R.id.provider);
        Ngo_shel=findViewById(R.id.receiver);
    }

    private void cardanimation() {
        MaterialCardView backcard=findViewById(R.id.back_card);
        ObjectAnimator animator=ObjectAnimator.ofFloat(backcard,"translationX",0f,30f);
        animator.setDuration(2000);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.REVERSE);
        animator.start();
    }

}