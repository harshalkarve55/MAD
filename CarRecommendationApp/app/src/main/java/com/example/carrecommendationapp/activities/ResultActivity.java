package com.example.carrecommendationapp.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.carrecommendationapp.R;
import com.example.carrecommendationapp.adapters.CarAdapter;
import com.example.carrecommendationapp.models.Car;
import com.example.carrecommendationapp.utils.SampleData;
import java.util.ArrayList;
import java.util.List;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Recommendations");
        }

        RecyclerView recyclerView = findViewById(R.id.resultRecyclerView);
        TextView resultStatus = findViewById(R.id.resultStatus);

        double budget = getIntent().getDoubleExtra("budget", 15.0);
        double minMileage = getIntent().getDoubleExtra("minMileage", 0.0);
        String fuelType = getIntent().getStringExtra("fuelType");
        String carType = getIntent().getStringExtra("carType");
        int capacity = getIntent().getIntExtra("capacity", 5);

        List<Car> allCars = SampleData.getCarList();
        List<Car> recommendedCars = new ArrayList<>();

        for (Car car : allCars) {
            // Recommendation Logic:
            // 1. Within budget
            // 2. Matching car type
            // 3. Matching fuel type
            // 4. Sufficient seating capacity
            // 5. Above minimum mileage
            if (car.getPrice() <= budget &&
                car.getCarType().equalsIgnoreCase(carType) &&
                car.getFuelType().equalsIgnoreCase(fuelType) &&
                car.getSeatingCapacity() >= capacity &&
                car.getMileage() >= minMileage) {
                recommendedCars.add(car);
            }
        }

        // Relaxed criteria if no exact match (dropping mileage and fuel type first)
        if (recommendedCars.isEmpty()) {
            for (Car car : allCars) {
                if (car.getPrice() <= budget && 
                    car.getCarType().equalsIgnoreCase(carType) && 
                    car.getSeatingCapacity() >= capacity) {
                    recommendedCars.add(car);
                }
            }
        }

        if (recommendedCars.isEmpty()) {
            resultStatus.setText("No exact matches found, here are some alternatives within your budget:");
            for (Car car : allCars) {
                if (car.getPrice() <= budget) {
                    recommendedCars.add(car);
                }
            }
        }

        if (recommendedCars.isEmpty()) {
            resultStatus.setText("No cars found within this budget.");
        } else {
            resultStatus.setText(recommendedCars.size() + " cars found for you");
        }

        CarAdapter adapter = new CarAdapter(this, recommendedCars);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
