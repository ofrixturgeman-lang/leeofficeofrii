package com.example.leeofficeofrii;


import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

public class PrintSettingsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_print_settings);

        setupSpinner(R.id.spPaperType, new String[]{"רגיל 80 גרם", "כרומו 170 גרם", "מדבקה"});
        setupSpinner(R.id.spPaperSize, new String[]{"A4 (21*29.7 ס\"מ)", "A3", "A5"});
        setupSpinner(R.id.spPrintColor, new String[]{"שחור לבן", "צבעוני"});
        setupSpinner(R.id.spPrintSide, new String[]{"חד צדדי", "דו צדדי"});
        setupSpinner(R.id.spOrientation, new String[]{"לאורך", "לרוחב"});
        setupSpinner(R.id.spPageSplit, new String[]{"ללא חלוקה", "2 עמודים בדף", "4 עמודים בדף"});
        setupSpinner(R.id.spBinding, new String[]{"ללא כריכה", "ספירלה פלסטיק", "ספירלה מתכת", "סיכות"});

        findViewById(R.id.btnMenu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        findViewById(R.id.tvLogo).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        findViewById(R.id.btnCartTop).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.btnSavePrintSettings).setOnClickListener(v ->
                startActivity(new Intent(this, PersonalDetailsActivity.class)));
    }

    private void setupSpinner(int spinnerId, String[] items) {
        Spinner spinner = findViewById(spinnerId);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, items);
        spinner.setAdapter(adapter);
    }
}