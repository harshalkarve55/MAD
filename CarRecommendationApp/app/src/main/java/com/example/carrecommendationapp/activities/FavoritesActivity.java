package com.example.carrecommendationapp.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.carrecommendationapp.R;
import com.example.carrecommendationapp.adapters.CarAdapter;
import com.example.carrecommendationapp.database.DbHelper;
import com.example.carrecommendationapp.models.Car;
import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CarAdapter adapter;
    private DbHelper dbHelper;
    private TextView noFavText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        Toolbar toolbar = findViewById(R.id.favToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("My Favorites");
        }

        recyclerView = findViewById(R.id.favRecyclerView);
        noFavText = findViewById(R.id.noFavText);
        dbHelper = new DbHelper(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        loadFavorites();
    }

    private void loadFavorites() {
        List<Car> favoriteCars = dbHelper.getAllFavorites();
        if (favoriteCars.isEmpty()) {
            noFavText.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            noFavText.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter = new CarAdapter(this, favoriteCars);
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
