package com.example.carrecommendationapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

public class CarDetailActivity extends AppCompatActivity {

    private Car car;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detail_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        car = (Car) getIntent().getSerializableExtra("CAR_DETAIL");

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
        getSupportActionBar().setDisplayShowTitleEnabled(false);

        if (car != null) {
            ImageView ivDetailImage = findViewById(R.id.ivDetailLogo);
            TextView tvName = findViewById(R.id.tvDetailName);
            TextView tvPrice = findViewById(R.id.tvDetailPrice);
            TextView tvFuel = findViewById(R.id.tvDetailFuel);
            TextView tvMileage = findViewById(R.id.tvDetailMileage);
            TextView tvEngine = findViewById(R.id.tvDetailEngine);
            TextView tvType = findViewById(R.id.tvDetailType);

            tvName.setText(car.getName());
            tvPrice.setText(car.getPrice());
            tvFuel.setText(car.getFuelType());
            tvMileage.setText(car.getMileage());
            tvEngine.setText(car.getEngine());
            tvType.setText(car.getType());

            Glide.with(this)
                    .load(car.getImageUrl())
                    .placeholder(R.drawable.ic_car)
                    .into(ivDetailImage);
        }
    }
}
