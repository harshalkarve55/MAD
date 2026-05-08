package com.example.carrecommendationapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import androidx.activity.EdgeToEdge;
import com.google.android.material.button.MaterialButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class RecommendationActivity extends AppCompatActivity {

    private AutoCompleteTextView spinnerBudget, spinnerFuel, spinnerType;
    private MaterialButton btnGetRecommendations;
    private CarRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendation);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.recommendation_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        repository = new CarRepository(this);

        spinnerBudget = findViewById(R.id.spinnerBudget);
        spinnerFuel = findViewById(R.id.spinnerFuel);
        spinnerType = findViewById(R.id.spinnerType);
        btnGetRecommendations = findViewById(R.id.btnGetRecommendations);

        setupDropdowns();

        btnGetRecommendations.setOnClickListener(v -> recommendCars());
    }

    private void setupDropdowns() {
        String[] budgets = {"Any", "₹0–5 Lakh", "₹5–10 Lakh", "₹10–20 Lakh", "₹20–40 Lakh", "₹40+ Lakh"};
        String[] fuels = {"Any", "Petrol", "Diesel", "CNG", "Electric", "Hybrid"};
        String[] types = {"Any", "Hatchback", "Sedan", "SUV"};

        spinnerBudget.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, budgets));
        spinnerFuel.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, fuels));
        spinnerType.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, types));
        
        spinnerBudget.setText(budgets[0], false);
        spinnerFuel.setText(fuels[0], false);
        spinnerType.setText(types[0], false);
    }

    private void recommendCars() {
        String selectedBudget = spinnerBudget.getText().toString();
        String selectedFuel = spinnerFuel.getText().toString();
        String selectedType = spinnerType.getText().toString();

        repository.getAllCars(allCars -> {
            List<Car> recommendedCars = new ArrayList<>();

            for (Car car : allCars) {
                boolean matchesBudget = true;
                if (!selectedBudget.equals("Any")) {
                    int min = 0, max = 200;
                    if (selectedBudget.equals("₹0–5 Lakh")) { min = 0; max = 5; }
                    else if (selectedBudget.equals("₹5–10 Lakh")) { min = 5; max = 10; }
                    else if (selectedBudget.equals("₹10–20 Lakh")) { min = 10; max = 20; }
                    else if (selectedBudget.equals("₹20–40 Lakh")) { min = 20; max = 40; }
                    else if (selectedBudget.equals("₹40+ Lakh")) { min = 40; max = 200; }
                    
                    matchesBudget = (car.getMinBudget() < max && car.getMaxBudget() >= min);
                }

                boolean matchesFuel = selectedFuel.equals("Any") || car.getFuelType().contains(selectedFuel);
                boolean matchesType = selectedType.equals("Any") || car.getType().equalsIgnoreCase(selectedType);

                if (matchesBudget && matchesFuel && matchesType) {
                    recommendedCars.add(car);
                }
            }

            runOnUiThread(() -> {
                Intent intent = new Intent(RecommendationActivity.this, CarListActivity.class);
                intent.putExtra("RECOMMENDED_CARS", (Serializable) recommendedCars);
                startActivity(intent);
            });
        });
    }
}
