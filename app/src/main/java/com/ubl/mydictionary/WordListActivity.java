package com.ubl.mydictionary;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class WordListActivity extends AppCompatActivity {

    private RecyclerView rvWords;
    private WordAdapter adapter;
    private List<Word> words = new ArrayList<>();
    private DictionaryDbHelper dbHelper;
    private TextView tvEmpty;
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_word_list);

        dbHelper = new DictionaryDbHelper(this);
        rvWords = findViewById(R.id.rvWords);
        tvEmpty = findViewById(R.id.tvEmpty);
        etSearch = findViewById(R.id.etSearch);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnDeleteSelected = findViewById(R.id.btnDeleteSelected);

        // INSTALASI TOMBOL EDIT BARU
        Button btnEditSelected = findViewById(R.id.btnEditSelected);

        // Setup RecyclerView
        rvWords.setLayoutManager(new LinearLayoutManager(this));
        adapter = new WordAdapter(words);
        rvWords.setAdapter(adapter);

        btnBack.setOnClickListener(v -> finish());
        btnDeleteSelected.setOnClickListener(v -> deleteSelected());

        // FUNGSI KLIK TOMBOL EDIT
        btnEditSelected.setOnClickListener(v -> {
            Word selectedWord = adapter.getSelectedWord();
            if (selectedWord == null) {
                Toast.makeText(WordListActivity.this, "Please select a word to edit", Toast.LENGTH_SHORT).show();
                return;
            }


            Intent intent = new Intent(WordListActivity.this, EditDataActivity.class);
            intent.putExtra("ID", selectedWord.id);
            intent.putExtra("ENGLISH", selectedWord.english);
            intent.putExtra("INDONESIA", selectedWord.indonesia);
            startActivity(intent);
        });

        // Fitur Search
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadWords(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        loadWords("");
    }

    private void deleteSelected() {
        Word selectedWord = adapter.getSelectedWord();

        if (selectedWord == null) {
            Toast.makeText(WordListActivity.this, "Please select a word first", Toast.LENGTH_SHORT).show();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(WordListActivity.this);
        builder.setTitle("Delete Word")
                .setMessage("Are you sure you want to delete '" + selectedWord.english + "'?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int deleted = dbHelper.deleteById(selectedWord.id);
                        if (deleted > 0) {
                            Toast.makeText(WordListActivity.this, "Word deleted", Toast.LENGTH_SHORT).show();
                            loadWords(etSearch.getText().toString());
                        }
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadWords(etSearch.getText().toString());
    }

    private void loadWords(String keyword) {
        if (dbHelper == null) return;

        if (keyword.trim().isEmpty()) {
            words = dbHelper.listAll();
        } else {
            words = dbHelper.searchWords(keyword);
        }

        adapter.setWords(words);
        updateEmptyView();
    }

    private void updateEmptyView() {
        if (tvEmpty == null) return;
        tvEmpty.setVisibility((words == null || words.isEmpty()) ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) dbHelper.close();
    }
}