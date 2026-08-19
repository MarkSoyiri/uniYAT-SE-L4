package com.hm.uniyat;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class HomeHub extends AppCompatActivity {

    private Button profileBtn;
    private Intent intent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_hub);

        profileBtn = findViewById(R.id.profileBtn);
        profileBtn.setOnClickListener(v -> {
            intent = new Intent(HomeHub.this, ProfileHub.class);
            startActivity(intent);
            finish();
        });

        // Calling custom functions
        int sum = MyNumbers.add(5, 10);
        boolean even = MyEvenNumber.isEven(sum);
        boolean odd = MyEvenNumber.isOdd(sum);
        int squared = MySquare.square(sum);

        Log.d("HomeHub", "Sum: " + sum);
        Log.d("HomeHub", "Is Even: " + even);
        Log.d("HomeHub", "Is Odd: " + odd);
        Log.d("HomeHub", "Squared: " + squared);






    }
}