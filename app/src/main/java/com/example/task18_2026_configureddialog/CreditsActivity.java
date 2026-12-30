package com.example.task18_2026_configureddialog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * מסך הקרדיטים של האפליקציה.
 * מציג פרטים על המפתח והתרגיל ומאפשר חזרה למסך הראשי.
 */
public class CreditsActivity extends AppCompatActivity {
    Button btnBack;

    /**
     * מתודת האתחול של מסך הקרדיטים.
     * טוענת את קובץ הפריסה ומקשרת את כפתור החזרה למאזין הלחיצות.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_credits);

        btnBack = findViewById(R.id.btnBack);
    }

    /**
     * מטפל בלחיצה על כפתור החזרה וסוגר את מסך הקרדיטים
     * כדי לחזור למסך הראשי הקיים מבלי לאפס את מצבו.
     *
     * @param view הרכיב שעליו לחץ המשתמש.
     */
    public void back(View view) {
        finish();
    }
}