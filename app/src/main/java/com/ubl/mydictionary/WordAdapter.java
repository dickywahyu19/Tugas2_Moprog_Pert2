package com.ubl.mydictionary;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class WordAdapter extends RecyclerView.Adapter<WordAdapter.WordViewHolder> {

    private List<Word> wordList;
    private int selectedPosition = RecyclerView.NO_POSITION;

    public WordAdapter(List<Word> wordList) {
        this.wordList = wordList;
    }

    public void setWords(List<Word> words) {
        this.wordList = words;
        this.selectedPosition = RecyclerView.NO_POSITION; // Reset pilihan setiap data berubah
        notifyDataSetChanged();
    }

    // Fungsi buat ngambil kata yang lagi dipilih (dicentang)
    public Word getSelectedWord() {
        if (selectedPosition != RecyclerView.NO_POSITION) {
            return wordList.get(selectedPosition);
        }
        return null;
    }

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_word, parent, false);
        return new WordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WordViewHolder holder, int position) {
        Word word = wordList.get(position);
        holder.tvWordItem.setText(word.english + " -> " + word.indonesia);

        // Nyalain radio button kalau baris ini yang dipilih
        holder.rbSelect.setChecked(position == selectedPosition);

        // Kalau barisnya diklik, pindahin pilihan ke sini
        holder.itemView.setOnClickListener(v -> {
            int previousPosition = selectedPosition;
            selectedPosition = holder.getAdapterPosition();
            notifyItemChanged(previousPosition); // Matiin bulatan yg lama
            notifyItemChanged(selectedPosition); // Nyalain bulatan yg baru
        });
    }

    @Override
    public int getItemCount() {
        return wordList == null ? 0 : wordList.size();
    }

    static class WordViewHolder extends RecyclerView.ViewHolder {
        TextView tvWordItem;
        RadioButton rbSelect;

        public WordViewHolder(@NonNull View itemView) {
            super(itemView);
            tvWordItem = itemView.findViewById(R.id.tvWordItem);
            rbSelect = itemView.findViewById(R.id.rbSelect);
        }
    }
}