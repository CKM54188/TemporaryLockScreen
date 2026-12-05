package com.example.temporarylockscreen;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {

    private Handler handler = new Handler();
    private TextView clock;
    private TextView timer;
    private TextView exitButton;

    private long endTime;
    private boolean exiting = false;

    private Runnable countdown = new Runnable() {
        @Override
        public void run() {
            long remaining = endTime - System.currentTimeMillis();

            if (remaining <= 0) {
                finish();
                return;
            }

            timer.setText(String.format(Locale.getDefault(),
                    "剩余时间 %02d:%02d",
                    remaining / 60000,
                    (remaining / 1000) % 60));

            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().addFlags(
                WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(20, 25, 45));
        layout.setPadding(30, 30, 30, 30);

        clock = new TextView(this);
        clock.setTextColor(Color.WHITE);
        clock.setTextSize(58);
        clock.setGravity(Gravity.CENTER);
        clock.setTypeface(Typeface.DEFAULT_BOLD);

        TextView title = new TextView(this);
        title.setText("Temporary Lock Screen");
        title.setTextColor(Color.WHITE);
        title.setTextSize(23);
        title.setGravity(Gravity.CENTER);

        timer = new TextView(this);
        timer.setTextColor(Color.CYAN);
        timer.setTextSize(25);
        timer.setGravity(Gravity.CENTER);

        exitButton = new TextView(this);
        exitButton.setText("长按 3 秒紧急退出");
        exitButton.setTextColor(Color.WHITE);
        exitButton.setTextSize(18);
        exitButton.setGravity(Gravity.CENTER);
        exitButton.setBackgroundColor(Color.rgb(70, 85, 130));
        exitButton.setPadding(30, 35, 30, 35);

        layout.addView(clock);
        layout.addView(title);
        layout.addView(timer);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, -2);
        params.setMargins(0, 100, 0, 0);

        layout.addView(exitButton, params);

        setContentView(layout);

        endTime = System.currentTimeMillis() + 300000;

        handler.post(countdown);

        handler.post(new Runnable() {
            @Override
            public void run() {
                if (isFinishing()) return;

                clock.setText(new SimpleDateFormat(
                        "HH:mm", Locale.getDefault())
                        .format(new Date()));

                handler.postDelayed(this, 1000);
            }
        });

        exitButton.setOnTouchListener(
                new View.OnTouchListener() {

            private Runnable exitTask;

            @Override
            public boolean onTouch(View v, MotionEvent event) {

                if (event.getAction() == MotionEvent.ACTION_DOWN) {

                    exiting = false;
                    exitButton.setText("正在准备退出……");

                    exitTask = new Runnable() {
                        @Override
                        public void run() {
                            exiting = true;
                            finish();
                        }
                    };

                    handler.postDelayed(exitTask, 3000);
                    return true;
                }

                if (event.getAction() == MotionEvent.ACTION_UP
                        || event.getAction() == MotionEvent.ACTION_CANCEL) {

                    if (exitTask != null) {
                        handler.removeCallbacks(exitTask);
                    }

                    if (!exiting) {
                        exitButton.setText("长按 3 秒紧急退出");
                    }

                    return true;
                }

                return true;
            }
        });
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
