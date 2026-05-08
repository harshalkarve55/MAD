package com.example.kpphotoapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.kpphotoapp.PhotographerProfileActivity;
import com.example.kpphotoapp.R;
import com.example.kpphotoapp.models.User;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class PhotographerAdapter extends RecyclerView.Adapter<PhotographerAdapter.ViewHolder> {

    private Context context;
    private List<User> photographerList;

    public PhotographerAdapter(Context context, List<User> photographerList) {
        this.context = context;
        this.photographerList = photographerList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_photographer, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        User photographer = photographerList.get(position);
        holder.tvName.setText(photographer.getName());
        holder.tvLocation.setText(photographer.getPhone()); // Using phone as placeholder for location/contact

        if (photographer.getProfileImageUrl() != null && !photographer.getProfileImageUrl().isEmpty()) {
            Glide.with(context).load(photographer.getProfileImageUrl()).placeholder(R.drawable.ic_launcher_background).into(holder.ivProfile);
        }

        holder.btnView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PhotographerProfileActivity.class);
            intent.putExtra("photographerId", photographer.getUid());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return photographerList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CircleImageView ivProfile;
        TextView tvName, tvExperience, tvLocation;
        Button btnView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProfile = itemView.findViewById(R.id.ivProfile);
            tvName = itemView.findViewById(R.id.tvName);
            tvExperience = itemView.findViewById(R.id.tvExperience);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}
