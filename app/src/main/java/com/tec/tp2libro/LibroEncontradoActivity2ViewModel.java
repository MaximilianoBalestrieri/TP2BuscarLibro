package com.tec.tp2libro;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.tec.tp2libro.libros.Libros;

public class LibroEncontradoActivity2ViewModel extends AndroidViewModel {
    private MutableLiveData<Libros>librosMutableLiveData;

    public LibroEncontradoActivity2ViewModel(@NonNull Application application) {
        super(application);
    }

    public MutableLiveData<Libros> getLibrosMutableLiveData() {
        if(librosMutableLiveData==null){
            librosMutableLiveData=new MutableLiveData<>();

        }
        return librosMutableLiveData;
    }
}
