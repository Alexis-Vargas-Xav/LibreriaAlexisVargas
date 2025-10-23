
package com.mycompany.biblioteca;

import java.util.ArrayList;

/**
 *
 * @author SO_LAB1_PC05
 */
public class Libro {
    private Libro libro;
    private int codigo;
    private ArrayList<String> libros;

    public Libro(Libro libro, int codigo, ArrayList<String> libros) {
        this.libro = libro;
        this.codigo = codigo;
        this.libros = libros;
    }
    
    public boolean agregarLibros(Libro libro){
        return true;
    }
    
    public boolean mostrarLibros(Libro libro){
        return false;
    }
}
