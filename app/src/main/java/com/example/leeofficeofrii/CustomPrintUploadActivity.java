package com.example.leeofficeofrii;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CustomPrintUploadActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_print_upload);

        findViewById(R.id.btnMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        findViewById(R.id.tvLogo).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        findViewById(R.id.btnCartTop).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.step1Nav).setOnClickListener(v -> finish());

        findViewById(R.id.step3Nav).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalDetailsActivity.class)));

        findViewById(R.id.boxUploadCustom).setOnClickListener(v ->
                Toast.makeText(this, "בחירת קובץ מהמכשיר...", Toast.LENGTH_SHORT).show());

        findViewById(R.id.btnSaveAndPay).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalDetailsActivity.class)));

        findViewById(R.id.btnAddAnotherPrint).setOnClickListener(v ->
                startActivity(new Intent(this, CustomPrintCatalogActivity.class)));
    }
}