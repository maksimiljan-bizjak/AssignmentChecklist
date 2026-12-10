package com.example.domacenaloge;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Seznam nalog, ki ga uporabljajo vse aktivnosti
    public static ArrayList<Homework> homeworks = new ArrayList<>();

    private static final String TAG = "MainActivity";

    private HomeworkAdapter adapter;
    private TextView tvCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d(TAG, "onCreate");

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (homeworks.isEmpty()) {
            homeworks.add(new Homework("Naloge 1-10 na strani 54", "Matematika",
                    "Kvadratne enačbe.", "Visoka", 14, 11, 2026));
            homeworks.add(new Homework("Esej: Moja najljubša knjiga", "Slovenščina",
                    "Najmanj 300 besed.", "Srednja", 18, 11, 2026));
            homeworks.add(new Homework("Nepravilni glagoli", "Angleščina",
                    "", "Nizka", 21, 11, 2026));
        }

        tvCount = findViewById(R.id.tvCount);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HomeworkAdapter(homeworks);
        recyclerView.setAdapter(adapter);

        ImageView imgBook = findViewById(R.id.imgBook);
        imgBook.setOnClickListener(v -> {
            String[] quotes = getResources().getStringArray(R.array.motivation);
            String quote = quotes[new Random().nextInt(quotes.length)];
            Toast.makeText(this, quote, Toast.LENGTH_LONG).show();
        });

        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddHomeworkActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
        // Ko se vrnemo z drugega zaslona, osvežimo seznam
        refreshList();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }

    private void refreshList() {
        adapter.notifyDataSetChanged();
        tvCount.setText(getString(R.string.count, countOpen(), homeworks.size()));
    }

    private int countOpen() {
        int count = 0;
        for (Homework homework : homeworks) {
            if (!homework.done) {
                count++;
            }
        }
        return count;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_clear) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.clear_done)
                    .setMessage(R.string.clear_done_question)
                    .setPositiveButton(R.string.yes, (dialog, which) -> clearDone())
                    .setNegativeButton(R.string.no, null)
                    .show();
            return true;
        }
        if (item.getItemId() == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.about)
                    .setMessage(R.string.about_text)
                    .setPositiveButton(R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void clearDone() {
        for (int i = homeworks.size() - 1; i >= 0; i--) {
            if (homeworks.get(i).done) {
                homeworks.remove(i);
            }
        }
        refreshList();
        Toast.makeText(this, R.string.cleared, Toast.LENGTH_SHORT).show();
    }
}
