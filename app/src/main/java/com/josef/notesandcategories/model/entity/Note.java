package com.josef.notesandcategories.model.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notes")
public class Note {
    @PrimaryKey(autoGenerate = true)
    public int note_id;

    public String note_title;
    public String note_content;
    public long created_at;

    public int category_id;
}

