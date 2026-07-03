/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDeDatos;

import Logica.Bibliotecario;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class BibliotecarioData {
    
    private ArrayList<Bibliotecario> bibliotecarios;

    public BibliotecarioData() {
        this.bibliotecarios = generarBibliotecariosIniciales();
    }
    
    private ArrayList<Bibliotecario> generarBibliotecariosIniciales(){
        ArrayList<Bibliotecario> bibliotecarios = new ArrayList<>();

        bibliotecarios.add(new Bibliotecario("Planta A",true,"1","Carlos Herrera","carlos.herrera@biblioteca.com","0992345678","Supervisor"));
        bibliotecarios.add(new Bibliotecario("Planta B",false,"2","María Cordero","maria.cordero@biblioteca.com","0983456789","Archivador"));
        bibliotecarios.add(new Bibliotecario("Planta C",true,"3","Andrés Salazar","andres.salazar@biblioteca.com","0974567890","Supervisor"));
        bibliotecarios.add(new Bibliotecario("Planta A",false,"4","Gabriela Torres","gabriela.torres@biblioteca.com","0965678901","Archivador"));
        bibliotecarios.add(new Bibliotecario("Planta B",false,"5","Luis Mendoza","luis.mendoza@biblioteca.com","0956789012","Archivador"));
        
        return bibliotecarios;
    }

    public ArrayList<Bibliotecario> getBibliotecario() {
        return bibliotecarios;
    }
    
    
    
    public boolean existeBibliotecario(String cedula){
        for(Bibliotecario b : bibliotecarios)
            if(b.getCedula().equals(cedula))
                return true;
        return false;
    }
    
    public Bibliotecario obtenerBibliotecarioPorCedula(String cedula){
        for(Bibliotecario b : bibliotecarios)
            if(b.getCedula().equals(cedula))
                return b;
        return null;
    }
    
    public void agregarBibliotecario(Bibliotecario b){
        bibliotecarios.add(b);
    }
    
    public void eliminarBibliotecarioPorCedula(String cedula){
        bibliotecarios.removeIf(b -> b.getCedula().equals(cedula));
    }
    
    public void actualizarBibliotecario(Bibliotecario otro){
        for(Bibliotecario b : bibliotecarios){
            if(b.getCedula().equals(otro.getCedula())){
                b.setEmail(otro.getEmail());
                b.setNombre(otro.getNombre());
                b.setSector(otro.getSector());
                b.setTelefono(otro.getTelefono());
                return;
            }
        }
    }
    
    public boolean tienePermisoAvanzado(String cedula){
        for(Bibliotecario b : bibliotecarios){
            if(b.getCedula().equals(cedula)){
                if(b.tienePermisoAvanzado())
                    return true;
            }
        }
        return false;
    }
    
    public void eliminarPrestamoDeBibliotecario(String cedulaBibliotecario, String codigoPrestamo){
        for(Bibliotecario b : bibliotecarios){
            if(b.getCedula().equals(cedulaBibliotecario)){
                b.eliminarPrestamoDeBibliotecario(codigoPrestamo);
                return;
            }
        }
    }
}
