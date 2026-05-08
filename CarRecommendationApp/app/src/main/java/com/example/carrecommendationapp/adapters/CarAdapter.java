package com.example.carrecommendationapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.carrecommendationapp.R;
import com.example.carrecommendationapp.activities.CarDetailsActivity;
import com.example.carrecommendationapp.models.Car;
import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {

    private Context context;
    private List<Car> carList;

    public CarAdapter(Context context, List<Car> carList) {
        this.context = context;
        this.carList = carList;
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        Car car = carList.get(position);
        holder.carName.setText(car.getCarName());
        holder.carBrand.setText(car.getBrand());
        holder.carPrice.setText("₹ " + car.getPrice() + " Lakh");
        holder.carFuelType.setText(car.getFuelType());
        holder.carMileage.setText(car.getMileage() + " kmpl");
        holder.carCapacity.setText(car.getSeatingCapacity() + " Seater");

        Glide.with(context)
                .load(car.getImageUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.carImage);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, CarDetailsActivity.class);
            intent.putExtra("car", car);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return carList.size();
    }

    public void updateList(List<Car> newList) {
        this.carList = newList;
        notifyDataSetChanged();
    }

    public static class CarViewHolder extends RecyclerView.ViewHolder {
        ImageView carImage;
        TextView carName, carBrand, carPrice, carFuelType, carMileage, carCapacity;

        public CarViewHolder(@NonNull View itemView) {
            super(itemView);
            carImage = itemView.findViewById(R.id.carImage);
            carName = itemView.findViewById(R.id.carName);
            carBrand = itemView.findViewById(R.id.carBrand);
            carPrice = itemView.findViewById(R.id.carPrice);
            carFuelType = itemView.findViewById(R.id.carFuelType);
            carMileage = itemView.findViewById(R.id.carMileage);
            carCapacity = itemView.findViewById(R.id.carCapacity);
        }
    }
}
