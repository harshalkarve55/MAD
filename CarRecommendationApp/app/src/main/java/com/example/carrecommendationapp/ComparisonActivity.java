package com.example.carrecommendationapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.List;

public class ComparisonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparison);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.comparison_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        LinearLayout layoutComparison = findViewById(R.id.layoutComparison);
        List<Car> carsToCompare = (List<Car>) getIntent().getSerializableExtra("COMPARE_LIST");

        if (carsToCompare != null) {
            for (Car car : carsToCompare) {
                addCarToComparison(layoutComparison, car);
            }
        }
    }

    private void addCarToComparison(LinearLayout container, Car car) {
        View view = LayoutInflater.from(this).inflate(R.layout.item_comparison_column, container, false);

        ImageView ivCar = view.findViewById(R.id.ivCarImage);
        TextView tvName = view.findViewById(R.id.tvName);
        TextView tvPrice = view.findViewById(R.id.tvPrice);
        TextView tvFuel = view.findViewById(R.id.tvFuel);
        TextView tvMileage = view.findViewById(R.id.tvMileage);
        TextView tvEngine = view.findViewById(R.id.tvEngine);
        TextView tvType = view.findViewById(R.id.tvType);

        Glide.with(this).load(car.getImageUrl()).placeholder(R.drawable.ic_car).into(ivCar);
        tvName.setText(car.getName());
        tvPrice.setText(car.getPrice());
        tvFuel.setText(car.getFuelType());
        tvMileage.setText(car.getMileage());
        tvEngine.setText(car.getEngine());
        tvType.setText(car.getType());

        container.addView(view);
    }
}
