package com.example.kpphotoapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kpphotoapp.adapters.PhotographerAdapter;
import com.example.kpphotoapp.models.User;
import com.google.android.material.chip.Chip;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class CustomerDashboardActivity extends AppCompatActivity {

    private RecyclerView rvPhotographers;
    private PhotographerAdapter adapter;
    private List<User> photographerList;
    private List<User> filteredList;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private ProgressBar progressBar;
    private ExtendedFloatingActionButton btnLogout;
    private TextInputEditText etSearch;
    private Chip chipFilterLocation, chipFilterBudget, chipFilterEvent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_dashboard);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        initViews();
        setupRecyclerView();
        setupSearch();
        setupFilters();

        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(CustomerDashboardActivity.this, LoginActivity.class));
            finish();
        });

        loadPhotographers();
    }

    private void initViews() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("KP Photo App - Customer");
        }

        rvPhotographers = findViewById(R.id.rvPhotographers);
        progressBar = findViewById(R.id.progressBar);
        btnLogout = findViewById(R.id.btnLogout);
        etSearch = findViewById(R.id.etSearch);
        chipFilterLocation = findViewById(R.id.chipFilterLocation);
        chipFilterBudget = findViewById(R.id.chipFilterBudget);
        chipFilterEvent = findViewById(R.id.chipFilterEvent);

        // Hide search and filters as requested to only show one photographer (the owner)
        View searchLayout = findViewById(R.id.tilSearch);
        if (searchLayout != null) searchLayout.setVisibility(View.GONE);
        if (chipFilterLocation != null) chipFilterLocation.setVisibility(View.GONE);
        if (chipFilterBudget != null) chipFilterBudget.setVisibility(View.GONE);
        if (chipFilterEvent != null) chipFilterEvent.setVisibility(View.GONE);
    }

    private void setupRecyclerView() {
        rvPhotographers.setLayoutManager(new LinearLayoutManager(this));
        photographerList = new ArrayList<>();
        filteredList = new ArrayList<>();
        adapter = new PhotographerAdapter(this, filteredList);
        rvPhotographers.setAdapter(adapter);
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupFilters() {
        chipFilterLocation.setOnClickListener(v -> {
            Toast.makeText(this, "Location Filter Coming Soon", Toast.LENGTH_SHORT).show();
        });

        chipFilterBudget.setOnClickListener(v -> {
            Toast.makeText(this, "Budget Filter Coming Soon", Toast.LENGTH_SHORT).show();
        });

        chipFilterEvent.setOnClickListener(v -> {
            Toast.makeText(this, "Event Type Filter Coming Soon", Toast.LENGTH_SHORT).show();
        });
    }

    private void filterList(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(photographerList);
        } else {
            String lowerQuery = query.toLowerCase();
            for (User user : photographerList) {
                if (user.getName().toLowerCase().contains(lowerQuery)) {
                    filteredList.add(user);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    private void loadPhotographers() {
        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);
        db.collection("Users")
                .whereEqualTo("role", "Photographer")
                .whereEqualTo("name", "Kartik Patil") // Only show the app owner
                .get()
                .addOnCompleteListener(task -> {
                    if (progressBar != null) progressBar.setVisibility(View.GONE);
                    if (task.isSuccessful()) {
                        photographerList.clear();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            User photographer = document.toObject(User.class);
                            photographerList.add(photographer);
                        }
                        filterList("");
                    } else {
                        Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_logout) {
            mAuth.signOut();
            startActivity(new Intent(CustomerDashboardActivity.this, LoginActivity.class));
            finish();
            return true;
        } else if (id == R.id.menu_my_bookings) {
            startActivity(new Intent(CustomerDashboardActivity.this, MyBookingsActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
