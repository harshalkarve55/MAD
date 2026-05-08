package com.example.carrecommendationapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import java.io.Serializable;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Database in background
        CarRepository repository = new CarRepository(this);
        repository.initializeDatabaseIfNeeded();

        // Get Started Button
        Button btnGetStarted = findViewById(R.id.btnGetStarted);
        if (btnGetStarted != null) {
            btnGetStarted.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, RecommendationActivity.class);
                startActivity(intent);
            });
        }

        // Favorites Button
        Button btnFavorites = findViewById(R.id.btnFavorites);
        if (btnFavorites != null) {
            btnFavorites.setOnClickListener(v -> {
                repository.getFavoriteCars(favCars -> {
                    runOnUiThread(() -> {
                        Intent intent = new Intent(MainActivity.this, CarListActivity.class);
                        intent.putExtra("RECOMMENDED_CARS", (Serializable) favCars);
                        intent.putExtra("IS_FAVORITES_VIEW", true);
                        startActivity(intent);
                    });
                });
            });
        }
    }
}
