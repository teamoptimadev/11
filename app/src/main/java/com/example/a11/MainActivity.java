package com.example.a11;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import android.view.View;
import java.util.Calendar;
public class MainActivity extends AppCompatActivity {
    AutoCompleteTextView autoDoctor;
    EditText editDate, editTime;
    Button btnSubmit;
    Calendar calendar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        autoDoctor = findViewById(R.id.autoDoctor);
        editDate = findViewById(R.id.editDate);
        editTime = findViewById(R.id.editTime);
        btnSubmit = findViewById(R.id.btnSubmit);
        calendar = Calendar.getInstance();
        String[] doctors = {"Dr. Ramesh - Cardiology", "Dr. Priya - Dermatology", "Dr. John - Pediatrics",
                "Dr. Meena - Gynecology"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,
                doctors);
        autoDoctor.setAdapter(adapter);
        // Date Picker
        editDate.setOnClickListener(v -> {
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);
            new DatePickerDialog(MainActivity.this, (view, year1, month1, dayOfMonth) -> {
                editDate.setText(dayOfMonth + "/" + (month1 + 1) + "/" + year1);
            }, year, month, day).show();
        });
        // Time Picker
        editTime.setOnClickListener(v -> {
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);
            new TimePickerDialog(MainActivity.this, (view, hourOfDay, minute1) -> {
                editTime.setText(String.format("%02d:%02d", hourOfDay, minute1));
            }, hour, minute, true).show();
        });
        // Submit Button
        btnSubmit.setOnClickListener(v -> {
            String doctor = autoDoctor.getText().toString();
            String date = editDate.getText().toString();
            String time = editTime.getText().toString();
            if (doctor.isEmpty() || date.isEmpty() || time.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                intent.putExtra("doctor", doctor);
                intent.putExtra("date", date);
                intent.putExtra("time", time);
                startActivity(intent);
            }
        });
    }
}