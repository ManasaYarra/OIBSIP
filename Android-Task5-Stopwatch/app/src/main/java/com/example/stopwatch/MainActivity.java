package com.example.stopwatch;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvTime;
    private Button btnStart, btnStop, btnReset;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean running = false;
    private long startTime = 0;     // elapsedRealtime when last started
    private long accumulated = 0;   // ms counted before the last start

    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            updateDisplay();
            if (running) handler.postDelayed(this, 50);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTime = findViewById(R.id.tvTime);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);
        btnReset = findViewById(R.id.btnReset);

        if (savedInstanceState != null) {
            running = savedInstanceState.getBoolean("running");
            startTime = savedInstanceState.getLong("startTime");
            accumulated = savedInstanceState.getLong("accumulated");
        }

        btnStart.setOnClickListener(v -> {
            if (!running) {
                running = true;
                startTime = SystemClock.elapsedRealtime();
                handler.post(ticker);
                updateButtons();
            }
        });

        btnStop.setOnClickListener(v -> {
            if (running) {
                accumulated += SystemClock.elapsedRealtime() - startTime;
                running = false;
                handler.removeCallbacks(ticker);
                updateDisplay();
                updateButtons();
            }
        });

        btnReset.setOnClickListener(v -> {
            running = false;
            accumulated = 0;
            handler.removeCallbacks(ticker);
            updateDisplay();
            updateButtons();
        });

        updateDisplay();
        updateButtons();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (running) handler.post(ticker);
        updateDisplay();
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(ticker);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("running", running);
        outState.putLong("startTime", startTime);
        outState.putLong("accumulated", accumulated);
    }

    private long elapsed() {
        return running
                ? accumulated + (SystemClock.elapsedRealtime() - startTime)
                : accumulated;
    }

    private void updateDisplay() {
        long totalSec = elapsed() / 1000;
        long h = totalSec / 3600;
        long m = (totalSec % 3600) / 60;
        long s = totalSec % 60;
        tvTime.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", h, m, s));
    }

    private void updateButtons() {
        btnStart.setEnabled(!running);
        btnStop.setEnabled(running);
    }
}