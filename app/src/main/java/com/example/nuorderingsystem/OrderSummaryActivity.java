package com.example.nuorderingsystem;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    TextView txtFood, txtPrice, txtCustomer;
    Button btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        txtFood = findViewById(R.id.txtFood);
        txtPrice = findViewById(R.id.txtPrice);
        txtCustomer = findViewById(R.id.txtCustomer);
        btnShare = findViewById(R.id.btnShare);

        String food = getIntent().getStringExtra("food");
        String username = getIntent().getStringExtra("username");
        double price = getIntent().getDoubleExtra("price", 0.0);

        txtFood.setText(food);
        txtPrice.setText(String.format("Price: ₱%.2f", price));
        txtCustomer.setText("Customer: " + username);

        btnShare.setOnClickListener(v -> {

            String orderDetails =
                    "NU ORDERING SYSTEM\n\n" +
                            "Order: " + food + "\n" +
                            String.format("Price: ₱%.2f\n", price) +
                            "Customer: " + username;

            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, orderDetails);

            startActivity(Intent.createChooser(
                    share, "Share Order"
            ));
        });
    }
}