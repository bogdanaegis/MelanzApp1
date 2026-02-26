package com.example.melanzapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etName = findViewById(R.id.etPartyName);
        Spinner spinner = findViewById(R.id.spinnerDrink);
        CheckBox cbPizza = findViewById(R.id.cbPizza);
        TextView tvStatus = findViewById(R.id.tvStatus);
        Button btn = findViewById(R.id.btnCalculate);

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        tvStatus.setText("Status: MELANŻ POTWIERDZONY! 🔥");
                    } else {
                        tvStatus.setText("Status: Odwołano. 😢");
                    }
                }
        );

        btn.setOnClickListener(v -> {
            String name = etName.getText().toString();
            if(name.isEmpty()) {
                etName.setError("Wpisz nazwę!");
                return;
            }

            Intent intent = new Intent(this, SummaryActivity.class);
            intent.putExtra("PARTY", name);
            intent.putExtra("DRINK", spinner.getSelectedItem().toString());
            intent.putExtra("PIZZA", cbPizza.isChecked());
            launcher.launch(intent);
        });
    }
}