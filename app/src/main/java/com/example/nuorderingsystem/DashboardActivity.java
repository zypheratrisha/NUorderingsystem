package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView txtWelcome;
    RadioGroup foodGroup;
    Button btnViewOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        foodGroup = findViewById(R.id.foodGroup);
        btnViewOrder = findViewById(R.id.btnViewOrder);

        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText("Welcome, " + username + "!");

        final String customer = username;

        btnViewOrder.setOnClickListener(v -> {

            int selectedId = foodGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(
                        DashboardActivity.this,
                        "Please select your food!",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            String food;
            double price;

            if (selectedId == R.id.rbBurger) {
                food = "Burger";
                price = 65.00;

            } else if (selectedId == R.id.rbFries) {
                food = "Fries";
                price = 45.00;

            } else {
                food = "Iced Tea";
                price = 35.00;
            }

            Intent intent = new Intent(
                    DashboardActivity.this,
                    OrderSummaryActivity.class
            );

            intent.putExtra("username", customer);
            intent.putExtra("food", food);
            intent.putExtra("price", price);

            startActivity(intent);
        });
    }
}