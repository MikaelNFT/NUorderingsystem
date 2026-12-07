package com.limpo.nuorderingsystem;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);
        TextView txtWelcome = findViewById(R.id.txtWelcome);

        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");
        RadioGroup rgFood = findViewById(R.id.rgFood);
        Button btnShare = findViewById(R.id.btnShare);
        String customer = username;

        btnShare.setOnClickListener(v -> {
            int selectedId = rgFood.getCheckedRadioButtonId();
            String food;

            if (selectedId == R.id.rbBurger) {
                food = "Burger (₱65)";
            } else if (selectedId == R.id.rbFries) {
                food = "Fries (₱45)";
            } else if (selectedId == R.id.rbIcedTea) {
                food = "Iced Tea (₱35)";
            } else {
                Toast.makeText(DashboardActivity.this, "Please choose a food first", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, "My order: " + food + "\nCustomer: " + customer);
            startActivity(Intent.createChooser(share, "Share Order"));
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}