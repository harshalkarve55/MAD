package com.example.carrecommendationapp.utils;

import com.example.carrecommendationapp.models.Car;
import java.util.ArrayList;
import java.util.List;

public class SampleData {
    public static List<Car> getCarList() {
        List<Car> cars = new ArrayList<>();
        
        // Images Placeholders
        String imgHatchback = "https://images.unsplash.com/photo-1541899481282-d53bffe3c35d?q=80&w=1000";
        String imgSUV = "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?q=80&w=1000";
        String imgSedan = "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?q=80&w=1000";
        String imgMPV = "https://images.unsplash.com/photo-1517672685533-359df6f15721?q=80&w=1000";

        // Hatchbacks (1-10)
        cars.add(new Car("1", "Alto K10", "Maruti", "Petrol", 4.5, 24, 5, "Manual", imgHatchback, "Affordable and highly fuel-efficient hatchback.", "Hatchback"));
        cars.add(new Car("2", "Kwid", "Renault", "Petrol", 4.7, 22, 5, "Manual", imgHatchback, "Stylish entry-level hatchback with SUV-like looks.", "Hatchback"));
        cars.add(new Car("3", "S-Presso", "Maruti", "Petrol", 5.5, 25, 5, "Manual", imgHatchback, "Compact urban hatchback with high seating.", "Hatchback"));
        cars.add(new Car("4", "Tiago", "Tata", "Petrol", 6.5, 20, 5, "Manual", imgHatchback, "Sturdy hatchback with great safety features.", "Hatchback"));
        cars.add(new Car("5", "Grand i10 Nios", "Hyundai", "Petrol", 6.8, 21, 5, "Manual", imgHatchback, "Feature-rich and comfortable premium hatchback.", "Hatchback"));
        cars.add(new Car("6", "Swift", "Maruti", "Petrol", 7.5, 24, 5, "Manual", imgHatchback, "Iconic sporty hatchback with excellent mileage.", "Hatchback"));
        cars.add(new Car("7", "i20", "Hyundai", "Petrol", 8.5, 20, 5, "Manual", imgHatchback, "Premium hatchback with advanced technology.", "Hatchback"));
        cars.add(new Car("8", "Altroz", "Tata", "Petrol", 8.8, 19, 5, "Manual", imgHatchback, "The gold standard of safety in hatchbacks.", "Hatchback"));
        cars.add(new Car("9", "Baleno", "Maruti", "Petrol", 8.9, 23, 5, "Manual", imgHatchback, "Spacious and fuel-efficient premium hatchback.", "Hatchback"));
        cars.add(new Car("10", "Glanza", "Toyota", "Petrol", 9.5, 22, 5, "Manual", imgHatchback, "Reliable and refined premium hatchback.", "Hatchback"));

        // SUVs (11-19)
        cars.add(new Car("11", "Punch", "Tata", "Petrol", 7.8, 20, 5, "Manual", imgSUV, "Micro-SUV with a 5-star safety rating.", "SUV"));
        cars.add(new Car("12", "Exter", "Hyundai", "Petrol", 7.9, 19, 5, "Manual", imgSUV, "Bold micro-SUV with premium features.", "SUV"));
        cars.add(new Car("13", "Magnite", "Nissan", "Petrol", 8.5, 20, 5, "Manual", imgSUV, "Value for money compact SUV with bold styling.", "SUV"));
        cars.add(new Car("14", "Kiger", "Renault", "Petrol", 8.7, 19, 5, "Manual", imgSUV, "Muscular design with a spacious cabin.", "SUV"));
        cars.add(new Car("15", "Brezza", "Maruti", "Petrol", 10.5, 20, 5, "Manual", imgSUV, "Reliable and popular compact SUV.", "SUV"));
        cars.add(new Car("16", "Venue", "Hyundai", "Petrol", 10.8, 18, 5, "Manual", imgSUV, "Feature-loaded compact SUV for the city.", "SUV"));
        cars.add(new Car("17", "Sonet", "Kia", "Diesel", 11.5, 20, 5, "Automatic", imgSUV, "Stylish and premium compact SUV.", "SUV"));
        cars.add(new Car("18", "XUV300", "Mahindra", "Petrol", 12.5, 18, 5, "Manual", imgSUV, "Performance-oriented SUV with robust build.", "SUV"));
        cars.add(new Car("19", "Nexon", "Tata", "Petrol", 11.8, 21, 5, "Manual", imgSUV, "Safety-focused SUV with dynamic performance.", "SUV"));

        // Sedans (20-26)
        cars.add(new Car("20", "Amaze", "Honda", "Petrol", 9.5, 18, 5, "Manual", imgSedan, "Compact sedan with a focus on comfort.", "Sedan"));
        cars.add(new Car("21", "Dzire", "Maruti", "Petrol", 8.8, 24, 5, "Manual", imgSedan, "The most popular sedan in India.", "Sedan"));
        cars.add(new Car("22", "Aura", "Hyundai", "Petrol", 8.9, 20, 5, "Manual", imgSedan, "Modern sedan with premium interiors.", "Sedan"));
        cars.add(new Car("23", "City", "Honda", "Petrol", 14.5, 18, 5, "Manual", imgSedan, "Elegant and spacious premium sedan.", "Sedan"));
        cars.add(new Car("24", "Verna", "Hyundai", "Petrol", 15.5, 19, 5, "Automatic", imgSedan, "Futuristic design with powerful engine.", "Sedan"));
        cars.add(new Car("25", "Slavia", "Skoda", "Petrol", 14.8, 18, 5, "Manual", imgSedan, "European styling and performance.", "Sedan"));
        cars.add(new Car("26", "Virtus", "Volkswagen", "Petrol", 15.8, 19, 5, "Automatic", imgSedan, "Engineered for speed and comfort.", "Sedan"));

        // Premium SUVs & Hybrids (27-32)
        cars.add(new Car("27", "Seltos", "Kia", "Diesel", 14.9, 20, 5, "Automatic", imgSUV, "Premium mid-size SUV with modern tech.", "SUV"));
        cars.add(new Car("28", "Creta", "Hyundai", "Petrol", 14.8, 18, 5, "Manual", imgSUV, "The ultimate mid-size SUV leader.", "SUV"));
        cars.add(new Car("29", "Grand Vitara", "Maruti", "Hybrid", 15.5, 27, 5, "Automatic", imgSUV, "Highly efficient strong hybrid SUV.", "SUV"));
        cars.add(new Car("30", "Hyryder", "Toyota", "Hybrid", 16.5, 26, 5, "Automatic", imgSUV, "Refined hybrid SUV with Toyota reliability.", "SUV"));
        cars.add(new Car("31", "Hector", "MG", "Petrol", 17.5, 15, 5, "Manual", imgSUV, "The internet car with massive cabin space.", "SUV"));
        cars.add(new Car("32", "Harrier", "Tata", "Diesel", 21.5, 16, 5, "Manual", imgSUV, "Powerful SUV with Land Rover pedigree.", "SUV"));

        // 7 Seaters (33-40)
        cars.add(new Car("33", "Scorpio N", "Mahindra", "Diesel", 19.5, 15, 7, "Manual", imgSUV, "The big daddy of SUVs.", "SUV"));
        cars.add(new Car("34", "XUV700", "Mahindra", "Diesel", 21.8, 17, 7, "Automatic", imgSUV, "Advanced ADAS features and luxury interiors.", "SUV"));
        cars.add(new Car("35", "Safari", "Tata", "Diesel", 23.5, 16, 7, "Automatic", imgSUV, "Premium 7-seater SUV for family adventures.", "SUV"));
        cars.add(new Car("36", "Innova Crysta", "Toyota", "Diesel", 24.5, 14, 7, "Manual", imgMPV, "Unmatched comfort and long-term durability.", "MPV"));
        cars.add(new Car("37", "Carens", "Kia", "Petrol", 15.5, 18, 7, "Manual", imgMPV, "Practical and feature-packed family mover.", "MPV"));
        cars.add(new Car("38", "Ertiga", "Maruti", "Petrol", 11.5, 20, 7, "Manual", imgMPV, "Reliable and efficient 7-seater MPV.", "MPV"));
        cars.add(new Car("39", "Rumion", "Toyota", "Petrol", 12.5, 20, 7, "Manual", imgMPV, "A versatile 7-seater MPV from Toyota.", "MPV"));
        cars.add(new Car("40", "Bolero", "Mahindra", "Diesel", 10.5, 16, 7, "Manual", imgSUV, "Rugged and durable utility vehicle.", "SUV"));

        // EVs (41-45)
        cars.add(new Car("41", "Nexon EV", "Tata", "Electric", 15.5, 312, 5, "Automatic", imgSUV, "India's best selling electric SUV.", "SUV"));
        cars.add(new Car("42", "ZS EV", "MG", "Electric", 24.5, 461, 5, "Automatic", imgSUV, "Premium EV with impressive range.", "SUV"));
        cars.add(new Car("43", "Kona Electric", "Hyundai", "Electric", 23.5, 452, 5, "Automatic", imgSUV, "Smooth performance and fast charging.", "SUV"));
        cars.add(new Car("44", "Tiago EV", "Tata", "Electric", 9.5, 315, 5, "Automatic", imgHatchback, "Most affordable premium electric hatchback.", "Hatchback"));
        cars.add(new Car("45", "BE 6", "Mahindra", "Electric", 24.5, 500, 5, "Automatic", imgSUV, "Next-gen electric SUV with futuristic design.", "SUV"));

        // Luxury & High End (46-50)
        cars.add(new Car("46", "Fortuner", "Toyota", "Diesel", 45.0, 14, 7, "Automatic", imgSUV, "Dominating road presence and off-road capability.", "SUV"));
        cars.add(new Car("47", "Meridian", "Jeep", "Diesel", 35.0, 15, 7, "Automatic", imgSUV, "Jeep's 7-seater with premium adventure DNA.", "SUV"));
        cars.add(new Car("48", "Gloster", "MG", "Diesel", 40.0, 13, 7, "Automatic", imgSUV, "Luxury SUV with autonomous level 1 features.", "SUV"));
        cars.add(new Car("49", "Kodiaq", "Skoda", "Petrol", 39.0, 13, 7, "Automatic", imgSUV, "Refined European 7-seater luxury SUV.", "SUV"));
        cars.add(new Car("50", "Vellfire", "Toyota", "Hybrid", 120.0, 16, 7, "Automatic", imgMPV, "The ultra-luxury lounge on wheels.", "MPV"));

        return cars;
    }
}
