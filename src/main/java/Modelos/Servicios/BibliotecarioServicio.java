/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import DAO.BibliotecarioDao;
import Logica.Bibliotecario;
import Logica.ResultadoOperacion;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class BibliotecarioServicio {
    
    private BibliotecarioDao bibliotecarioDao;

    public BibliotecarioServicio(BibliotecarioDao bibliotecarioDao) {
        this.bibliotecarioDao = bibliotecarioDao;
    }
    
    public ResultadoOperacion buscarBibliotecario(String cedula){
        if(cedula.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        Bibliotecario encontrado = bibliotecarioDao.buscar(cedula);
        if(encontrado == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Bibliotecario", null);
        return new ResultadoOperacion(true,"mensajeBibliotecario_Encontrado", encontrado);
    }
    
    public ResultadoOperacion agregarBibliotecario(String cedula, String nombre, String telf, String correo, String sector){
        if(cedula.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        if(nombre.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NombreVacio", null);
        if(telf.isBlank())
            return new ResultadoOperacion(false, "mensajeError_TelefonoVacio", null);
        if(correo.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CorreoVacio", null);
        if(sector.isBlank())
            return new ResultadoOperacion(false, "mensajeError_SectorAreaVacio", null);          
        Bibliotecario agregar = new Bibliotecario(sector, cedula, nombre, correo, telf);
        bibliotecarioDao.agregar(agregar);

        return new ResultadoOperacion(true, "mensajeBibliotecario_GeneradoExitosamente", null);
    }
    
    public ResultadoOperacion eliminarBibliotecario(String cedulaSupervisor, String cedula){
    
        if(cedulaSupervisor.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaSupervisorVacio", null);
        
        if(cedula.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        if(!bibliotecarioDao.tienePermiso(cedula))
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
        bibliotecarioDao.eliminar(cedula);
        return new ResultadoOperacion(true, "mensajeBibliotecario_EliminadoExitosamente", null);
    }
    
    public ResultadoOperacion modificarBibliotecario(String cedulaSupervisor,String cedula, String nuevoNom, String nuevoTelf, String nuevoCorreo, boolean nivelPermiso, String nuevoSector){
        Bibliotecario modificar = bibliotecarioDao.buscar(cedula);
        if(cedulaSupervisor.isBlank())
            return new ResultadoOperacion(false,"mensajeError_CedulaSupervisorVacio",null);
        if(!bibliotecarioDao.tienePermiso(cedulaSupervisor))
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
        if(modificar == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Bibliotecario", null);
        if(nuevoNom.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NombreVacio", null);
        if(nuevoTelf.isBlank())
            return new ResultadoOperacion(false, "mensajeError_TelefonoVacio", null);
        if(nuevoCorreo.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CorreoVacio", null);
        Bibliotecario actualizdo = new Bibliotecario(nuevoSector, cedula, nuevoNom, nuevoCorreo, nuevoTelf);
        bibliotecarioDao.actualizar(actualizdo);
        return new ResultadoOperacion(true, "mensajeBibliotecario_ModificadoExitosamente", null);
    }
    
    public ResultadoOperacion obtenerListaBibliotecarios(){
        ArrayList<Bibliotecario> bibliotecarios = bibliotecarioDao.obtenerLista();
        return new ResultadoOperacion(true,"", bibliotecarios);
    }
    
}
