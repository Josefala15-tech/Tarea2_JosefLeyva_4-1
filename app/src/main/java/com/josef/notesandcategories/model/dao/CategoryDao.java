package com.josef.notesandcategories.model.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import com.josef.notesandcategories.model.entity.Category;
import com.josef.notesandcategories.model.relation.CategoryWithNotes;

import java.util.List;

@Dao
public interface CategoryDao {

    @Insert
    long insert(Category category);

    @Transaction
    @Query("SELECT * FROM categories")
    List<CategoryWithNotes> getCategoriesWithNotes();

    @Query("SELECT * FROM categories")
    List<Category> getAllCategories();


    @Query("SELECT * FROM categories WHERE category_name = :name LIMIT 1")
    Category getCategoryByName(String name);
}

