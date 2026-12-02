package com.example.leeofficeofrii;


import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        findViewById(R.id.btnMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        findViewById(R.id.tvLogo).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        findViewById(R.id.btnPrintTop).setOnClickListener(v ->
                startActivity(new Intent(this, FileUploadActivity.class)));

        findViewById(R.id.btnContinueShopping).setOnClickListener(v ->
                startActivity(new Intent(this, OfficeCatalogActivity.class)));

        findViewById(R.id.btnCheckout).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalDetailsActivity.class)));

        findViewById(R.id.tvAccLink).setOnClickListener(v ->
                startActivity(new Intent(this, AccessibilityActivity.class)));
    }
}