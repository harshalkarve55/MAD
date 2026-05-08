package com.example.kpphotoapp.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kpphotoapp.R;
import com.example.kpphotoapp.models.Booking;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    private Context context;
    private List<Booking> bookingList;
    private boolean isPhotographer;

    public BookingAdapter(Context context, List<Booking> bookingList, boolean isPhotographer) {
        this.context = context;
        this.bookingList = bookingList;
        this.isPhotographer = isPhotographer;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookingList.get(position);
        holder.tvEventTitle.setText(booking.getEventType());
        holder.tvStatus.setText(booking.getStatus());
        holder.tvDateTime.setText("Date: " + booking.getDate() + " | Time: " + booking.getTime());
        holder.tvBudget.setText("Budget: " + booking.getBudget());

        if (isPhotographer) {
            holder.tvTargetName.setText("From: " + booking.getCustomerName());
            if ("Pending".equals(booking.getStatus())) {
                holder.layoutActions.setVisibility(View.VISIBLE);
            } else {
                holder.layoutActions.setVisibility(View.GONE);
            }
        } else {
            holder.tvTargetName.setText("With: " + booking.getPhotographerName());
            holder.layoutActions.setVisibility(View.GONE);
        }

        // Status color coding
        switch (booking.getStatus()) {
            case "Pending": holder.tvStatus.setBackgroundColor(Color.parseColor("#FFA500")); break; // Orange
            case "Accepted": holder.tvStatus.setBackgroundColor(Color.parseColor("#0000FF")); break; // Blue
            case "Rejected": holder.tvStatus.setBackgroundColor(Color.parseColor("#FF0000")); break; // Red
            case "Completed": holder.tvStatus.setBackgroundColor(Color.parseColor("#008000")); break; // Green
        }

        holder.btnAccept.setOnClickListener(v -> updateBookingStatus(booking, "Accepted"));
        holder.btnReject.setOnClickListener(v -> updateBookingStatus(booking, "Rejected"));
    }

    private void updateBookingStatus(Booking booking, String status) {
        FirebaseFirestore.getInstance().collection("Bookings").document(booking.getBookingId())
                .update("status", status)
                .addOnSuccessListener(aVoid -> {
                    booking.setStatus(status);
                    notifyDataSetChanged();
                    Toast.makeText(context, "Booking " + status, Toast.LENGTH_SHORT).show();
                });
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvEventTitle, tvStatus, tvTargetName, tvDateTime, tvBudget;
        LinearLayout layoutActions;
        Button btnAccept, btnReject;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEventTitle = itemView.findViewById(R.id.tvEventTitle);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvTargetName = itemView.findViewById(R.id.tvTargetName);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            tvBudget = itemView.findViewById(R.id.tvBudget);
            layoutActions = itemView.findViewById(R.id.layoutActions);
            btnAccept = itemView.findViewById(R.id.btnAccept);
            btnReject = itemView.findViewById(R.id.btnReject);
        }
    }
}
