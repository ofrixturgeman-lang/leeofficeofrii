package com.example.leeofficeofrii;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import java.util.HashMap;
import java.util.Map;

public class PersonalDetailsActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_details);

        // אתחול ישיר של Firebase למניעת שגיאת אתחול
        initFirebaseIfNeeded();

        dbHelper = new DatabaseHelper(this);
        EditText etFirst = findViewById(R.id.etFirstName);
        EditText etLast = findViewById(R.id.etLastName);
        EditText etPhone = findViewById(R.id.etPhone);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etCity = findViewById(R.id.etCity);
        EditText etStreet = findViewById(R.id.etStreet);
        EditText etHouse = findViewById(R.id.etHouse);
        EditText etApt = findViewById(R.id.etApt);

        // סעיף 7.3: טעינת טיוטה מקומית מ-SQLite
        String[] draft = dbHelper.getLastDraft();
        if (draft != null) {
            etFirst.setText(draft[0]);
            etPhone.setText(draft[1]);
            etCity.setText(draft[2]);
        }

        findViewById(R.id.btnMenu).setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        findViewById(R.id.tvLogo).setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        findViewById(R.id.btnCartTop).setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        findViewById(R.id.step1Nav).setOnClickListener(v -> startActivity(new Intent(this, CustomPrintSizeActivity.class)));
        findViewById(R.id.step2Nav).setOnClickListener(v -> startActivity(new Intent(this, CustomPrintUploadActivity.class)));

        findViewById(R.id.btnFinishOrder).setOnClickListener(v -> {
            initFirebaseIfNeeded();

            String firstName = etFirst.getText().toString().trim();
            String lastName = etLast.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String city = etCity.getText().toString().trim();
            String street = etStreet.getText().toString().trim();
            String house = etHouse.getText().toString().trim();
            String apt = etApt.getText().toString().trim();

            if (firstName.isEmpty()) {
                etFirst.setError("נא להזין שם פרטי");
                return;
            }

            // שמירת טיוטה מקומית (SQLite)
            dbHelper.saveDraft(firstName, phone, city);

            FirebaseFirestore db = FirebaseFirestore.getInstance();

            // שמירת כל פרטי המשתמש ב-Firebase (אוסף users)
            Map<String, Object> user = new HashMap<>();
            user.put("firstName", firstName);
            user.put("lastName", lastName);
            user.put("phone", phone);
            user.put("email", email);
            user.put("city", city);
            user.put("street", street);
            user.put("house", house);
            user.put("apt", apt);
            user.put("createdAt", System.currentTimeMillis());
            db.collection("users").add(user);

            // סעיף 7.1: שמירת ההזמנה ב-Firebase Firestore (אוסף orders) כולל הקובץ שהועלה
            String uploadedFile = getSharedPreferences("LeeOfficePrefs", MODE_PRIVATE)
                    .getString("last_uploaded_file", "לא הועלה קובץ");

            Map<String, Object> order = new HashMap<>();
            order.put("firstName", firstName);
            order.put("lastName", lastName);
            order.put("phone", phone);
            order.put("email", email);
            order.put("city", city);
            order.put("street", street);
            order.put("house", house);
            order.put("apt", apt);
            order.put("uploadedFile", uploadedFile);
            order.put("status", "בהכנה");
            order.put("createdAt", System.currentTimeMillis());

            // ניקוי הקובץ מהמכשיר כדי שלא יופיע בהזמנה הבאה
            getSharedPreferences("LeeOfficePrefs", MODE_PRIVATE).edit().remove("last_uploaded_file").apply();

            Context appContext = getApplicationContext();

            db.collection("orders")
                    .add(order)
                    .addOnSuccessListener(docRef -> {
                        Toast.makeText(appContext, "ההזמנה נשמרה! תישלח התראה כשהיא תהיה מוכנה", Toast.LENGTH_LONG).show();
                        listenForOrderReady(appContext, docRef.getId());
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(appContext, "שגיאה בשמירה: " + e.getMessage(), Toast.LENGTH_LONG).show());

            startActivity(new Intent(this, MainActivity.class));
        });
    }

    // מאזין לשינוי סטטוס ההזמנה ב-Firebase ומפעיל התראה רק כשהסטטוס משתנה ל-"מוכנה"
    private void listenForOrderReady(Context appContext, String orderId) {
        final ListenerRegistration[] registration = new ListenerRegistration[1];
        registration[0] = FirebaseFirestore.getInstance()
                .collection("orders")
                .document(orderId)
                .addSnapshotListener((snapshot, e) -> {
                    if (e != null || snapshot == null || !snapshot.exists()) return;
                    String status = snapshot.getString("status");
                    if ("מוכנה".equals(status)) {
                        scheduleOrderNotification(appContext);
                        if (registration[0] != null) {
                            registration[0].remove();
                        }
                    }
                });
    }

    private void initFirebaseIfNeeded() {
        if (FirebaseApp.getApps(this).isEmpty()) {
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setProjectId("lee-office-ofrii")
                    .setApplicationId("1:275542409838:android:fbbf43e4573d5c6427dc7f")
                    .setApiKey("AIzaSyD_MgYSECvpj0WLdCiFbyNAPYhLECGIaA0")
                    .setStorageBucket("lee-office-ofrii.firebasestorage.app")
                    .build();
            FirebaseApp.initializeApp(this, options);
        }
    }

    private void scheduleOrderNotification(Context appContext) {
        Intent intent = new Intent(appContext, OrderNotificationReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                appContext, 0, intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        AlarmManager alarmManager = (AlarmManager) appContext.getSystemService(ALARM_SERVICE);
        if (alarmManager != null) {
            long triggerTime = System.currentTimeMillis() + 1000;
            alarmManager.set(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
        }
    }
}