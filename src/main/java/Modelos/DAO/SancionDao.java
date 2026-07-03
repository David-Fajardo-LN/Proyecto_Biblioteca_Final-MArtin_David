/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Modelos.BaseDeDatos.SancionData;
import Logica.Sancion;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class SancionDao implements InterfazDao<Sancion>{
    
    private SancionData sanciones;

    public SancionDao(SancionData sanciones) {
        this.sanciones = sanciones;
    }

    @Override
    public Sancion buscar(String codigo) {
        return sanciones.obtenerSancionPorCodigo(codigo);
    }

    @Override
    public void eliminar(String codigo) {
        sanciones.eliminarSancionPorCodigo(codigo);
    }

    @Override
    public void agregar(Sancion s) {
        sanciones.agregarSancion(s);
    }

    @Override
    public void actualizar(Sancion s) {
        sanciones.actualiziarSancion(s);
    }

    @Override
    public boolean existe(String codigo) {
        return sanciones.existeSancion(codigo);
    }

    @Override
    public ArrayList obtenerLista() {
        return sanciones.getSanciones();
    }
    
    
    
}
