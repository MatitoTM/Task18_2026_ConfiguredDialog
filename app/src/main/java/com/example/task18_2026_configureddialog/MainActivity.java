package com.example.task18_2026_configureddialog;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    LinearLayout mainLayout;
    TextView tvSummary;
    TextView tvItems;
    Button btnStyle, btnItems, btnPersonalMsg, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.main);
        tvSummary = findViewById(R.id.tvSummary);
        tvItems = findViewById(R.id.tvItems);

        btnStyle = findViewById(R.id.btnStyle);
        btnItems = findViewById(R.id.btnItems);
        btnPersonalMsg = findViewById(R.id.btnPersonalMsg);
        btnReset = findViewById(R.id.btnReset);
    }
}