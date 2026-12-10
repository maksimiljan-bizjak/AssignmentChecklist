package com.example.domacenaloge;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "opomniki";

    private int position;

    private TextView tvSubject;
    private TextView tvTitle;
    private TextView tvDate;
    private TextView tvPriority;
    private TextView tvDescription;
    private CheckBox cbDone;
    private EdgeGlowView glowView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        tvSubject = findViewById(R.id.tvSubject);
        tvTitle = findViewById(R.id.tvTitle);
        tvDate = findViewById(R.id.tvDate);
        tvPriority = findViewById(R.id.tvPriority);
        tvDescription = findViewById(R.id.tvDescription);
        cbDone = findViewById(R.id.cbDone);
        glowView = findViewById(R.id.glowView);

        position = getIntent().getIntExtra("position", 0);
        showHomework();

        cbDone.setOnClickListener(v -> {
            getHomework().done = cbDone.isChecked();
            if (cbDone.isChecked()) {
                glowView.play();
                Toast.makeText(this, R.string.bravo, Toast.LENGTH_SHORT).show();
            }
        });

        View swipeArea = findViewById(R.id.swipeArea);
        swipeArea.setOnTouchListener(new OnSwipeTouchListener(this) {
            @Override
            public void onSwipeLeft() {
                if (position < MainActivity.homeworks.size() - 1) {
                    position++;
                    showHomework();
                }
            }

            @Override
            public void onSwipeRight() {
                if (position > 0) {
                    position--;
                    showHomework();
                }
            }
        });

        Button btnEmail = findViewById(R.id.btnEmail);
        Button btnSearch = findViewById(R.id.btnSearch);
        Button btnShare = findViewById(R.id.btnShare);
        Button btnRemind = findViewById(R.id.btnRemind);

        btnEmail.setOnClickListener(v -> sendEmail());
        btnSearch.setOnClickListener(v -> searchWeb());
        btnShare.setOnClickListener(v -> share());
        btnRemind.setOnClickListener(v -> showNotification());

        createNotificationChannel();
    }

    private Homework getHomework() {
        return MainActivity.homeworks.get(position);
    }

    private void showHomework() {
        Homework homework = getHomework();
        tvSubject.setText(homework.subject);
        tvTitle.setText(homework.title);
        tvDate.setText(homework.getDate());
        tvPriority.setText(homework.priority);
        tvDescription.setText(homework.description);
        cbDone.setChecked(homework.done);
    }

    // ---------- Implicitni Intenti ----------

    private void sendEmail() {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_SUBJECT, getHomework().subject + ": " + getHomework().title);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.no_app, Toast.LENGTH_SHORT).show();
        }
    }

    private void searchWeb() {
        Uri uri = Uri.parse("https://www.google.com/search?q=" + Uri.encode(getHomework().title));
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.no_app, Toast.LENGTH_SHORT).show();
        }
    }

    private void share() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, getHomework().subject + ": " + getHomework().title
                + " (rok " + getHomework().getDate() + ")");
        startActivity(Intent.createChooser(intent, getString(R.string.share)));
    }

    // ---------- Obvestila ----------

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID,
                    getString(R.string.channel_name), NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
    }

    private void showNotification() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
            return;
        }

        Intent intent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle(getString(R.string.dont_forget) + " " + getHomework().title)
                .setContentText(getHomework().subject + ", rok " + getHomework().getDate())
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        NotificationManagerCompat.from(this).notify(1, builder.build());
    }

    // ---------- Meni ----------

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_detail, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_delete) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.delete)
                    .setMessage(R.string.delete_question)
                    .setPositiveButton(R.string.yes, (dialog, which) -> {
                        MainActivity.homeworks.remove(position);
                        finish();
                    })
                    .setNegativeButton(R.string.no, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
