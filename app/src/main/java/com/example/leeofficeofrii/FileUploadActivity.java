package com.example.leeofficeofrii;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.firestore.FirebaseFirestore;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileUploadActivity extends AppCompatActivity {

    private Button btnDragHere;
    private LinearLayout filesListContainer;
    private TextView tvEmptyFiles;
    private SharedPreferences prefs;
    private final List<String> uploadedFiles = new ArrayList<>();

    private final ActivityResultLauncher<String> filePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) uploadUriToFirestore(uri);
            });

    private final ActivityResultLauncher<Void> cameraLauncher =
            registerForActivityResult(new ActivityResultContracts.TakePicturePreview(), bitmap -> {
                if (bitmap != null) uploadBitmapToFirestore(bitmap);
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_upload);

        initFirebaseIfNeeded();

        prefs = getSharedPreferences("LeeOfficePrefs", MODE_PRIVATE);
        btnDragHere = findViewById(R.id.btnDragHere);
        filesListContainer = findViewById(R.id.filesListContainer);
        tvEmptyFiles = findViewById(R.id.tvEmptyFiles);

        findViewById(R.id.btnMenu).setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        findViewById(R.id.tvLogo).setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        findViewById(R.id.btnCartTop).setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.btnFromDevice).setOnClickListener(v -> filePickerLauncher.launch("*/*"));

        findViewById(R.id.btnFromDropbox).setOnClickListener(v ->
                Toast.makeText(this, "אפשרות זו תהיה זמינה בקרוב", Toast.LENGTH_SHORT).show());

        btnDragHere.setOnClickListener(v -> cameraLauncher.launch(null));

        findViewById(R.id.tabEditFiles).setOnClickListener(v ->
                startActivity(new Intent(this, PrintSettingsActivity.class)));

        findViewById(R.id.btnContinuePrint).setOnClickListener(v ->
                startActivity(new Intent(this, PrintSettingsActivity.class)));

        refreshFilesList();
    }

    private void addFileToList(String fileName) {
        // ניקוי נתיב ארוך כדי שיוצג רק שם הקובץ
        String cleanName = fileName.contains("/") ? fileName.substring(fileName.lastIndexOf("/") + 1) : fileName;
        uploadedFiles.add(cleanName);
        saveOrderedFilesToPrefs();
        refreshFilesList();
    }

    private void saveOrderedFilesToPrefs() {
        if (uploadedFiles.isEmpty()) {
            prefs.edit().remove("last_uploaded_file").apply();
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < uploadedFiles.size(); i++) {
                if (i > 0) sb.append(" , ");
                sb.append((i + 1)).append(". ").append(uploadedFiles.get(i));
            }
            prefs.edit().putString("last_uploaded_file", sb.toString()).apply();
        }
    }

    private void refreshFilesList() {
        filesListContainer.removeAllViews();

        if (uploadedFiles.isEmpty()) {
            tvEmptyFiles.setVisibility(View.VISIBLE);
            return;
        }
        tvEmptyFiles.setVisibility(View.GONE);

        for (int i = 0; i < uploadedFiles.size(); i++) {
            final int index = i;
            String fileName = uploadedFiles.get(i);

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setBackgroundColor(Color.parseColor("#F5F5F5"));
            row.setPadding(20, 16, 20, 16);

            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            rowParams.setMargins(0, 0, 0, 12);
            row.setLayoutParams(rowParams);

            TextView tvName = new TextView(this);
            tvName.setText((index + 1) + ". " + fileName);
            tvName.setTextColor(Color.parseColor("#333333"));
            tvName.setTextSize(14);
            LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            tvName.setLayoutParams(textParams);

            Button btnUp = createSmallButton("▲");
            btnUp.setEnabled(index > 0);
            btnUp.setOnClickListener(v -> {
                Collections.swap(uploadedFiles, index, index - 1);
                saveOrderedFilesToPrefs();
                refreshFilesList();
            });

            Button btnDown = createSmallButton("▼");
            btnDown.setEnabled(index < uploadedFiles.size() - 1);
            btnDown.setOnClickListener(v -> {
                Collections.swap(uploadedFiles, index, index + 1);
                saveOrderedFilesToPrefs();
                refreshFilesList();
            });

            Button btnDelete = createSmallButton("✕");
            btnDelete.setTextColor(Color.parseColor("#D32F2F"));
            btnDelete.setOnClickListener(v -> {
                uploadedFiles.remove(index);
                saveOrderedFilesToPrefs();
                refreshFilesList();
            });

            row.addView(tvName);
            row.addView(btnUp);
            row.addView(btnDown);
            row.addView(btnDelete);

            filesListContainer.addView(row);
        }
    }

    private Button createSmallButton(String text) {
        Button btn = new Button(this);
        btn.setText(text);
        btn.setTextSize(13);
        btn.setPadding(0, 0, 0, 0);
        btn.setBackgroundColor(Color.TRANSPARENT);
        btn.setTextColor(Color.parseColor("#3A7FA2"));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(90, 90);
        btn.setLayoutParams(params);
        return btn;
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

    private void uploadUriToFirestore(Uri uri) {
        initFirebaseIfNeeded();
        String fileName = uri.getLastPathSegment();
        if (fileName == null) fileName = "file_" + System.currentTimeMillis();

        addFileToList(fileName);
        Toast.makeText(this, "שומר קובץ בענן...", Toast.LENGTH_SHORT).show();

        final String finalFileName = fileName;
        new Thread(() -> {
            try {
                InputStream inputStream = getContentResolver().openInputStream(uri);
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int bytesRead;
                while (inputStream != null && (bytesRead = inputStream.read(buffer)) != -1) {
                    baos.write(buffer, 0, bytesRead);
                }
                if (inputStream != null) inputStream.close();

                byte[] fileBytes = baos.toByteArray();
                String encodedFile = fileBytes.length < 500000
                        ? Base64.encodeToString(fileBytes, Base64.DEFAULT)
                        : "file_saved_metadata_only";

                Map<String, Object> uploadData = new HashMap<>();
                uploadData.put("type", "file");
                uploadData.put("fileName", finalFileName);
                uploadData.put("fileUri", uri.toString());
                uploadData.put("fileData", encodedFile);
                uploadData.put("timestamp", System.currentTimeMillis());

                FirebaseFirestore.getInstance()
                        .collection("uploads")
                        .add(uploadData)
                        .addOnSuccessListener(docRef -> runOnUiThread(() ->
                                Toast.makeText(this, "הקובץ נשמר בהצלחה ב-Firebase!", Toast.LENGTH_SHORT).show()))
                        .addOnFailureListener(e -> runOnUiThread(() ->
                                Toast.makeText(this, "שגיאת Firebase: " + e.getMessage(), Toast.LENGTH_LONG).show()));

            } catch (Exception e) {
                runOnUiThread(() ->
                        Toast.makeText(this, "שגיאה בקריאת הקובץ: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    private void uploadBitmapToFirestore(Bitmap bitmap) {
        initFirebaseIfNeeded();
        String photoName = "cam_" + System.currentTimeMillis() + ".jpg";

        addFileToList(photoName);
        Toast.makeText(this, "שומר צילום בענן...", Toast.LENGTH_SHORT).show();

        new Thread(() -> {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, baos);
            String encodedImage = Base64.encodeToString(baos.toByteArray(), Base64.DEFAULT);

            Map<String, Object> uploadData = new HashMap<>();
            uploadData.put("type", "camera_photo");
            uploadData.put("fileName", photoName);
            uploadData.put("fileData", encodedImage);
            uploadData.put("timestamp", System.currentTimeMillis());

            FirebaseFirestore.getInstance()
                    .collection("uploads")
                    .add(uploadData)
                    .addOnSuccessListener(docRef -> runOnUiThread(() ->
                            Toast.makeText(this, "הצילום נשמר בהצלחה ב-Firebase!", Toast.LENGTH_SHORT).show()))
                    .addOnFailureListener(e -> runOnUiThread(() ->
                            Toast.makeText(this, "שגיאת Firebase: " + e.getMessage(), Toast.LENGTH_LONG).show()));
        }).start();
    }
}