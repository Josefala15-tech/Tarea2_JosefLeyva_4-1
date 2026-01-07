package com.josef.notesandcategories.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.josef.notesandcategories.R;
import com.josef.notesandcategories.model.entity.Category;
import com.josef.notesandcategories.model.entity.Note;
import com.josef.notesandcategories.model.relation.CategoryWithNotes;

import java.util.ArrayList;
import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_NOTE = 1;

    private final List<Object> items = new ArrayList<>();

    // Constructor: transforma la lista de categorías con notas en lista plana (header + notas)
    public CategoryAdapter(List<CategoryWithNotes> data) {
        for (CategoryWithNotes c : data) {
            items.add(c.category); // Header de categoría
            items.addAll(c.notes); // Todas las notas de la categoría
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (items.get(position) instanceof Note) {
            return TYPE_NOTE;
        } else {
            return TYPE_HEADER;
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_category_header, parent, false);
            return new HeaderViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_note, parent, false);
            return new NoteViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (getItemViewType(position) == TYPE_HEADER) {
            Category category = (Category) items.get(position);
            ((HeaderViewHolder) holder).txtCategoryName.setText(category.category_name);
        } else {
            Note note = (Note) items.get(position);
            NoteViewHolder noteHolder = (NoteViewHolder) holder;
            noteHolder.txtNoteTitle.setText(note.note_title);
            noteHolder.txtContent.setText(note.note_content);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // ViewHolder para encabezado de categoría
    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView txtCategoryName;

        HeaderViewHolder(View itemView) {
            super(itemView);
            txtCategoryName = itemView.findViewById(R.id.txtCategoryName);
        }
    }

    // ViewHolder para cada nota
    static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView txtNoteTitle, txtContent;

        NoteViewHolder(View itemView) {
            super(itemView);
            txtNoteTitle = itemView.findViewById(R.id.txtNoteTitle);
            txtContent = itemView.findViewById(R.id.txtContent);
        }
    }
}


