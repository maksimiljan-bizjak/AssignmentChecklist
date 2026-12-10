package com.example.domacenaloge;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class AddHomeworkActivity extends AppCompatActivity {

    private EditText etTitle;
    private EditText etDescription;
    private Spinner spinnerSubject;
    private RadioGroup rgPriority;
    private TextView tvDate;

    private int day;
    private int month;
    private int year;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_homework);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        spinnerSubject = findViewById(R.id.spinnerSubject);
        rgPriority = findViewById(R.id.rgPriority);
        tvDate = findViewById(R.id.tvDate);
        Button btnDate = findViewById(R.id.btnDate);
        Button btnSave = findViewById(R.id.btnSave);

        ArrayAdapter<CharSequence> subjects = ArrayAdapter.createFromResource(
                this, R.array.subjects, android.R.layout.simple_spinner_item);
        subjects.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSubject.setAdapter(subjects);

        // Privzeti datum je danes, po obratu zaslona pa obnovimo izbranega
        if (savedInstanceState != null) {
            day = savedInstanceState.getInt("day");
            month = savedInstanceState.getInt("month");
            year = savedInstanceState.getInt("year");
        } else {
            Calendar calendar = Calendar.getInstance();
            day = calendar.get(Calendar.DAY_OF_MONTH);
            month = calendar.get(Calendar.MONTH);
            year = calendar.get(Calendar.YEAR);
        }
        showDate();

        btnDate.setOnClickListener(v -> {
            DatePickerDialog dialog = new DatePickerDialog(this, (view, y, m, d) -> {
                year = y;
                month = m;
                day = d;
                showDate();
            }, year, month, day);
            dialog.show();
        });

        btnSave.setOnClickListener(v -> save());
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("day", day);
        outState.putInt("month", month);
        outState.putInt("year", year);
    }

    private void showDate() {
        tvDate.setText(day + "." + (month + 1) + "." + year);
    }

    private void save() {
        String title = etTitle.getText().toString();
        if (title.isEmpty()) {
            etTitle.setError(getString(R.string.error_title));
            return;
        }

        String subject = spinnerSubject.getSelectedItem().toString();
        String description = etDescription.getText().toString();
        RadioButton rbPriority = findViewById(rgPriority.getCheckedRadioButtonId());
        String priority = rbPriority.getText().toString();

        MainActivity.homeworks.add(new Homework(title, subject, description, priority, day, month, year));
        Toast.makeText(this, R.string.saved, Toast.LENGTH_SHORT).show();
        finish();
    }
}
