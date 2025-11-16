package com.example.zad15;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    private List<Note> notes;
    private OnNoteClickListener listener;

    public interface OnNoteClickListener {
        void onNoteClick(long noteId);
    }

    public NoteAdapter(List<Note> notes, OnNoteClickListener listener) {
        this.notes = notes;
        this.listener = listener;
    }

    public static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView noteIdText, noteText;

        public NoteViewHolder(View itemView) {
            super(itemView);
            noteIdText = itemView.findViewById(R.id.noteIdText);
            noteText = itemView.findViewById(R.id.noteText);
        }
    }

    @Override
    public NoteViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(NoteViewHolder holder, int position) {
        Note note = notes.get(position);

        holder.noteIdText.setText("ID: " + note.getId());
        holder.noteText.setText(note.getText());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onNoteClick(note.getId());
        });
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }
}
