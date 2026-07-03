/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BaseDeDatos.PrestamoData;
import Logica.Prestamo;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class PrestamoDao implements InterfazDao<Prestamo>{
    
    private PrestamoData prestamos;

    public PrestamoDao(PrestamoData prestamos) {
        this.prestamos = prestamos;
    }

    @Override
    public Prestamo buscar(String codigo) {
        return prestamos.obtenerPrestamoPorCodigo(codigo);
    }

    @Override
    public void eliminar(String codigo) {
        prestamos.eliminarPrestamoPorCodigo(codigo);
    }

    @Override
    public void agregar(Prestamo p) {
        prestamos.agregarPrestamo(p);
    }

    @Override
    public void actualizar(Prestamo p) {
        prestamos.actualizarPrestamo(p);
    }

    @Override
    public boolean existe(String codigo) {
        return prestamos.existePrestamoPorCodigo(codigo);
    }

    @Override
    public ArrayList obtenerLista() {
        return prestamos.getPrestamos();
    }
    
    public void registrarDevolucion(String codigo){
        prestamos.registrarDevolucion(codigo);
    }
}
