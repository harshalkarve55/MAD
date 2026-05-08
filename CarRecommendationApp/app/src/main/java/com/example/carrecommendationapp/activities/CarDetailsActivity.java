package com.example.carrecommendationapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;
import com.example.carrecommendationapp.R;
import com.example.carrecommendationapp.database.DbHelper;
import com.example.carrecommendationapp.models.Car;
import com.google.android.material.button.MaterialButton;

public class CarDetailsActivity extends AppCompatActivity {

    private Car car;
    private DbHelper dbHelper;
    private ImageButton btnFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_details);

        car = (Car) getIntent().getSerializableExtra("car");
        dbHelper = new DbHelper(this);

        Toolbar toolbar = findViewById(R.id.detailsToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }

        ImageView carImage = findViewById(R.id.detailsImage);
        TextView carName = findViewById(R.id.detailsName);
        TextView carBrand = findViewById(R.id.detailsBrand);
        TextView carPrice = findViewById(R.id.detailsPrice);
        TextView carFuel = findViewById(R.id.detailsFuel);
        TextView carMileage = findViewById(R.id.detailsMileage);
        TextView carCapacity = findViewById(R.id.detailsCapacity);
        TextView carTransmission = findViewById(R.id.detailsTransmission);
        TextView carDescription = findViewById(R.id.detailsDescription);
        btnFavorite = findViewById(R.id.btnFavorite);
        MaterialButton btnShare = findViewById(R.id.btnShare);

        if (car != null) {
            Glide.with(this).load(car.getImageUrl()).into(carImage);
            carName.setText(car.getCarName());
            carBrand.setText(car.getBrand());
            carPrice.setText("₹ " + car.getPrice() + " Lakh");
            carFuel.setText(car.getFuelType());
            carMileage.setText(car.getMileage() + " kmpl");
            carCapacity.setText(car.getSeatingCapacity() + " Seater");
            carTransmission.setText(car.getTransmission());
            carDescription.setText(car.getDescription());

            updateFavoriteIcon();
        }

        btnFavorite.setOnClickListener(v -> {
            if (dbHelper.isFavorite(car.getCarId())) {
                dbHelper.removeFavorite(car.getCarId());
                Toast.makeText(this, "Removed from Favorites", Toast.LENGTH_SHORT).show();
            } else {
                dbHelper.addFavorite(car);
                Toast.makeText(this, "Added to Favorites", Toast.LENGTH_SHORT).show();
            }
            updateFavoriteIcon();
        });

        btnShare.setOnClickListener(v -> {
            String shareText = "Check out this car: " + car.getCarName() + " by " + car.getBrand() + 
                               "\nPrice: ₹" + car.getPrice() + " Lakh" +
                               "\nFuel: " + car.getFuelType() +
                               "\nMileage: " + car.getMileage() + " kmpl";
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });
    }

    private void updateFavoriteIcon() {
        if (dbHelper.isFavorite(car.getCarId())) {
            btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
