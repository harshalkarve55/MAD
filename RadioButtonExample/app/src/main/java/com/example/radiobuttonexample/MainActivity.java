package com.example.radiobuttonexample;

import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup radioGroup;
    RadioButton radioButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Step 1: Connect RadioGroup
        radioGroup = findViewById(R.id.radioGroup);

        // Step 2: Set listener
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {

            radioButton = findViewById(checkedId);

            Toast.makeText(MainActivity.this,
                    "Selected: " + radioButton.getText(),
                    Toast.LENGTH_SHORT).show();
        });
    }
}
