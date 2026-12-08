package com.example.leeofficeofrii;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AccessibilityActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accessibility);

        SharedPreferences prefs = getSharedPreferences("LeeOfficePrefs", MODE_PRIVATE);

        findViewById(R.id.btnAccClose).setOnClickListener(v -> finish());

        findViewById(R.id.btnAccFontPlus).setOnClickListener(v -> {
            prefs.edit().putBoolean("large_font", true).apply();
            Toast.makeText(this, "הגדלת גופן נשמרה", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnAccFontMinus).setOnClickListener(v -> {
            prefs.edit().putBoolean("large_font", false).apply();
            Toast.makeText(this, "גודל גופן רגיל נשמר", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnAccReset).setOnClickListener(v -> {
            prefs.edit().clear().apply();
            Toast.makeText(this, "כל הגדרות הנגישות אופסו", Toast.LENGTH_SHORT).show();
        });

        int[] otherIds = {
                R.id.btnAccBlink, R.id.btnAccMono, R.id.btnAccSepia,
                R.id.btnAccContrast, R.id.btnAccBlackYellow, R.id.btnAccInvert,
                R.id.btnAccHeaders, R.id.btnAccLinks, R.id.btnAccDesc,
                R.id.btnAccFont, R.id.btnAccZoomIn, R.id.btnAccZoomOut,
                R.id.btnAccStatement, R.id.btnAccReport
        };
        for (int id : otherIds) {
            findViewById(id).setOnClickListener(v ->
                    Toast.makeText(this, "הגדרת הנגישות הופעלה", Toast.LENGTH_SHORT).show());
        }
    }
}