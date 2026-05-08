package com.example.carrecommendationapp;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CarRepository {
    private final CarDao carDao;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    public CarRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        carDao = db.carDao();
    }

    public void initializeDatabaseIfNeeded() {
        executorService.execute(() -> {
            if (carDao.getCount() == 0) {
                carDao.insertAll(getInitialData());
            }
        });
    }

    public interface CarCallback {
        void onResult(List<Car> cars);
    }

    public void getAllCars(CarCallback callback) {
        executorService.execute(() -> {
            List<Car> cars = carDao.getAllCars();
            callback.onResult(cars);
        });
    }

    public void getFavoriteCars(CarCallback callback) {
        executorService.execute(() -> {
            List<Car> cars = carDao.getFavoriteCars();
            callback.onResult(cars);
        });
    }

    public void updateCar(Car car) {
        executorService.execute(() -> carDao.updateCar(car));
    }

    private List<Car> getInitialData() {
        List<Car> cars = new ArrayList<>();
        String img = "https://images.unsplash.com/photo-1494976388531-d1058494cdd8?auto=format&fit=crop&q=80&w=400";

        // Hatchback (1–15)
        cars.add(new Car("Maruti Suzuki Swift", "₹6–9 Lakh", "Petrol/CNG", "22 km/l", "Hatchback", "1.2L DualJet", 5, 10, img));
        cars.add(new Car("Hyundai i20", "₹7–11 Lakh", "Petrol", "20 km/l", "Hatchback", "1.2L Kappa", 5, 15, img));
        cars.add(new Car("Tata Tiago", "₹5–8 Lakh", "Petrol", "19 km/l", "Hatchback", "1.2L Revotron", 5, 10, img));
        cars.add(new Car("Maruti Suzuki Baleno", "₹6–9 Lakh", "Petrol", "22 km/l", "Hatchback", "1.2L DualJet", 5, 10, img));
        cars.add(new Car("Maruti Suzuki Wagon R", "₹5–7 Lakh", "Petrol/CNG", "23 km/l", "Hatchback", "1.2L K-Series", 5, 10, img));
        cars.add(new Car("Renault Kwid", "₹4–6 Lakh", "Petrol", "21 km/l", "Hatchback", "1.0L SCe", 0, 10, img));
        cars.add(new Car("Tata Altroz", "₹6–10 Lakh", "Petrol/Diesel", "19–23 km/l", "Hatchback", "1.2L Petrol", 5, 10, img));
        cars.add(new Car("Hyundai Grand i10 Nios", "₹6–8 Lakh", "Petrol/CNG", "20 km/l", "Hatchback", "1.2L Kappa", 5, 10, img));
        cars.add(new Car("Maruti Suzuki Celerio", "₹5–7 Lakh", "Petrol/CNG", "25 km/l", "Hatchback", "1.0L K10C", 5, 10, img));
        cars.add(new Car("Datsun GO", "₹4–6 Lakh", "Petrol", "19 km/l", "Hatchback", "1.2L Petrol", 0, 10, img));
        cars.add(new Car("Toyota Glanza", "₹7–10 Lakh", "Petrol", "22 km/l", "Hatchback", "1.2L Petrol", 5, 10, img));
        cars.add(new Car("Honda Jazz", "₹8–10 Lakh", "Petrol", "17 km/l", "Hatchback", "1.2L i-VTEC", 5, 15, img));
        cars.add(new Car("Citroen C3", "₹6–9 Lakh", "Petrol", "19 km/l", "Hatchback", "1.2L PureTech", 5, 10, img));
        cars.add(new Car("Maruti Alto K10", "₹4–6 Lakh", "Petrol/CNG", "24 km/l", "Hatchback", "1.0L K10C", 0, 10, img));
        cars.add(new Car("Tata Indica", "₹3–5 Lakh", "Diesel", "18 km/l", "Hatchback", "1.4L Diesel", 0, 5, img));

        // Sedan (16–30)
        cars.add(new Car("Honda Amaze", "₹8–11 Lakh", "Petrol/Diesel", "18–24 km/l", "Sedan", "1.2L i-VTEC", 5, 15, img));
        cars.add(new Car("Maruti Suzuki Dzire", "₹7–10 Lakh", "Petrol/CNG", "22–31 km/l", "Sedan", "1.2L DualJet", 5, 10, img));
        cars.add(new Car("Hyundai Aura", "₹6–9 Lakh", "Petrol/CNG", "20–28 km/l", "Sedan", "1.2L Kappa", 5, 10, img));
        cars.add(new Car("Honda City", "₹11–15 Lakh", "Petrol/Hybrid", "18–27 km/l", "Sedan", "1.5L i-VTEC", 10, 20, img));
        cars.add(new Car("Skoda Slavia", "₹10–16 Lakh", "Petrol", "18–20 km/l", "Sedan", "1.0L TSI", 10, 20, img));
        cars.add(new Car("Volkswagen Virtus", "₹11–17 Lakh", "Petrol", "18–19 km/l", "Sedan", "1.0L TSI", 10, 20, img));
        cars.add(new Car("Toyota Camry", "₹45L+", "Hybrid", "23 km/l", "Sedan", "2.5L Hybrid", 40, 60, img));
        cars.add(new Car("Skoda Rapid", "₹9–13 Lakh", "Petrol", "17 km/l", "Sedan", "1.0L TSI", 5, 15, img));
        cars.add(new Car("Hyundai Verna", "₹10–17 Lakh", "Petrol/Diesel", "18–25 km/l", "Sedan", "1.5L Petrol", 10, 20, img));
        cars.add(new Car("Tata Tigor", "₹6–9 Lakh", "Petrol/CNG", "19–26 km/l", "Sedan", "1.2L Revotron", 5, 10, img));
        cars.add(new Car("Nissan Sunny", "₹8–11 Lakh", "Petrol/Diesel", "17–22 km/l", "Sedan", "1.5L Petrol", 5, 15, img));
        cars.add(new Car("Fiat Linea", "₹9–12 Lakh", "Diesel", "20 km/l", "Sedan", "1.3L Multijet", 5, 15, img));
        cars.add(new Car("Toyota Yaris", "₹9–14 Lakh", "Petrol", "17 km/l", "Sedan", "1.5L Petrol", 5, 15, img));
        cars.add(new Car("BMW 3 Series", "₹50L+", "Petrol/Diesel", "16–20 km/l", "Sedan", "2.0L Turbo", 50, 100, img));
        cars.add(new Car("Audi A4", "₹45L+", "Petrol", "17 km/l", "Sedan", "2.0L TFSI", 40, 80, img));

        // SUV (31–50)
        cars.add(new Car("Hyundai Creta", "₹11–20 Lakh", "Petrol/Diesel", "17–21 km/l", "SUV", "1.5L Petrol", 10, 20, img));
        cars.add(new Car("Tata Nexon", "₹10–18 Lakh", "Petrol/Diesel", "17–24 km/l", "SUV", "1.2L Turbo", 10, 20, img));
        cars.add(new Car("Kia Seltos", "₹11–20 Lakh", "Petrol/Diesel", "16–20 km/l", "SUV", "1.5L Petrol", 10, 20, img));
        cars.add(new Car("Mahindra Scorpio-N", "₹14–25 Lakh", "Petrol/Diesel", "15–18 km/l", "SUV", "2.0L Petrol", 10, 30, img));
        cars.add(new Car("Mahindra Thar", "₹11–18 Lakh", "Petrol/Diesel", "15 km/l", "SUV", "2.0L Petrol", 10, 20, img));
        cars.add(new Car("Tata Punch", "₹6–10 Lakh", "Petrol/CNG", "20 km/l", "SUV", "1.2L Revotron", 5, 10, img));
        cars.add(new Car("Nissan Magnite", "₹6–11 Lakh", "Petrol", "17–20 km/l", "SUV", "1.0L Turbo", 5, 15, img));
        cars.add(new Car("Renault Kiger", "₹6–11 Lakh", "Petrol", "18–20 km/l", "SUV", "1.0L Turbo", 5, 15, img));
        cars.add(new Car("Toyota Fortuner", "₹35–50 Lakh", "Diesel/Petrol", "10–14 km/l", "SUV", "2.8L Diesel", 30, 60, img));
        cars.add(new Car("MG Hector", "₹14–22 Lakh", "Petrol/Diesel", "12–15 km/l", "SUV", "1.5L Turbo", 10, 25, img));
        cars.add(new Car("Mahindra XUV700", "₹14–26 Lakh", "Petrol/Diesel", "12–16 km/l", "SUV", "2.0L Petrol", 10, 30, img));
        cars.add(new Car("Hyundai Venue", "₹7–13 Lakh", "Petrol/Diesel", "17–23 km/l", "SUV", "1.2L Petrol", 5, 15, img));
        cars.add(new Car("Kia Sonet", "₹7–13 Lakh", "Petrol/Diesel", "18–24 km/l", "SUV", "1.2L Petrol", 5, 15, img));
        cars.add(new Car("Skoda Kushaq", "₹11–19 Lakh", "Petrol", "17–19 km/l", "SUV", "1.0L TSI", 10, 20, img));
        cars.add(new Car("Volkswagen Taigun", "₹11–18 Lakh", "Petrol", "17–18 km/l", "SUV", "1.0L TSI", 10, 20, img));
        cars.add(new Car("Jeep Compass", "₹20–30 Lakh", "Diesel/Petrol", "14–17 km/l", "SUV", "2.0L Diesel", 20, 30, img));
        cars.add(new Car("Tata Harrier", "₹15–25 Lakh", "Diesel", "14–16 km/l", "SUV", "2.0L Diesel", 15, 25, img));
        cars.add(new Car("MG Astor", "₹10–18 Lakh", "Petrol", "14–15 km/l", "SUV", "1.5L Petrol", 10, 20, img));
        cars.add(new Car("Honda Elevate", "₹11–16 Lakh", "Petrol", "15–16 km/l", "SUV", "1.5L i-VTEC", 10, 20, img));
        cars.add(new Car("Maruti Suzuki Brezza", "₹8–14 Lakh", "Petrol/CNG", "17–20 km/l", "SUV", "1.5L K15C", 5, 15, img));

        return cars;
    }
}
