/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BaseDeDatos.LibroData;
import Logica.Libro;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class LibroDao implements InterfazDao<Libro>{
    
    private LibroData libros;

    public LibroDao(LibroData libros) {
        this.libros = libros;
    }

    @Override
    public Libro buscar(String isbn) {
        return libros.obtenerLibroPorISBN(isbn);
    }

    @Override
    public void eliminar(String isbn) {
        libros.eliminarLibroPorISBN(isbn);
    }

    @Override
    public void agregar(Libro l) {
        libros.agregarLibro(l);
    }

    @Override
    public void actualizar(Libro l) {
        libros.actualizarLibro(l);
    }

    @Override
    public boolean existe(String isbn) {
        return libros.existeLibroPorISBN(isbn);
    }

    @Override
    public ArrayList obtenerLista() {
        return libros.getLibros();
    }
    
    
}
