package com.tec.tp2libro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.tec.tp2libro.databinding.ActivityMainBinding;
import com.tec.tp2libro.libros.Libros;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainActivityViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Asegúrate de inicializar el ViewModel correctamente
        vm = new ViewModelProvider(this).get(MainActivityViewModel.class);

        // Observa si se ha encontrado un libro
        vm.getMutableLibro().observe(this, new Observer<Libros>() {
            @Override
            public void onChanged(Libros libros) {
                if (libros != null) {
                    // Si se encuentra, inicia la nueva Activity y pasa el objeto Libros
                    Intent intent = new Intent(MainActivity.this, LibroEncontradoActivity2.class);
                    intent.putExtra("libro_encontrado", libros); // Pasa el objeto completo
                    startActivity(intent);
                }
            }
        });

        // Observa los mensajes de error
        vm.getMutableError().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String mje) {
                // Muestra un Toast con el mensaje de error
                Toast.makeText(MainActivity.this, mje, Toast.LENGTH_SHORT).show();
            }
        });

        // Manejador del clic del botón
        binding.btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String titulo = binding.etTitulo.getText().toString();
                if (titulo.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Por favor, ingresa un título.", Toast.LENGTH_SHORT).show();
                } else {
                    vm.buscarLibro(titulo);
                }
            }
        });
    }
}