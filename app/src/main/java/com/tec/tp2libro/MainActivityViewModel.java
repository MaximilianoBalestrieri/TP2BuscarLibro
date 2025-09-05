package com.tec.tp2libro;

import android.app.Application;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.tec.tp2libro.libros.Libros;

import java.util.Arrays;
import java.util.List;

public class MainActivityViewModel extends AndroidViewModel {
    private List<Libros> listalibros = Arrays.asList(
            new Libros("Despierta", "1234", "Antony de Melo", "Mundo", "Es un libro que despierta el alma", "Fantasia", 1985, 150),
            new Libros("Guerra de los mundos", "1235", " H.G. Wells", "William Heinemann", "Relata como los extraterrestres invaden la tierra", "Ciencia ficcion", 1897, 180),
            new Libros("Habitos Atomicos", "1236", "James Clear", "Nueva Lente", "presenta un sistema práctico para construir buenos hábitos", "Autoayuda", 2010, 110)
    );
    private MutableLiveData<Libros> mutableLibro = new MutableLiveData<>();
    private MutableLiveData<String> mutableError = new MutableLiveData<>();

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public void buscarLibro(String titulo) {
        Libros libroEncontrado = null;
        for (Libros libro : listalibros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo.trim())) {
                libroEncontrado = libro;
                break; // Se encontró el libro, salimos del bucle
            }
        }

        if (libroEncontrado != null) {
            mutableLibro.setValue(libroEncontrado);
            mutableError.setValue(null); // Limpiamos el error
        } else {
            mutableLibro.setValue(null); // Limpiamos el libro
            mutableError.setValue("No se encontró el libro");
        }
    }

    public LiveData<Libros> getMutableLibro() {
        return mutableLibro;
    }

    public LiveData<String> getMutableError() {
        return mutableError;
    }
}