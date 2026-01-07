package com.josef.notesandcategories.model.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.josef.notesandcategories.model.entity.Note;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void insert(Note note);

    @Query("SELECT * FROM notes WHERE category_id = :categoryId")
    List<Note> getNotesByCategory(int categoryId);

    // Búsqueda dinámica por título o contenido
    @Query("SELECT * FROM notes WHERE note_title LIKE :text OR note_content LIKE :text")
    List<Note> searchNotes(String text);

    // Búsqueda dinámica por título, contenido o categoría
    @Query("SELECT n.* FROM notes n " +
            "INNER JOIN categories c ON n.category_id = c.category_id " +
            "WHERE n.note_title LIKE :text OR n.note_content LIKE :text OR c.category_name LIKE :text")
    List<Note> searchNotesByCategory(String text);
}
