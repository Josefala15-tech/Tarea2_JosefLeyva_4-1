package com.josef.notesandcategories.model.relation;

import androidx.room.Embedded;
import androidx.room.Relation;

import com.josef.notesandcategories.model.entity.Category;
import com.josef.notesandcategories.model.entity.Note;

import java.util.List;

public class CategoryWithNotes {

    @Embedded
    public Category category; // Encabezado de categoría

    @Relation(
            parentColumn = "category_id",
            entityColumn = "category_id"
    )
    public List<Note> notes; // Lista de notas categoría
}


