package com.example.leeofficeofrii;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.List;

public class OfficeCatalogActivity extends AppCompatActivity {
    private final List<String[]> productList = new ArrayList<>();
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_office_catalog);

        findViewById(R.id.btnMenu).setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        findViewById(R.id.tvLogo).setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        findViewById(R.id.btnPrintTop).setOnClickListener(v -> startActivity(new Intent(this, FileUploadActivity.class)));
        findViewById(R.id.btnCartTop).setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));

        // מוצרי ברירת מחדל
        productList.add(new String[]{"מארז 5 עטי ג'ל 0.4 - PILOT", "39.90 ₪"});
        productList.add(new String[]{"חבילת 50 עטים כדוריים - ARTI", "32.90 ₪"});
        productList.add(new String[]{"מילוי לעט ג'ל 0.4 JUICE UP", "8.90 ₪"});

        RecyclerView rv = findViewById(R.id.rvProducts);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter();
        rv.setAdapter(adapter);

        // סעיף 7.1: שליפת מוצרים מ-Firebase Firestore
        FirebaseFirestore.getInstance().collection("products").get()
                .addOnSuccessListener(snapshots -> {
                    if (!snapshots.isEmpty()) {
                        productList.clear();
                        for (DocumentSnapshot doc : snapshots) {
                            String name = doc.getString("name");
                            String price = doc.getString("price");
                            if (name != null) productList.add(new String[]{name, price != null ? price : "0 ₪"});
                        }
                        adapter.notifyDataSetChanged();
                    }
                });
    }

    class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.VH> {
        class VH extends RecyclerView.ViewHolder {
            TextView tvTitle, tvPrice;
            Button btnAdd;
            VH(LinearLayout layout, TextView t, TextView p, Button b) {
                super(layout);
                tvTitle = t; tvPrice = p; btnAdd = b;
            }
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LinearLayout card = new LinearLayout(parent.getContext());
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.setBackgroundColor(Color.parseColor("#F7F7F7"));
            card.setPadding(24, 24, 24, 24);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, 0, 0, 16);
            card.setLayoutParams(lp);

            LinearLayout textCol = new LinearLayout(parent.getContext());
            textCol.setOrientation(LinearLayout.VERTICAL);
            textCol.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));

            TextView tvTitle = new TextView(parent.getContext());
            tvTitle.setTextSize(16f);
            tvTitle.setTextColor(Color.parseColor("#222222"));

            TextView tvPrice = new TextView(parent.getContext());
            tvPrice.setTextColor(Color.parseColor("#E6007E"));

            textCol.addView(tvTitle);
            textCol.addView(tvPrice);

            Button btnAdd = new Button(parent.getContext());
            btnAdd.setText("הוסף");
            btnAdd.setBackgroundColor(Color.parseColor("#333333"));
            btnAdd.setTextColor(Color.WHITE);

            card.addView(textCol);
            card.addView(btnAdd);
            return new VH(card, tvTitle, tvPrice, btnAdd);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            String[] item = productList.get(position);
            holder.tvTitle.setText(item[0]);
            holder.tvPrice.setText(item[1]);
            holder.btnAdd.setOnClickListener(v -> {
                Toast.makeText(OfficeCatalogActivity.this, item[0] + " נוסף לסל", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(OfficeCatalogActivity.this, CartActivity.class));
            });
        }

        @Override
        public int getItemCount() {
            return productList.size();
        }
    }
}