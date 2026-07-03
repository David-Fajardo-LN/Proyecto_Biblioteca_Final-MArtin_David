/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BaseDeDatos.AutorData;
import Logica.Autor;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class AutorDao implements InterfazDao<Autor>{
    
    private AutorData autores;

    public AutorDao(AutorData autores) {
        this.autores = autores;
    }
 
    @Override
    public Autor buscar(String identificador) {
        return autores.obtenerAutorPorCedula(identificador);
    }

    @Override
    public void eliminar(String identificador) {
       autores.eliminarAutorPorIdentificador(identificador);
    }

    @Override
    public void agregar(Autor a) {
        autores.agregarAutor(a);
    }

    @Override
    public void actualizar(Autor a) {
       autores.actualizarAutor(a);
    }

    @Override
    public boolean existe(String identificador) {
        return autores.existeAutor(identificador);
    }
    
    public boolean tieneLibrosActivos(String identificador){
        return autores.tieneLibrosActivos(identificador);
    }

    @Override
    public ArrayList obtenerLista() {
        return autores.getAutores();
    }
    
    
}
