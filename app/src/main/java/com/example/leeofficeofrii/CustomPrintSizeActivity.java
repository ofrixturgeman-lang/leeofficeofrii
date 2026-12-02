package com.example.leeofficeofrii;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CustomPrintSizeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_print_size);

        String product = getIntent().getStringExtra("PRODUCT_NAME");
        if (product != null) {
            TextView tvTitle = findViewById(R.id.tvProductTitle);
            tvTitle.setText("בחרו הגדרות עבור הדפסה על " + product);
        }

        String[] sizes = {
                "35*35 | 22 ₪ ליחידה", "40*40 | 24 ₪ ליחידה", "45*45 | 28 ₪ ליחידה",
                "40*50 | 30 ₪ ליחידה", "50*50 | 35 ₪ ליחידה", "40*60 | 38 ₪ ליחידה",
                "50*60 | 40 ₪ ליחידה", "50*70 | 42 ₪ ליחידה", "60*90 | 79 ₪ ליחידה",
                "70*100 (פוסטר מדעי) | 89 ₪ ליחידה"
        };
        Spinner spSize = findViewById(R.id.spCustomSize);
        spSize.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sizes));

        findViewById(R.id.btnMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        findViewById(R.id.tvLogo).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        findViewById(R.id.btnCartTop).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.step2Nav).setOnClickListener(v ->
                startActivity(new Intent(this, CustomPrintUploadActivity.class)));

        findViewById(R.id.step3Nav).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalDetailsActivity.class)));

        findViewById(R.id.btnNextToUpload).setOnClickListener(v ->
                startActivity(new Intent(this, CustomPrintUploadActivity.class)));
    }
}