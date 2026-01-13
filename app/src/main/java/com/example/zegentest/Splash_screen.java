package com.example.zegentest;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.SharedPreferences;

public class Splash_screen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.splash_screen);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);

                Intent intent;
                if (prefs.getBoolean("loggedIn", false)) {
                    intent = new Intent(Splash_screen.this, MainActivity.class);
                } else {
                    intent = new Intent(Splash_screen.this, LoginActivity.class);
                }

                startActivity(intent);
                finish();
            }
        },2000);
    }
}