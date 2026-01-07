package com.josef.notesandcategories.model.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.josef.notesandcategories.model.dao.CategoryDao;
import com.josef.notesandcategories.model.dao.NoteDao;
import com.josef.notesandcategories.model.entity.Category;
import com.josef.notesandcategories.model.entity.Note;

@Database(entities = {Category.class, Note.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase INSTANCE;

    public abstract CategoryDao categoryDao();
    public abstract NoteDao noteDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "notes_db"
                    )
                    .allowMainThreadQueries() // 👈 AQUÍ
                    .build();
        }
        return INSTANCE;
    }
}


