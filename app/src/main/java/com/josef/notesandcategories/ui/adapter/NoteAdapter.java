package com.josef.notesandcategories.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.josef.notesandcategories.R;
import com.josef.notesandcategories.model.entity.Note;

import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.ViewHolder> {

    private final List<Note> notes;

    public NoteAdapter(List<Note> notes) {
        this.notes = notes;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_note, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.txtNoteTitle.setText(notes.get(position).note_title);
        holder.txtContent.setText(notes.get(position).note_content);
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNoteTitle;
        TextView txtContent;

        ViewHolder(View itemView) {
            super(itemView);
            txtNoteTitle = itemView.findViewById(R.id.txtNoteTitle);
            txtContent = itemView.findViewById(R.id.txtContent);
        }
    }
}

