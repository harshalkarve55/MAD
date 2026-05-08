package com.example.carrecommendationapp.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import com.example.carrecommendationapp.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class EmiCalculatorActivity extends AppCompatActivity {

    private TextInputEditText etLoanAmount, etInterestRate, etTenure;
    private TextView tvEMIValue;
    private CardView resultCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emi_calculator);

        Toolbar toolbar = findViewById(R.id.emiToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("EMI Calculator");
        }

        etLoanAmount = findViewById(R.id.etLoanAmount);
        etInterestRate = findViewById(R.id.etInterestRate);
        etTenure = findViewById(R.id.etTenure);
        tvEMIValue = findViewById(R.id.tvEMIValue);
        resultCard = findViewById(R.id.resultCard);
        MaterialButton btnCalculate = findViewById(R.id.btnCalculateEMI);

        btnCalculate.setOnClickListener(v -> calculateEMI());
    }

    private void calculateEMI() {
        String amountStr = etLoanAmount.getText().toString();
        String rateStr = etInterestRate.getText().toString();
        String tenureStr = etTenure.getText().toString();

        if (amountStr.isEmpty() || rateStr.isEmpty() || tenureStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double p = Double.parseDouble(amountStr);
        double r = Double.parseDouble(rateStr) / (12 * 100);
        int n = Integer.parseInt(tenureStr);

        // EMI formula: [P x R x (1+R)^N]/[(1+R)^N-1]
        double emi = (p * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);

        tvEMIValue.setText(String.format("₹ %.2f", emi));
        resultCard.setVisibility(View.VISIBLE);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
