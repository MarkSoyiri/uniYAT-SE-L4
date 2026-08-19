package com.hm.uniyat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileHub extends AppCompatActivity {

    private Button homeBtn;
    private Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile_hub);

        homeBtn = findViewById(R.id.homeBtn);
        homeBtn.setOnClickListener(v ->{
            intent = new Intent(ProfileHub.this, HomeHub.class);
            startActivity(intent);
            finish();

        });
    }
}