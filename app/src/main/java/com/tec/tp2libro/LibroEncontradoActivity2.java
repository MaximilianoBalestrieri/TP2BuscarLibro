package com.tec.tp2libro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.tec.tp2libro.databinding.ActivityLibroEncontrado2Binding;
import com.tec.tp2libro.libros.Libros;

public class LibroEncontradoActivity2 extends AppCompatActivity {
    private ActivityLibroEncontrado2Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLibroEncontrado2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //  Crea un nuevo Intent para volver a la primera actividad
                Intent intent = new Intent(LibroEncontradoActivity2.this, MainActivity.class);
                //  Añade banderas para limpiar la pila de actividades (opcional pero recomendado)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                // Cierra la actividad actual para volver a la anterior
                finish();
            }
        });
        // Obtiene el objeto Libros del Intent
        Libros libro = (Libros) getIntent().getSerializableExtra("libro_encontrado");

        if (libro != null) {
            // Asigna los valores a los TextViews
            binding.tvTitulo.setText(libro.getTitulo());
            binding.tvIsnb.setText("ISBN: " + libro.getIsnb());
            binding.tvAutor.setText("Autor: " + libro.getAutor());
            binding.tvEditorial.setText("Editorial: " + libro.getEditorial());
            binding.tvDescripcion.setText("Descripción: " + libro.getDescripcion());
            binding.tvEtiquetas.setText("Etiquetas: " + libro.getEtiqueta());
            binding.tvAnio.setText("Año: " + String.valueOf(libro.getAnio()));
            binding.tvPaginas.setText("Páginas: " + String.valueOf(libro.getPaginas()));
        } else {
            // Maneja el caso en que el objeto sea nulo
            Toast.makeText(this, "Error al cargar los datos del libro.", Toast.LENGTH_SHORT).show();
            finish(); // Cierra la Activity
        }
    }

}
