package com.example.carrecommendationapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.carrecommendationapp.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.slider.Slider;
import android.widget.RadioButton;

public class RecommendationActivity extends AppCompatActivity {

    private Slider budgetSlider, mileageSlider;
    private TextView budgetValue, mileageValue;
    private ChipGroup fuelTypeGroup, carTypeGroup;
    private RadioButton radio5, radio7;
    private MaterialButton btnGetRecommendations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendation);

        budgetSlider = findViewById(R.id.budgetSlider);
        budgetValue = findViewById(R.id.budgetValue);
        mileageSlider = findViewById(R.id.mileageSlider);
        mileageValue = findViewById(R.id.mileageValue);
        fuelTypeGroup = findViewById(R.id.fuelTypeGroup);
        carTypeGroup = findViewById(R.id.carTypeGroup);
        radio5 = findViewById(R.id.radio5);
        radio7 = findViewById(R.id.radio7);
        btnGetRecommendations = findViewById(R.id.btnGetRecommendations);

        budgetSlider.addOnChangeListener((slider, value, fromUser) -> {
            budgetValue.setText("₹ " + (int)value + " Lakh");
        });

        mileageSlider.addOnChangeListener((slider, value, fromUser) -> {
            mileageValue.setText((int)value + " kmpl");
        });

        btnGetRecommendations.setOnClickListener(v -> {
            double budget = budgetSlider.getValue();
            double minMileage = mileageSlider.getValue();
            
            int selectedFuelId = fuelTypeGroup.getCheckedChipId();
            Chip fuelChip = findViewById(selectedFuelId);
            String fuelType = fuelChip != null ? fuelChip.getText().toString() : "Petrol";

            int selectedTypeId = carTypeGroup.getCheckedChipId();
            Chip typeChip = findViewById(selectedTypeId);
            String carType = typeChip != null ? typeChip.getText().toString() : "SUV";

            int capacity = radio7.isChecked() ? 7 : 5;

            Intent intent = new Intent(RecommendationActivity.this, ResultActivity.class);
            intent.putExtra("budget", budget);
            intent.putExtra("minMileage", minMileage);
            intent.putExtra("fuelType", fuelType);
            intent.putExtra("carType", carType);
            intent.putExtra("capacity", capacity);
            startActivity(intent);
        });
    }
}
