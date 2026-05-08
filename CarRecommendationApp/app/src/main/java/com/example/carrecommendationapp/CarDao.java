package com.example.carrecommendationapp;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CarDao {
    @Query("SELECT * FROM cars")
    List<Car> getAllCars();

    @Query("SELECT * FROM cars WHERE isFavorite = 1")
    List<Car> getFavoriteCars();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Car> cars);

    @Update
    void updateCar(Car car);

    @Query("SELECT COUNT(*) FROM cars")
    int getCount();
}
