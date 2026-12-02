package com.example.leeofficeofrii;



import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class CustomPrintCatalogActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_print_catalog);

        findViewById(R.id.btnMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        findViewById(R.id.tvLogo).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        findViewById(R.id.btnCartTop).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.cardPoster).setOnClickListener(v -> openSizeScreen("פוסטר פוטו סאטן"));
        findViewById(R.id.cardKapa).setOnClickListener(v -> openSizeScreen("קאפה"));
        findViewById(R.id.cardSticker).setOnClickListener(v -> openSizeScreen("מדבקה לבנה - עיגול"));
        findViewById(R.id.cardInstablock).setOnClickListener(v -> openSizeScreen("אינסטבלוק"));
    }

    private void openSizeScreen(String productName) {
        Intent intent = new Intent(this, CustomPrintSizeActivity.class);
        intent.putExtra("PRODUCT_NAME", productName);
        startActivity(intent);
    }
}