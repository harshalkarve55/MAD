package com.example.carrecommendationapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.carrecommendationapp.models.Car;

import java.util.ArrayList;
import java.util.List;

public class DbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "CarApp.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_FAVORITES = "favorites";
    private static final String COLUMN_ID = "carId";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_BRAND = "brand";
    private static final String COLUMN_FUEL = "fuelType";
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_MILEAGE = "mileage";
    private static final String COLUMN_CAPACITY = "capacity";
    private static final String COLUMN_TRANSMISSION = "transmission";
    private static final String COLUMN_IMAGE = "imageUrl";
    private static final String COLUMN_DESC = "description";
    private static final String COLUMN_TYPE = "type";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_FAVORITES_TABLE = "CREATE TABLE " + TABLE_FAVORITES + "("
                + COLUMN_ID + " TEXT PRIMARY KEY,"
                + COLUMN_NAME + " TEXT,"
                + COLUMN_BRAND + " TEXT,"
                + COLUMN_FUEL + " TEXT,"
                + COLUMN_PRICE + " REAL,"
                + COLUMN_MILEAGE + " REAL,"
                + COLUMN_CAPACITY + " INTEGER,"
                + COLUMN_TRANSMISSION + " TEXT,"
                + COLUMN_IMAGE + " TEXT,"
                + COLUMN_DESC + " TEXT,"
                + COLUMN_TYPE + " TEXT" + ")";
        db.execSQL(CREATE_FAVORITES_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVORITES);
        onCreate(db);
    }

    public void addFavorite(Car car) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, car.getCarId());
        values.put(COLUMN_NAME, car.getCarName());
        values.put(COLUMN_BRAND, car.getBrand());
        values.put(COLUMN_FUEL, car.getFuelType());
        values.put(COLUMN_PRICE, car.getPrice());
        values.put(COLUMN_MILEAGE, car.getMileage());
        values.put(COLUMN_CAPACITY, car.getSeatingCapacity());
        values.put(COLUMN_TRANSMISSION, car.getTransmission());
        values.put(COLUMN_IMAGE, car.getImageUrl());
        values.put(COLUMN_DESC, car.getDescription());
        values.put(COLUMN_TYPE, car.getCarType());

        db.insert(TABLE_FAVORITES, null, values);
        db.close();
    }

    public void removeFavorite(String carId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_FAVORITES, COLUMN_ID + " = ?", new String[]{carId});
        db.close();
    }

    public boolean isFavorite(String carId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_FAVORITES, new String[]{COLUMN_ID}, COLUMN_ID + "=?",
                new String[]{carId}, null, null, null, null);
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        db.close();
        return exists;
    }

    public List<Car> getAllFavorites() {
        List<Car> favoriteList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_FAVORITES;
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Car car = new Car();
                car.setCarId(cursor.getString(0));
                car.setCarName(cursor.getString(1));
                car.setBrand(cursor.getString(2));
                car.setFuelType(cursor.getString(3));
                car.setPrice(cursor.getDouble(4));
                car.setMileage(cursor.getDouble(5));
                car.setSeatingCapacity(cursor.getInt(6));
                car.setTransmission(cursor.getString(7));
                car.setImageUrl(cursor.getString(8));
                car.setDescription(cursor.getString(9));
                car.setCarType(cursor.getString(10));
                favoriteList.add(car);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return favoriteList;
    }
}
