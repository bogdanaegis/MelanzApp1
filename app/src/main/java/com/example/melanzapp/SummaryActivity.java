package com.example.melanzapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        String party = getIntent().getStringExtra("PARTY");
        String drink = getIntent().getStringExtra("DRINK");
        boolean pizza = getIntent().getBooleanExtra("PIZZA", false);

        TextView tv = findViewById(R.id.tvSummaryText);
        tv.setText("Impreza: " + party + "\nDrink: " + drink + "\nPizza: " + (pizza ? "TAK" : "NIE"));

        findViewById(R.id.btnConfirm).setOnClickListener(v -> {
            setResult(RESULT_OK);
            finish();
        });

        findViewById(R.id.btnCancel).setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }
}