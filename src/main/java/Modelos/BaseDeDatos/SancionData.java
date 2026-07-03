/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos.BaseDeDatos;

import Logica.Prestamo;
import Logica.Sancion;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class SancionData {
    private ArrayList<Sancion> sanciones;

    public SancionData(ArrayList<Prestamo> prestamos) {
        this.sanciones = generarSancionesIniciales(prestamos);
    }
    
    private ArrayList<Sancion> generarSancionesIniciales(ArrayList<Prestamo> prestamos){

        ArrayList<Sancion> sanciones = new ArrayList<>();

        Sancion sancion1 = new Sancion("1", LocalDate.of(2026, 3, 6), "Devolución tardía de 2 dias.", 34.00, prestamos.get(2));
        prestamos.get(2).setSancion(sancion1);
        sanciones.add(sancion1);
        Sancion sancion2 = new Sancion("2", LocalDate.of(2026, 4, 19), "Devolución tardía de 4 días.", 34.00, prestamos.get(4));
        prestamos.get(4).setSancion(sancion2);
        sanciones.add(sancion2);

        return sanciones;
    }

    public ArrayList<Sancion> getSanciones() {
        return sanciones;
    }
    
    public boolean existeSancion(String codigo){
        for(Sancion s : sanciones)
            if(s.getCodigo().equals(codigo))
                return true;
        return false;
    }
    
    public Sancion obtenerSancionPorCodigo(String codigo){
        for(Sancion s : sanciones)
            if(s.getCodigo().equals(codigo))
                return s;
        return null;
    }
    
    public void agregarSancion(Sancion s){
        sanciones.add(s);
    }
    
    public void eliminarSancionPorCodigo(String codigo){
        sanciones.removeIf(s -> s.getCodigo().equals(codigo));
    }
    
    
    public void actualiziarSancion(Sancion otro){
        for(Sancion s : sanciones){
            if(s.getCodigo().equals(otro.getCodigo())){
                s.setDescripción(otro.getDescripción());
                s.setFechaDeSancion(otro.getFechaDeSancion());
                s.setMonto(otro.getMonto());
                return;
            }
        }
    }
}
