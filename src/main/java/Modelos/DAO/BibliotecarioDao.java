/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BaseDeDatos.BibliotecarioData;
import Logica.Bibliotecario;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class BibliotecarioDao implements InterfazDao<Bibliotecario> {
    
    private BibliotecarioData bibliotecarios;

    public BibliotecarioDao(BibliotecarioData bibliotecarios) {
        this.bibliotecarios = bibliotecarios;
    }

    @Override
    public Bibliotecario buscar(String cedula) {
        return bibliotecarios.obtenerBibliotecarioPorCedula(cedula);
    }

    @Override
    public void eliminar(String cedula) {
        bibliotecarios.eliminarBibliotecarioPorCedula(cedula);
    }

    @Override
    public void agregar(Bibliotecario b) {
        bibliotecarios.agregarBibliotecario(b);
    }

    @Override
    public void actualizar(Bibliotecario b) {
       bibliotecarios.actualizarBibliotecario(b);
    }

    @Override
    public boolean existe(String cedula) {
       return bibliotecarios.existeBibliotecario(cedula);
    }
    
    public boolean tienePermiso(String cedula){
        return bibliotecarios.tienePermisoAvanzado(cedula);
    }

    @Override
    public ArrayList obtenerLista() {
        return bibliotecarios.getBibliotecario();
    }
    
    public void eliminarPrestamoDeBibliotecario(String cedulaBibliotecario, String codigoPrestamo){
        bibliotecarios.eliminarPrestamoDeBibliotecario(cedulaBibliotecario, codigoPrestamo);
    }
    
}
