/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import DAO.AutorDao;
import DAO.BibliotecarioDao;
import DAO.LibroDao;
import Logica.Autor;
import Logica.Libro;
import Logica.ResultadoOperacion;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author User
 */
public class LibroServicio {
    
    private BibliotecarioDao bibliotecarioDao;
    private LibroDao libroDao;
    private AutorDao autorDao;

    public LibroServicio(BibliotecarioDao bibliotecarioDao, LibroDao libroDao, AutorDao autorDao) {
        this.bibliotecarioDao = bibliotecarioDao;
        this.libroDao = libroDao;
        this.autorDao = autorDao;
    }

    public ResultadoOperacion buscarLibro(String isbn){
        if(isbn.isBlank())
            return new ResultadoOperacion(false, "mensajeError_ISBNVacio", null);
        
        Libro encontrado = libroDao.buscar(isbn);
        if(encontrado == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Libro", null);
            
        return new ResultadoOperacion(true, "mensajeLibro_EncontradoExitosamente", encontrado);
    }
    
    public ResultadoOperacion agregarLibro(String isbn, String nombre, String cantidadTotal, String identificadorAutor, String generoLiterario, Date fechaPublicacion){
        if(isbn.isBlank())
            return new ResultadoOperacion(false, "mensajeError_ISBNVacio", null);
        if(nombre.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NombreVacio", null);
        if(identificadorAutor.isBlank())
            return new ResultadoOperacion(false, "mensajeError_IdentificadorAutorVacio", null);
        if(cantidadTotal.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CantidadTotalVacio", null);
        if(generoLiterario.isBlank())
            return new ResultadoOperacion(false, "mensajeError_GeneroLiterarioVacio", null);
        if(fechaPublicacion == null)
            return new ResultadoOperacion(false, "mensajeError_FechaDePublicacionVacio", null);
            
        Autor autor = autorDao.buscar(identificadorAutor);
        if(autor == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Autor", null);
            
        if(libroDao.existe(isbn))
            return new ResultadoOperacion(false, "mensajeYaExiste_Libro", null);
            
        LocalDate fecha = fechaPublicacion.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        
        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadTotal);
        } catch(NumberFormatException e) {
            return new ResultadoOperacion(false, "mensajeError_NumberFormat", null);
        }

        Libro agregar = new Libro(isbn, nombre, fecha, cantidad, autor, generoLiterario);
        libroDao.agregar(agregar);
        return new ResultadoOperacion(true, "mensajeLibro_GeneradoExitosamente", null);
    }
    
    public ResultadoOperacion eliminarLibro(String isbn, String cedulaSupervisor){
        if(isbn.isBlank())
            return new ResultadoOperacion(false, "mensajeError_ISBNVacio", null);
        if(cedulaSupervisor.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaSupervisorVacio", null);
        if(!bibliotecarioDao.tienePermiso(cedulaSupervisor))
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
            
        Libro libro = libroDao.buscar(isbn);
        if(libro == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Libro", null);
        
        if(libro.getCantidadTotal() != libro.getCantidadDisponible()){
            return new ResultadoOperacion(false, "mensajeLibro_NoSePuedeEliminarPrestamosActivos", null);
        }
        
        libroDao.eliminar(isbn);
        return new ResultadoOperacion(true, "mensajeLibro_EliminadoExitosamente", null);
    }
    
    public ResultadoOperacion modificarLibro(String cedulaSupervisor, String isbn, String nuevoNombre, String nuevoGeneroL, String nuevaCantidadTotal, Date fechaPublicacion){
        if(cedulaSupervisor.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaSupervisorVacio", null);
        if(nuevoNombre.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NombreVacio", null);
        if(nuevoGeneroL.isBlank())
            return new ResultadoOperacion(false, "mensajeError_GeneroLiterarioVacio", null);
        if(nuevaCantidadTotal.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CantidadTotalVacio", null);
        if(fechaPublicacion == null)
            return new ResultadoOperacion(false, "mensajeError_FechaDePublicacionVacio", null);
        if(!bibliotecarioDao.tienePermiso(cedulaSupervisor))
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
            
        Libro libroExistente = libroDao.buscar(isbn);
        if(libroExistente == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Libro", null);
            
        LocalDate fecha = fechaPublicacion.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        
        int cantidad;
        try {
            cantidad = Integer.parseInt(nuevaCantidadTotal);
        } catch(NumberFormatException e) {
            return new ResultadoOperacion(false, "mensajeError_NumberFormat", null);
        }

        Libro actualizar = new Libro(isbn, nuevoNombre, fecha, libroExistente.getCantidadDisponible(), cantidad, nuevoGeneroL);
        libroDao.actualizar(actualizar);
        return new ResultadoOperacion(true, "mensajeLibro_ModificadoExitosamente", null);
    }
    
    public ResultadoOperacion obtenerListaLibros(){
        ArrayList<Libro> libros = libroDao.obtenerLista();
        return new ResultadoOperacion(true, "", libros);
    }
}
