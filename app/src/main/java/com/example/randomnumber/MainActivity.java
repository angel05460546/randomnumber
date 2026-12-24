package com.example.randomnumber;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.security.SecureRandom;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final int MIN = 1;
    private static final int MAX = 604;

    // مولد تصادفی امن: بدون seed ثابت و بدون حافظه از انتخاب‌های قبلی
    private final SecureRandom random = new SecureRandom();
    private TextView numberView;
    private int number = 0; // صفر یعنی هنوز عددی انتخاب نشده

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        root.setBackgroundColor(Color.parseColor("#0F4C45"));
        root.setFitsSystemWindows(true);

        TextView title = new TextView(this);
        title.setText("عددی از ۱ تا ۶۰۴");
        title.setTextSize(20);
        title.setTextColor(Color.parseColor("#CFE5DF"));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        numberView = new TextView(this);
        numberView.setTextSize(110);
        numberView.setTypeface(Typeface.DEFAULT_BOLD);
        numberView.setTextColor(Color.WHITE);
        numberView.setGravity(Gravity.CENTER);
        root.addView(numberView, new LinearLayout.LayoutParams(-1, -2));

        Button button = new Button(this);
        button.setText("انتخاب عدد");
        button.setTextSize(22);
        button.setTextColor(Color.parseColor("#1B1B1B"));
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(Color.parseColor("#F2C14E"));
        shape.setCornerRadius(dp(32));
        button.setBackground(shape);
        button.setOnClickListener(v -> {
            number = MIN + random.nextInt(MAX - MIN + 1);
            show();
        });
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dp(220), dp(64));
        params.topMargin = dp(32);
        root.addView(button, params);

        setContentView(root);
        if (state != null) number = state.getInt("number");
        show();
    }

    private void show() {
        numberView.setText(number == 0 ? "—"
                : String.format(Locale.forLanguageTag("fa-IR"), "%d", number));
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putInt("number", number);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
