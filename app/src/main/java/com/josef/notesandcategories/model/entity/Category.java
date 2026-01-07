package com.josef.notesandcategories.model.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "categories")
public class Category {
    @PrimaryKey(autoGenerate = true)
    public int category_id;

    public String category_name;

    @Override
    public String toString() {
        return category_name; // Para que el Spinner muestre solo el nombre
    }
}



