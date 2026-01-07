package com.josef.notesandcategories;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.josef.notesandcategories.model.database.AppDatabase;
import com.josef.notesandcategories.model.entity.Note;
import com.josef.notesandcategories.model.relation.CategoryWithNotes;
import com.josef.notesandcategories.ui.adapter.CategoryAdapter;
import com.josef.notesandcategories.ui.adapter.SearchAdapter;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AppDatabase db;
    private RecyclerView recyclerView;
    private EditText edtSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);

        recyclerView = findViewById(R.id.recyclerCategories);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        edtSearch = findViewById(R.id.edtSearch);

        // Carga inicial: todas las categorías con sus notas
        loadAllCategories();

        // Búsqueda dinámica por título, contenido o categoría
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String text = "%" + s.toString() + "%";

                if (s.length() == 0) {
                    // Mostrar todas las categorías
                    loadAllCategories();
                } else {
                    // Buscar notas por título, contenido o categoría
                    List<Note> notes = db.noteDao().searchNotesByCategory(text);
                    recyclerView.setAdapter(new SearchAdapter(notes));
                }
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        // Botón para agregar nueva nota
        findViewById(R.id.btnAdd).setOnClickListener(v ->
                startActivity(new Intent(this, AddActivity.class))
        );
    }


    private void loadAllCategories() {
        List<CategoryWithNotes> data = db.categoryDao().getCategoriesWithNotes();
        recyclerView.setAdapter(new CategoryAdapter(data));
    }
}
