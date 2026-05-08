package com.example.carrecommendationapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {

    private List<Car> carList;
    private OnCarInteractionListener listener;
    private List<Car> compareList = new ArrayList<>();

    public interface OnCarInteractionListener {
        void onCarClick(Car car);
        void onFavoriteToggle(Car car);
    }

    public CarAdapter(List<Car> carList, OnCarInteractionListener listener) {
        this.carList = carList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        Car car = carList.get(position);
        holder.tvName.setText(car.getName());
        holder.tvPrice.setText(car.getPrice());
        holder.tvFuel.setText(car.getFuelType());

        Glide.with(holder.itemView.getContext())
                .load(car.getImageUrl())
                .placeholder(R.drawable.ic_car)
                .into(holder.ivCarImage);

        holder.ivFavorite.setImageResource(car.isFavorite() ? android.R.drawable.btn_star_big_on : android.R.drawable.btn_star_big_off);

        holder.itemView.setOnClickListener(v -> listener.onCarClick(car));
        
        holder.ivFavorite.setOnClickListener(v -> {
            car.setFavorite(!car.isFavorite());
            listener.onFavoriteToggle(car);
            notifyItemChanged(position);
        });

        holder.cbCompare.setOnCheckedChangeListener(null);
        holder.cbCompare.setChecked(compareList.contains(car));
        holder.cbCompare.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                if (!compareList.contains(car)) compareList.add(car);
            } else {
                compareList.remove(car);
            }
        });
    }

    @Override
    public int getItemCount() {
        return carList != null ? carList.size() : 0;
    }

    public List<Car> getCompareList() {
        return compareList;
    }

    public void updateList(List<Car> newList) {
        this.carList = newList;
        notifyDataSetChanged();
    }

    static class CarViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPrice, tvFuel;
        ImageView ivCarImage, ivFavorite;
        CheckBox cbCompare;

        public CarViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvCarName);
            tvPrice = itemView.findViewById(R.id.tvCarPrice);
            tvFuel = itemView.findViewById(R.id.tvCarFuel);
            ivCarImage = itemView.findViewById(R.id.ivCarImage);
            ivFavorite = itemView.findViewById(R.id.ivFavorite);
            cbCompare = itemView.findViewById(R.id.cbCompare);
        }
    }
}
