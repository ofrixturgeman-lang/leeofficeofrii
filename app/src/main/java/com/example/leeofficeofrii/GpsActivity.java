package com.example.leeofficeofrii;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.util.Locale;

public class GpsActivity extends AppCompatActivity {
    // קואורדינטות החנות (באר שבע)
    private static final double STORE_LAT = 31.2518;
    private static final double STORE_LNG = 34.7913;

    private LocationManager locationManager;
    private EditText etLocation;
    private WebView mapWebView;

    private final ActivityResultLauncher<String> locationPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
                if (granted) startGpsUpdates();
                else Toast.makeText(this, "נדרשת הרשאת מיקום להפעלת GPS", Toast.LENGTH_SHORT).show();
            });

    private final LocationListener locationListener = new LocationListener() {
        @Override
        public void onLocationChanged(@NonNull Location loc) {
            updateDistanceAndMap(loc);
            // עוצרים אחרי קבלת מיקום מדויק ראשון כדי לחסוך סוללה
            if (locationManager != null) {
                locationManager.removeUpdates(this);
            }
        }

        @Override
        public void onProviderEnabled(@NonNull String provider) {}

        @Override
        public void onProviderDisabled(@NonNull String provider) {}
    };

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gps);

        etLocation = findViewById(R.id.etCurrentLocation);
        mapWebView = findViewById(R.id.mapWebView);

        // טעינת מפת Google Maps אמיתית בתוך המסך
        WebSettings settings = mapWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        mapWebView.setWebViewClient(new WebViewClient());
        mapWebView.loadUrl("https://maps.google.com/maps?q=" + STORE_LAT + "," + STORE_LNG + "&z=15&output=embed");

        findViewById(R.id.btnMenu).setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        findViewById(R.id.tvLogo).setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        findViewById(R.id.btnPrintTop).setOnClickListener(v -> startActivity(new Intent(this, FileUploadActivity.class)));
        findViewById(R.id.btnCartTop).setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));

        // סעיף 10.6: בדיקת הרשאה והפעלת GPS פעיל
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            startGpsUpdates();
        } else {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION);
        }

        // סעיף 9.4: פתיחת מסלול ניווט ב-Google Maps
        findViewById(R.id.btnStartNavigation).setOnClickListener(v -> {
            Uri navUri = Uri.parse("google.navigation:q=" + STORE_LAT + "," + STORE_LNG);
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, navUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps/dir/?api=1&destination=" + STORE_LAT + "," + STORE_LNG)));
            }
        });
    }

    private void startGpsUpdates() {
        try {
            locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
            Location lastLoc = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
            if (lastLoc == null) {
                lastLoc = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
            }
            if (lastLoc != null) {
                updateDistanceAndMap(lastLoc);
            } else {
                etLocation.setText("ממתין לאות GPS...");
            }
            // בקשת עדכון מיקום חי מה-GPS
            if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 2000, 5, locationListener);
            }
        } catch (SecurityException ignored) {
        }
    }

    private void updateDistanceAndMap(Location loc) {
        float[] results = new float[1];
        Location.distanceBetween(loc.getLatitude(), loc.getLongitude(), STORE_LAT, STORE_LNG, results);
        float km = results[0] / 1000f;
        etLocation.setText(String.format(Locale.getDefault(), "מרחק מהחנות: %.2f ק\"מ", km));
        // הצגת מסלול מהמיקום הנוכחי אל החנות על גבי המפה
        String routeUrl = "https://maps.google.com/maps?saddr=" + loc.getLatitude() + "," + loc.getLongitude()
                + "&daddr=" + STORE_LAT + "," + STORE_LNG + "&output=embed";
        mapWebView.loadUrl(routeUrl);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (locationManager != null) {
            locationManager.removeUpdates(locationListener);
        }
    }
}