package com.example.carrecommendationapp.models;

import java.io.Serializable;

public class Car implements Serializable {
    private String carId;
    private String carName;
    private String brand;
    private String fuelType;
    private double price; // In Lakhs
    private double mileage;
    private int seatingCapacity;
    private String transmission;
    private String imageUrl;
    private String description;
    private String carType; // SUV, Sedan, Hatchback

    public Car() {}

    public Car(String carId, String carName, String brand, String fuelType, double price, double mileage, int seatingCapacity, String transmission, String imageUrl, String description, String carType) {
        this.carId = carId;
        this.carName = carName;
        this.brand = brand;
        this.fuelType = fuelType;
        this.price = price;
        this.mileage = mileage;
        this.seatingCapacity = seatingCapacity;
        this.transmission = transmission;
        this.imageUrl = imageUrl;
        this.description = description;
        this.carType = carType;
    }

    // Getters and Setters
    public String getCarId() { return carId; }
    public void setCarId(String carId) { this.carId = carId; }

    public String getCarName() { return carName; }
    public void setCarName(String carName) { this.carName = carName; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getMileage() { return mileage; }
    public void setMileage(double mileage) { this.mileage = mileage; }

    public int getSeatingCapacity() { return seatingCapacity; }
    public void setSeatingCapacity(int seatingCapacity) { this.seatingCapacity = seatingCapacity; }

    public String getTransmission() { return transmission; }
    public void setTransmission(String transmission) { this.transmission = transmission; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCarType() { return carType; }
    public void setCarType(String carType) { this.carType = carType; }
}
