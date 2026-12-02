package com.example.leeofficeofrii;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        findViewById(R.id.btnMenuPrints).setOnClickListener(v ->
                startActivity(new Intent(this, FileUploadActivity.class)));

        findViewById(R.id.btnMenuCustomPrints).setOnClickListener(v ->
                startActivity(new Intent(this, CustomPrintCatalogActivity.class)));

        findViewById(R.id.btnMenuOffice).setOnClickListener(v ->
                startActivity(new Intent(this, OfficeCatalogActivity.class)));

        findViewById(R.id.btnMenuCart).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.btnMenuGps).setOnClickListener(v ->
                startActivity(new Intent(this, GpsActivity.class)));

        findViewById(R.id.btnMenuAccessibility).setOnClickListener(v ->
                startActivity(new Intent(this, AccessibilityActivity.class)));

        findViewById(R.id.btnMenuClose).setOnClickListener(v -> finish());
    }
}