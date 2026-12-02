package com.example.leeofficeofrii;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PersonalDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_details);

        findViewById(R.id.btnMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        findViewById(R.id.tvLogo).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        findViewById(R.id.btnCartTop).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.step1Nav).setOnClickListener(v ->
                startActivity(new Intent(this, CustomPrintSizeActivity.class)));

        findViewById(R.id.step2Nav).setOnClickListener(v ->
                startActivity(new Intent(this, CustomPrintUploadActivity.class)));

        findViewById(R.id.btnFinishOrder).setOnClickListener(v -> {
            Toast.makeText(this, "ההזמנה נשלחה בהצלחה!", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, MainActivity.class));
        });
    }
}