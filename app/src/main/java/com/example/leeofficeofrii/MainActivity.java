package com.example.leeofficeofrii;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // סעיף 10.2: קריאת הגדרת נגישות מ-SharedPreferences
        SharedPreferences prefs = getSharedPreferences("LeeOfficePrefs", MODE_PRIVATE);
        boolean largeText = prefs.getBoolean("large_font", false);
        TextView tvLogo = findViewById(R.id.tvLogo);
        if (largeText) {
            tvLogo.setTextSize(28f);
        }

        // סעיף 6.2: משיכת נתונים מ-Web API חיצוני בזמן אמת
        fetchLiveRateFromApi();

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

    private void fetchLiveRateFromApi() {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                URL url = new URL("https://open.er-api.com/v6/latest/USD");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) sb.append(line);
                reader.close();

                JSONObject json = new JSONObject(sb.toString());
                double ilsRate = json.getJSONObject("rates").getDouble("ILS");

                new Handler(Looper.getMainLooper()).post(() -> {
                    TextView banner = findViewById(R.id.bannerCustomPrint);
                    banner.setText("פיתוח תמונות פוטו במגוון גדלים | שער יציג: " + String.format("%.2f ₪", ilsRate));
                });
            } catch (Exception ignored) {
                // במקרה שאין אינטרנט, נשאר הטקסט המקורי בלי קריסה
            }
        });
    }
}