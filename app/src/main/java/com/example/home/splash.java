package com.example.home;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class splash extends AppCompatActivity {
    private static final String REMAINING = "splash.remaining";
    private static final String FINISHED = "splash.finished";

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable navigate = this::openMain;
    private SplashTimer timer;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        timer = new SplashTimer(state == null ? SplashTimer.DURATION_MS
                : state.getLong(REMAINING, SplashTimer.DURATION_MS));
        Intent launch = getIntent();
        boolean repeatedLaunch = !isTaskRoot() && launch != null
                && Intent.ACTION_MAIN.equals(launch.getAction())
                && launch.hasCategory(Intent.CATEGORY_LAUNCHER);
        if (repeatedLaunch || (state != null && state.getBoolean(FINISHED))) {
            finish();
            return;
        }

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);
        ImageView logo = findViewById(R.id.image1);
        ImageView text = findViewById(R.id.image2);
        logo.setAnimation(AnimationUtils.loadAnimation(this, R.anim.top_animation));
        text.setAnimation(AnimationUtils.loadAnimation(this, R.anim.bottom_animation));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isFinishing()) return;
        long delay = timer.resume(SystemClock.uptimeMillis());
        if (delay >= 0L) handler.postDelayed(navigate, delay);
    }

    private void openMain() {
        if (isFinishing() || isDestroyed() || !timer.finishIfDue(SystemClock.uptimeMillis())) {
            return;
        }
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    private void cancelNavigation() {
        handler.removeCallbacks(navigate);
        timer.pause(SystemClock.uptimeMillis());
    }

    @Override
    protected void onPause() {
        cancelNavigation();
        super.onPause();
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putLong(REMAINING, timer.remaining(SystemClock.uptimeMillis()));
        state.putBoolean(FINISHED, timer.isFinished());
        super.onSaveInstanceState(state);
    }

    @Override
    protected void onDestroy() {
        cancelNavigation();
        super.onDestroy();
    }
}
