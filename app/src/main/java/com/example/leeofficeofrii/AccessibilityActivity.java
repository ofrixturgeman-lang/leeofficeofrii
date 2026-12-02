
package com.example.leeofficeofrii;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AccessibilityActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accessibility);

        findViewById(R.id.btnAccClose).setOnClickListener(v -> finish());

        int[] optionIds = {
                R.id.btnAccBlink, R.id.btnAccMono, R.id.btnAccSepia,
                R.id.btnAccContrast, R.id.btnAccBlackYellow, R.id.btnAccInvert,
                R.id.btnAccHeaders, R.id.btnAccLinks, R.id.btnAccDesc,
                R.id.btnAccFont, R.id.btnAccFontPlus, R.id.btnAccFontMinus,
                R.id.btnAccZoomIn, R.id.btnAccZoomOut, R.id.btnAccReset,
                R.id.btnAccStatement, R.id.btnAccReport
        };

        for (int id : optionIds) {
            findViewById(id).setOnClickListener(v ->
                    Toast.makeText(this, "הגדרת הנגישות עודכנה", Toast.LENGTH_SHORT).show());
        }
    }
}