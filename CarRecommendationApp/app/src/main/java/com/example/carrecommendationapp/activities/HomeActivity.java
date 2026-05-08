package com.example.carrecommendationapp.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.example.carrecommendationapp.R;
import com.example.carrecommendationapp.adapters.CarAdapter;
import com.example.carrecommendationapp.adapters.SliderAdapter;
import com.example.carrecommendationapp.models.Car;
import com.example.carrecommendationapp.utils.SampleData;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CarAdapter adapter;
    private List<Car> carList;
    private BottomNavigationView bottomNavigationView;
    private ViewPager2 viewPagerSlider;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        recyclerView = findViewById(R.id.recyclerView);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        viewPagerSlider = findViewById(R.id.viewPagerSlider);
        MaterialButton btnEmiCalc = findViewById(R.id.btnEmiCalc);

        carList = SampleData.getCarList();
        
        // Main RecyclerView setup
        adapter = new CarAdapter(this, carList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Slider Setup (Take top 3 cars for slider)
        List<Car> sliderCars = carList.subList(0, Math.min(carList.size(), 3));
        SliderAdapter sliderAdapter = new SliderAdapter(sliderCars);
        viewPagerSlider.setAdapter(sliderAdapter);

        btnEmiCalc.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, EmiCalculatorActivity.class));
        });

        bottomNavigationView.setSelectedItemId(R.id.nav_home);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) return true;
            if (id == R.id.nav_recommend) {
                startActivity(new Intent(HomeActivity.this, RecommendationActivity.class));
                return true;
            }
            if (id == R.id.nav_favorites) {
                startActivity(new Intent(HomeActivity.this, FavoritesActivity.class));
                return true;
            }
            return false;
        });
    }

    private void filter(String text) {
        List<Car> filteredList = new ArrayList<>();
        for (Car car : carList) {
            if (car.getCarName().toLowerCase().contains(text.toLowerCase()) || 
                car.getBrand().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(car);
            }
        }
        adapter.updateList(filteredList);
    }
}
