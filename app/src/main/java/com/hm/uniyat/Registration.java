package com.hm.uniyat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;


public class Registration extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private EditText emailInput,passwordInput, confirmPasswordInput;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);

        mAuth = FirebaseAuth.getInstance();

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput);
        registerButton = findViewById(R.id.registerBtn);

        registerButton.setOnClickListener(v -> registerUser());

    }

    private void registerUser(){
        String email = emailInput.getText().toString();
        String password = passwordInput.getText().toString();
        String confirmPassword = confirmPasswordInput.getText().toString();

        if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(Registration.this, "Please fill all information to register", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!confirmPassword.equals(password)) {
            Toast.makeText(Registration.this, "Password does not match", Toast.LENGTH_SHORT).show();
            return;
        }

        mAuth.createUserWithEmailAndPassword(email,password).addOnCompleteListener(this,task -> {
            if (task.isSuccessful()){
                Toast.makeText(Registration.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                mAuth.getCurrentUser().sendEmailVerification().addOnCompleteListener(this, task1 -> {
                    if (task.isSuccessful()) {

                        Toast.makeText(Registration.this, "Verification email sent", Toast.LENGTH_SHORT).show();
                    }
                });
                startActivity(new Intent(Registration.this, Login.class));
                finish();
            } else {
                Toast.makeText(Registration.this, "Registration Failed"+ task.getException(), Toast.LENGTH_SHORT).show();
            }
        });

    }
}