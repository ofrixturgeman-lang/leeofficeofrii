package com.example.leeofficeofrii;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FileUploadActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_upload);

        findViewById(R.id.btnMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        findViewById(R.id.tvLogo).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        findViewById(R.id.btnCartTop).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.btnFromDevice).setOnClickListener(v ->
                Toast.makeText(this, "פתיחת בוחר הקבצים...", Toast.LENGTH_SHORT).show());

        findViewById(R.id.btnFromDropbox).setOnClickListener(v ->
                Toast.makeText(this, "אפשרות זו תהיה זמינה בקרוב", Toast.LENGTH_SHORT).show());

        findViewById(R.id.btnDragHere).setOnClickListener(v ->
                Toast.makeText(this, "נבחר קובץ להדפסה", Toast.LENGTH_SHORT).show());

        findViewById(R.id.tabEditFiles).setOnClickListener(v ->
                startActivity(new Intent(this, PrintSettingsActivity.class)));

        findViewById(R.id.btnContinuePrint).setOnClickListener(v ->
                startActivity(new Intent(this, PrintSettingsActivity.class)));
    }
}