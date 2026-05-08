package com.example.imagebuttondemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnPrimary, btnSuccess, btnWarning, btnDanger;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPrimary = findViewById(R.id.btnPrimary);
        btnSuccess = findViewById(R.id.btnSuccess);
        btnWarning = findViewById(R.id.btnWarning);
        btnDanger = findViewById(R.id.btnDanger);

        btnPrimary.setOnClickListener(v ->
                Toast.makeText(this, "Primary Clicked", Toast.LENGTH_SHORT).show());

        btnSuccess.setOnClickListener(v ->
                Toast.makeText(this, "Success Clicked", Toast.LENGTH_SHORT).show());

        btnWarning.setOnClickListener(v ->
                Toast.makeText(this, "Warning Clicked", Toast.LENGTH_SHORT).show());

        btnDanger.setOnClickListener(v ->
                Toast.makeText(this, "Danger Clicked", Toast.LENGTH_SHORT).show());
    }
}
