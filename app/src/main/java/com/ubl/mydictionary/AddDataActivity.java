package com.ubl.mydictionary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class AddDataActivity extends AppCompatActivity {
    private EditText etEnglish;
    private EditText etIndonesia;
    private TextView tvAddMessage;
    private DictionaryDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_data);

        etEnglish = findViewById(R.id.etAddEnglish);
        etIndonesia = findViewById(R.id.etAddIndonesia);
        tvAddMessage = findViewById(R.id.tvAddMessage);
        dbHelper = new DictionaryDbHelper(this);

        Button btnSave = findViewById(R.id.btnSave);
        Button btnBack = findViewById(R.id.btnBack);

        btnSave.setOnClickListener(v -> saveData());
        btnBack.setOnClickListener(v -> finish());
    }

    private void saveData() {
        // Clear previous message
        if (tvAddMessage != null) tvAddMessage.setVisibility(android.view.View.GONE);

        String english = "";
        String indonesia = "";

        if (etEnglish != null && etEnglish.getText() != null) {
            english = etEnglish.getText().toString().trim();
        }
        if (etIndonesia != null && etIndonesia.getText() != null) {
            indonesia = etIndonesia.getText().toString().trim();
        }

        long id = -1;
        if (dbHelper != null) {
            id = dbHelper.addEntry(english, indonesia);
        }

        if (id == -1) {
            if (tvAddMessage != null) {
                tvAddMessage.setText("Failed to save. Maybe word already exists.");
                tvAddMessage.setVisibility(android.view.View.VISIBLE);
            }
        } else {
            if (tvAddMessage != null) {
                tvAddMessage.setText("Saved");
                tvAddMessage.setVisibility(android.view.View.VISIBLE);
                tvAddMessage.postDelayed(() -> finish(), 800);
            } else {
                finish();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) dbHelper.close();
    }
}