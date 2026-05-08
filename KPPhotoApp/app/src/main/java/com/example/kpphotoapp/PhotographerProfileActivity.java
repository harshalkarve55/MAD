package com.example.kpphotoapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.kpphotoapp.adapters.PortfolioAdapter;
import com.example.kpphotoapp.models.User;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class PhotographerProfileActivity extends AppCompatActivity {

    private ImageView ivProfileImage;
    private TextView tvPhotographerName, tvRating, tvExperience, tvBio;
    private TextView tvPhone, tvEmail, tvAge, tvBasicPrice, tvStandardPrice, tvPremiumPrice;
    private RecyclerView rvPortfolio;
    private Button btnBookNow;
    private FirebaseFirestore db;
    private String photographerId;
    private User photographer;
    private PortfolioAdapter portfolioAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photographer_profile);

        db = FirebaseFirestore.getInstance();
        photographerId = getIntent().getStringExtra("photographerId");

        initViews();
        loadPhotographerDetails();

        btnBookNow.setOnClickListener(v -> {
            if (photographer != null) {
                Intent intent = new Intent(this, BookingActivity.class);
                intent.putExtra("photographerId", photographerId);
                intent.putExtra("photographerName", photographer.getName());
                startActivity(intent);
            }
        });
    }

    private void initViews() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivProfileImage = findViewById(R.id.ivProfileImage);
        tvPhotographerName = findViewById(R.id.tvPhotographerName);
        tvRating = findViewById(R.id.tvRating);
        tvExperience = findViewById(R.id.tvExperience);
        tvBio = findViewById(R.id.tvBio);
        
        tvPhone = findViewById(R.id.tvPhone);
        tvEmail = findViewById(R.id.tvEmail);
        tvAge = findViewById(R.id.tvAge);
        
        tvBasicPrice = findViewById(R.id.tvBasicPrice);
        tvStandardPrice = findViewById(R.id.tvStandardPrice);
        tvPremiumPrice = findViewById(R.id.tvPremiumPrice);
        
        rvPortfolio = findViewById(R.id.rvPortfolio);
        btnBookNow = findViewById(R.id.btnBookNow);

        rvPortfolio.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
    }

    private void loadPhotographerDetails() {
        if (photographerId == null) return;
        
        db.collection("Users").document(photographerId).get().addOnSuccessListener(documentSnapshot -> {
            photographer = documentSnapshot.toObject(User.class);
            if (photographer != null) {
                updateUI();
            }
        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        });
    }

    private void updateUI() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(photographer.getName());
        }
        tvPhotographerName.setText(photographer.getName());
        tvRating.setText(String.format("⭐ %.1f (%d reviews)", photographer.getRating(), photographer.getReviewCount()));
        tvExperience.setText("Experience: " + (photographer.getExperience() != null ? photographer.getExperience() : "N/A"));
        tvBio.setText(photographer.getBio() != null ? photographer.getBio() : "No details about photography provided.");
        
        tvPhone.setText(photographer.getPhone() != null ? photographer.getPhone() : "N/A");
        tvEmail.setText(photographer.getEmail() != null ? photographer.getEmail() : "N/A");
        tvAge.setText("Age: " + (photographer.getAge() != null ? photographer.getAge() : "N/A"));
        
        tvBasicPrice.setText("₹" + (photographer.getBasePrice() != null ? photographer.getBasePrice() : "0"));
        tvStandardPrice.setText("₹" + (photographer.getStandardPrice() != null ? photographer.getStandardPrice() : "0"));
        tvPremiumPrice.setText("₹" + (photographer.getPremiumPrice() != null ? photographer.getPremiumPrice() : "0"));

        if (photographer.getProfileImageUrl() != null && !photographer.getProfileImageUrl().isEmpty()) {
            Glide.with(this).load(photographer.getProfileImageUrl()).into(ivProfileImage);
        }

        if (photographer.getPortfolioUrls() != null) {
            portfolioAdapter = new PortfolioAdapter(this, photographer.getPortfolioUrls());
            rvPortfolio.setAdapter(portfolioAdapter);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
