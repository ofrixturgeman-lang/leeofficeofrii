package com.example.leeofficeofrii;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        findViewById(R.id.btnLocation).setOnClickListener(v ->
                startActivity(new Intent(this, GpsActivity.class)));

        findViewById(R.id.btnPrintTop).setOnClickListener(v ->
                startActivity(new Intent(this, FileUploadActivity.class)));

        findViewById(R.id.btnCartTop).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.bannerCustomPrint).setOnClickListener(v ->
                startActivity(new Intent(this, CustomPrintCatalogActivity.class)));

        findViewById(R.id.btnAccessibility).setOnClickListener(v ->
                startActivity(new Intent(this, AccessibilityActivity.class)));

        findViewById(R.id.btnAddHome1).setOnClickListener(v -> {
            Toast.makeText(this, "המוצר נוסף לסל הקניות", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, CartActivity.class));
        });

        findViewById(R.id.btnAddHome2).setOnClickListener(v -> {
            Toast.makeText(this, "המוצר נוסף לסל הקניות", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, CartActivity.class));
        });
    }
}