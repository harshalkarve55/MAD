package com.example.allcontrolsexample;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.ToggleButton;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    ImageButton imageButton;
    CheckBox checkBox;
    RadioGroup radioGroup;
    ToggleButton toggleButton;
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageButton = findViewById(R.id.imageButton);
        checkBox = findViewById(R.id.checkBox);
        radioGroup = findViewById(R.id.radioGroup);
        toggleButton = findViewById(R.id.toggleButton);
        textView = findViewById(R.id.textView);

        // ImageButton Click
        imageButton.setOnClickListener(v ->
                Toast.makeText(this, "Image Button Clicked", Toast.LENGTH_SHORT).show()
        );

        // Toggle Button
        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                textView.setText("Toggle is ON");
            } else {
                textView.setText("Toggle is OFF");
            }
        });

        // Radio Button Selection
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton radioButton = findViewById(checkedId);
            textView.setText("Selected: " + radioButton.getText());
        });

        // CheckBox
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "Checkbox Checked", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Checkbox Unchecked", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
