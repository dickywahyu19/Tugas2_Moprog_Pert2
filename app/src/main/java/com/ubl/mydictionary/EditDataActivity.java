package com.ubl.mydictionary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditDataActivity extends AppCompatActivity {

    private EditText etEditEnglish, etEditIndonesia;
    private DictionaryDbHelper dbHelper;
    private int wordId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_data);

        etEditEnglish = findViewById(R.id.etEditEnglish);
        etEditIndonesia = findViewById(R.id.etEditIndonesia);
        Button btnUpdateData = findViewById(R.id.btnUpdateData);
        dbHelper = new DictionaryDbHelper(this);

        // Nangkep data yang dikirim dari halaman List
        wordId = getIntent().getIntExtra("ID", -1);
        String oldEnglish = getIntent().getStringExtra("ENGLISH");
        String oldIndonesia = getIntent().getStringExtra("INDONESIA");


        etEditEnglish.setText(oldEnglish);
        etEditIndonesia.setText(oldIndonesia);

     \
        btnUpdateData.setOnClickListener(v -> {
            String newEng = etEditEnglish.getText().toString().trim();
            String newInd = etEditIndonesia.getText().toString().trim();

            if (newEng.isEmpty() || newInd.isEmpty()) {
                Toast.makeText(EditDataActivity.this, "Tolong isi semua kolom", Toast.LENGTH_SHORT).show();
                return;
            }

            int rowsAffected = dbHelper.updateEntry(wordId, newEng, newInd);
            if (rowsAffected > 0) {
                Toast.makeText(EditDataActivity.this, "Data berhasil diupdate!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(EditDataActivity.this, "Gagal update data", Toast.LENGTH_SHORT).show();
            }
        });
    }
}