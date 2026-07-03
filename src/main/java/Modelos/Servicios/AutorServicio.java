/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import DAO.AutorDao;
import DAO.BibliotecarioDao;
import Logica.Autor;
import Logica.ResultadoOperacion;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author User
 */
public class AutorServicio {
    private AutorDao autorDao;
    private BibliotecarioDao bibliotecarioDao;

    public AutorServicio(AutorDao autorDao, BibliotecarioDao bibliotecarioDao) {
        this.autorDao = autorDao;
        this.bibliotecarioDao = bibliotecarioDao;
    }
    
    public ResultadoOperacion agregarAutor(String identificador, String nombre, String estiloLiterario, String nacionalidad, Date fechaNacimiento){
        if(identificador.isBlank())
            return new ResultadoOperacion(false, "mensajeError_IdentificadorVacio", null);
        if(nombre.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NombreVacio", null);
        if(estiloLiterario.isBlank())
            return new ResultadoOperacion(false,"mensajeError_EstiloLiterarioVacio", null);
        if(nacionalidad.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NacionalidadVacio", null);
        if(fechaNacimiento == null)
            return new ResultadoOperacion(false, "mensajeError_FechaDeNacimientoVacio", null);
        if(autorDao.existe(identificador))
            return new ResultadoOperacion(false,"mensajeYaExiste_Autor",null);
        LocalDate fechaDeNacimiento = fechaNacimiento.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Autor agregar = new Autor(identificador, nombre, nacionalidad, fechaDeNacimiento, estiloLiterario);
        autorDao.agregar(agregar);
        return new ResultadoOperacion(true, "mensajeAutor_GeneradoExitosamente", null);
    }
    
    public ResultadoOperacion buscarAutor(String identificador){
        if(identificador.isBlank())
            return new ResultadoOperacion(false, "mensajeError_IdentificadorVacio", null);
        Autor encontrado = autorDao.buscar(identificador);
        if(encontrado == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Autor", null);
        return new ResultadoOperacion(true,"mensajeAutor_Encontrado", encontrado);
    }
    
    public ResultadoOperacion eliminarAutor(String identificador, String cedulaSupervisor){
        if(identificador.isBlank())
            return new ResultadoOperacion(false, "mensajeError_IdentificadorVacio", null);
        if(cedulaSupervisor.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaSupervisorVacio", null);
        if(!bibliotecarioDao.tienePermiso(cedulaSupervisor))
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
        if(autorDao.tieneLibrosActivos(identificador))
            return new ResultadoOperacion(false,"mensajeAutor_NoSePuedeEliminarExistenLibrosDeAutor", null);
        autorDao.eliminar(identificador);
        return new ResultadoOperacion(true,"mensajeAutor_EliminadoExitosamente" , null);
    }
    
    public ResultadoOperacion obtenerListaAutores(){
        ArrayList<Autor> autores = autorDao.obtenerLista();
        return new ResultadoOperacion(true,"", autores);
    }
    
    public ResultadoOperacion modificarAutor(String identificador, String cedulaSupervisor,String nuevoNombre, String nuevoEstiloL, String nuevaNacionalidad, Date nuevaFechaNacimiento){
        if(cedulaSupervisor.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaSupervisorVacio", null);
        if(nuevoNombre.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NombreVacio", null);
        if(nuevoEstiloL.isBlank())
            return new ResultadoOperacion(false,"mensajeError_EstiloLiterarioVacio", null);
        if(nuevaNacionalidad.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NacionalidadVacio", null);
        if(nuevaFechaNacimiento == null)
            return new ResultadoOperacion(false, "mensajeError_FechaDeNacimientoVacio", null);
        if(!bibliotecarioDao.tienePermiso(cedulaSupervisor))
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
        LocalDate fechaDeNacimiento = nuevaFechaNacimiento.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Autor actualizar = new Autor(identificador, nuevoNombre, nuevaNacionalidad, fechaDeNacimiento, nuevoEstiloL);
        autorDao.actualizar(actualizar);
        return new ResultadoOperacion(true, "mensajeAutor_ModificadoExitosamente", null);
    }
}
