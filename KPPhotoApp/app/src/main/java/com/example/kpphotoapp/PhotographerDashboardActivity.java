package com.example.kpphotoapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kpphotoapp.adapters.BookingAdapter;
import com.example.kpphotoapp.models.Booking;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PhotographerDashboardActivity extends AppCompatActivity {

    private TextView tvTotalBookings, tvPendingBookings;
    private RecyclerView rvRequests;
    private BookingAdapter adapter;
    private List<Booking> bookingList;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private FirebaseStorage storage;
    private StorageReference storageReference;
    private ExtendedFloatingActionButton btnLogout;
    private Button btnUploadPhotos;

    private static final int PICK_IMAGE_REQUEST = 71;
    private Uri filePath;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photographer_dashboard);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();
        storageReference = storage.getReference();

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("KP Photo App - Photographer");
        }

        tvTotalBookings = findViewById(R.id.tvTotalBookings);
        tvPendingBookings = findViewById(R.id.tvPendingBookings);
        rvRequests = findViewById(R.id.rvRequests);
        btnLogout = findViewById(R.id.btnLogout);
        btnUploadPhotos = findViewById(R.id.btnUploadPhotos);
        
        rvRequests.setLayoutManager(new LinearLayoutManager(this));
        bookingList = new ArrayList<>();
        adapter = new BookingAdapter(this, bookingList, true);
        rvRequests.setAdapter(adapter);

        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(PhotographerDashboardActivity.this, LoginActivity.class));
            finish();
        });

        btnUploadPhotos.setOnClickListener(v -> chooseImage());

        loadDashboardData();
    }

    private void chooseImage() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            filePath = data.getData();
            uploadImage();
        }
    }

    private void uploadImage() {
        if (filePath != null) {
            Toast.makeText(this, "Uploading...", Toast.LENGTH_SHORT).show();
            StorageReference ref = storageReference.child("portfolio/" + UUID.randomUUID().toString());
            ref.putFile(filePath)
                    .addOnSuccessListener(taskSnapshot -> ref.getDownloadUrl().addOnSuccessListener(uri -> {
                        saveImageUrlToFirestore(uri.toString());
                    }))
                    .addOnFailureListener(e -> Toast.makeText(PhotographerDashboardActivity.this, "Failed " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }
    }

    private void saveImageUrlToFirestore(String url) {
        String uid = mAuth.getCurrentUser().getUid();
        db.collection("Users").document(uid)
                .update("portfolioUrls", FieldValue.arrayUnion(url))
                .addOnSuccessListener(aVoid -> Toast.makeText(PhotographerDashboardActivity.this, "Uploaded and added to portfolio!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(PhotographerDashboardActivity.this, "Failed to update portfolio: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void loadDashboardData() {
        if (mAuth.getCurrentUser() == null) return;
        String photographerId = mAuth.getCurrentUser().getUid();
        
        db.collection("Bookings")
                .whereEqualTo("photographerId", photographerId)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        Toast.makeText(this, "Error loading data", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (value != null) {
                        bookingList.clear();
                        int total = value.size();
                        int pending = 0;
                        for (QueryDocumentSnapshot doc : value) {
                            Booking booking = doc.toObject(Booking.class);
                            bookingList.add(booking);
                            if ("Pending".equals(booking.getStatus())) {
                                pending++;
                            }
                        }
                        tvTotalBookings.setText(String.valueOf(total));
                        tvPendingBookings.setText(String.valueOf(pending));
                        adapter.notifyDataSetChanged();
                    }
                });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.photographer_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_logout) {
            mAuth.signOut();
            startActivity(new Intent(PhotographerDashboardActivity.this, LoginActivity.class));
            finish();
            return true;
        } else if (id == R.id.menu_profile) {
            // TODO: Navigate to Profile Management
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
