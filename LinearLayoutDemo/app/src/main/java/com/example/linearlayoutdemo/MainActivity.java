package com.example.linearlayoutdemo;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView hElement1, hElement2, vElement1, vElement2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connecting XML views with Java
        hElement1 = findViewById(R.id.hElement1);
        hElement2 = findViewById(R.id.hElement2);
        vElement1 = findViewById(R.id.vElement1);
        vElement2 = findViewById(R.id.vElement2);

        // Setting text using Java
        hElement1.setText("Element 1");
        hElement2.setText("Element 2");
        vElement1.setText("Element 1");
        vElement2.setText("Element 2");
    }
}
