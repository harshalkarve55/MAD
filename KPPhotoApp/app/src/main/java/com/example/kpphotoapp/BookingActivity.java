package com.example.kpphotoapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.kpphotoapp.models.Booking;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Calendar;
import java.util.UUID;

public class BookingActivity extends AppCompatActivity {

    private String photographerId, photographerName;
    private TextInputEditText etDate, etTime, etEventType, etBudget;
    private Button btnConfirmBooking;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        photographerId = getIntent().getStringExtra("photographerId");
        photographerName = getIntent().getStringExtra("photographerName");

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        TextView tvPhotographerName = findViewById(R.id.tvPhotographerName);
        tvPhotographerName.setText("Booking with: " + photographerName);

        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        etEventType = findViewById(R.id.etEventType);
        etBudget = findViewById(R.id.etBudget);
        btnConfirmBooking = findViewById(R.id.btnConfirmBooking);

        etDate.setOnClickListener(v -> showDatePicker());
        etTime.setOnClickListener(v -> showTimePicker());

        btnConfirmBooking.setOnClickListener(v -> submitBooking());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            etDate.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();
        TimePickerDialog timePickerDialog = new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            etTime.setText(hourOfDay + ":" + String.format("%02d", minute));
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true);
        timePickerDialog.show();
    }

    private void submitBooking() {
        String date = etDate.getText().toString().trim();
        String time = etTime.getText().toString().trim();
        String eventType = etEventType.getText().toString().trim();
        String budget = etBudget.getText().toString().trim();

        if (TextUtils.isEmpty(date) || TextUtils.isEmpty(time) || TextUtils.isEmpty(eventType) || TextUtils.isEmpty(budget)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String bookingId = UUID.randomUUID().toString();
        String customerId = mAuth.getCurrentUser().getUid();

        Booking booking = new Booking(bookingId, customerId, photographerId, date, time, eventType, budget, "Pending");
        booking.setPhotographerName(photographerName);
        
        // Fetch current user name for the photographer to see
        db.collection("Users").document(customerId).get().addOnSuccessListener(documentSnapshot -> {
            if (documentSnapshot.exists()) {
                booking.setCustomerName(documentSnapshot.getString("name"));
                saveBooking(booking);
            }
        });
    }

    private void saveBooking(Booking booking) {
        db.collection("Bookings").document(booking.getBookingId()).set(booking)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(BookingActivity.this, "Booking request sent!", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(BookingActivity.this, "Failed to send request", Toast.LENGTH_SHORT).show());
    }
}
