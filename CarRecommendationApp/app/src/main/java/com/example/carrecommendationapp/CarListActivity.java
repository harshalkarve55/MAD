package com.example.carrecommendationapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CarListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CarAdapter adapter;
    private List<Car> fullList;
    private CarRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_list);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.car_list_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        repository = new CarRepository(this);
        fullList = (List<Car>) getIntent().getSerializableExtra("RECOMMENDED_CARS");
        if (fullList == null) fullList = new ArrayList<>();

        boolean isFavoritesView = getIntent().getBooleanExtra("IS_FAVORITES_VIEW", false);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        if (isFavoritesView) {
            toolbar.setTitle("My Favorites");
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.recyclerViewCars);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CarAdapter(fullList, new CarAdapter.OnCarInteractionListener() {
            @Override
            public void onCarClick(Car car) {
                Intent intent = new Intent(CarListActivity.this, CarDetailActivity.class);
                intent.putExtra("CAR_DETAIL", car);
                startActivity(intent);
            }

            @Override
            public void onFavoriteToggle(Car car) {
                repository.updateCar(car);
                Toast.makeText(CarListActivity.this, car.isFavorite() ? "Added to Favorites" : "Removed from Favorites", Toast.LENGTH_SHORT).show();
                if (isFavoritesView && !car.isFavorite()) {
                    List<Car> currentList = new ArrayList<>(fullList);
                    currentList.remove(car);
                    fullList = currentList;
                    adapter.updateList(fullList);
                }
            }
        });
        recyclerView.setAdapter(adapter);

        // Search Implementation
        TextInputEditText etSearch = findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Comparison FAB
        ExtendedFloatingActionButton fabCompare = findViewById(R.id.fabCompare);
        fabCompare.setOnClickListener(v -> {
            List<Car> selectedCars = adapter.getCompareList();
            if (selectedCars.size() < 2) {
                Toast.makeText(this, "Select at least 2 cars to compare", Toast.LENGTH_SHORT).show();
            } else if (selectedCars.size() > 3) {
                Toast.makeText(this, "Select maximum 3 cars", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(CarListActivity.this, ComparisonActivity.class);
                intent.putExtra("COMPARE_LIST", (Serializable) selectedCars);
                startActivity(intent);
            }
        });
    }

    private void filter(String text) {
        List<Car> filteredList = new ArrayList<>();
        for (Car car : fullList) {
            if (car.getName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(car);
            }
        }
        adapter.updateList(filteredList);
    }
}
