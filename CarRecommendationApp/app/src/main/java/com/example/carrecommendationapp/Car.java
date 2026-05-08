package com.example.carrecommendationapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "cars")
public class Car implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String price;
    private String fuelType;
    private String mileage;
    private String type;
    private String engine;
    private int minBudget;
    private int maxBudget;
    private String imageUrl;
    private boolean isFavorite;

    public Car(String name, String price, String fuelType, String mileage, String type, String engine, int minBudget, int maxBudget, String imageUrl) {
        this.name = name;
        this.price = price;
        this.fuelType = fuelType;
        this.mileage = mileage;
        this.type = type;
        this.engine = engine;
        this.minBudget = minBudget;
        this.maxBudget = maxBudget;
        this.imageUrl = imageUrl;
        this.isFavorite = false;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }
    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }
    public String getMileage() { return mileage; }
    public void setMileage(String mileage) { this.mileage = mileage; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getEngine() { return engine; }
    public void setEngine(String engine) { this.engine = engine; }
    public int getMinBudget() { return minBudget; }
    public void setMinBudget(int minBudget) { this.minBudget = minBudget; }
    public int getMaxBudget() { return maxBudget; }
    public void setMaxBudget(int maxBudget) { this.maxBudget = maxBudget; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
