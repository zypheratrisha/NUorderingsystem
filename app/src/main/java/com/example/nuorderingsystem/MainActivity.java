package com.example.nuorderingsystem;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText username, password;
    Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.etUsername);
        password = findViewById(R.id.etPassword);
        loginButton = findViewById(R.id.btnLogin);

        loginButton.setOnClickListener(v -> {

            String user = username.getText().toString().trim();
            String pass = password.getText().toString().trim();

            if (user.isEmpty()) {
                username.setError("Please enter your username");
            } else if (pass.isEmpty()) {
                password.setError("Please enter your password");
            } else {
                Toast.makeText(
                        MainActivity.this,
                        "Welcome to NU Ordering System!",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}