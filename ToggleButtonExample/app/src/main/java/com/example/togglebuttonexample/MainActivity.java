package com.example.togglebuttonexample;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.ToggleButton;

public class MainActivity extends AppCompatActivity {

    TextView textView;
    ToggleButton toggleButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
        toggleButton = findViewById(R.id.toggleButton);
    }

    public void onToggleClick(View view) {
        if (toggleButton.isChecked()) {
            textView.setText("Toggle Button ON");
        } else {
            textView.setText("Toggle Button OFF");
        }
    }
}
