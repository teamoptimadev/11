package com.example.a11;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
public class SummaryActivity extends AppCompatActivity {
    TextView tvDoctor, tvDate, tvTime;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);
        tvDoctor = findViewById(R.id.tvDoctor);
        tvDate = findViewById(R.id.tvDate);
        tvTime = findViewById(R.id.tvTime);
        // Get data from intent
        String doctor = getIntent().getStringExtra("doctor");
        String date = getIntent().getStringExtra("date");
        String time = getIntent().getStringExtra("time");
        tvDoctor.setText("Doctor: " + doctor);
        tvDate.setText("Date: " + date);
        tvTime.setText("Time: " + time);
    }
}