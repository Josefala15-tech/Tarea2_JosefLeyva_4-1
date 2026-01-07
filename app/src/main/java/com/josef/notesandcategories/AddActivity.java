package com.josef.notesandcategories;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.josef.notesandcategories.model.database.AppDatabase;
import com.josef.notesandcategories.model.entity.Category;
import com.josef.notesandcategories.model.entity.Note;

import java.util.ArrayList;
import java.util.List;

public class AddActivity extends AppCompatActivity {

    private EditText edtTitle, edtContent, edtNewCategory;
    private Spinner spinnerCategory;
    private Button btnSaveNote, btnSaveCategory;

    private AppDatabase db;
    private List<Category> categories;
    private ArrayAdapter<Category> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        edtTitle = findViewById(R.id.edtNoteTitle);
        edtContent = findViewById(R.id.edtNoteContent);
        edtNewCategory = findViewById(R.id.edtNewCategory);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnSaveNote = findViewById(R.id.btnSaveNote);
        btnSaveCategory = findViewById(R.id.btnSaveCategory);

        db = AppDatabase.getInstance(this);

        loadCategoriesIntoSpinner();

        btnSaveCategory.setOnClickListener(v -> saveCategory());
        btnSaveNote.setOnClickListener(v -> saveNote());
    }

    private void loadCategoriesIntoSpinner() {
        categories = new ArrayList<>(db.categoryDao().getAllCategories());
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        // Deshabilitar botón guardar nota si no hay categorías
        btnSaveNote.setEnabled(!categories.isEmpty());
    }

    private void saveCategory() {
        String newCategoryName = edtNewCategory.getText().toString().trim();
        if (newCategoryName.isEmpty()) {
            Toast.makeText(this, "Escribe un nombre de categoría", Toast.LENGTH_SHORT).show();
            return;
        }

        // Evitar duplicados
        Category existing = db.categoryDao().getCategoryByName(newCategoryName);
        if (existing != null) {
            Toast.makeText(this, "La categoría ya existe", Toast.LENGTH_SHORT).show();
            return;
        }

        // Guardar nueva categoría
        Category newCat = new Category();
        newCat.category_name = newCategoryName;
        db.categoryDao().insert(newCat);

        // Actualizar lista y Spinner
        categories.clear();
        categories.addAll(db.categoryDao().getAllCategories());
        adapter.notifyDataSetChanged();
        spinnerCategory.setSelection(categories.size() - 1);
        edtNewCategory.setText("");
        btnSaveNote.setEnabled(true);

        Toast.makeText(this, "Categoría guardada", Toast.LENGTH_SHORT).show();
    }

    private void saveNote() {
        String title = edtTitle.getText().toString().trim();
        String content = edtContent.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "El título es obligatorio", Toast.LENGTH_SHORT).show();
            return;
        }

        Category selected = (Category) spinnerCategory.getSelectedItem();
        if (selected == null) {
            Toast.makeText(this, "Selecciona o crea una categoría primero", Toast.LENGTH_SHORT).show();
            return;
        }

        // Guardar nota
        Note note = new Note();
        note.note_title = title;
        note.note_content = content;
        note.category_id = selected.category_id;
        note.created_at = System.currentTimeMillis();

        db.noteDao().insert(note);

        Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show();
        finish(); // Cierra AddActivity
    }
}




