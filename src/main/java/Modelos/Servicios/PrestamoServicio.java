/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import DAO.BibliotecarioDao;
import DAO.LibroDao;
import DAO.PrestamoDao;
import DAO.SancionDao;
import DAO.UsuarioDao;
import Logica.Bibliotecario;
import Logica.Libro;
import Logica.Prestamo;
import Logica.ResultadoOperacion;
import Logica.Sancion;
import Logica.Usuario;
import java.util.Date;
import javax.naming.spi.DirStateFactory;

/**
 *
 * @author User
 */
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

public class PrestamoServicio {
    private PrestamoDao prestamoDao;
    private UsuarioDao usuarioDao;
    private BibliotecarioDao bibliotecarioDao;
    private LibroDao libroDao;
    private SancionDao sancionDao; // Necesario para registrar sanciones

    public PrestamoServicio(PrestamoDao prestamoDao, UsuarioDao usuarioDao, BibliotecarioDao bibliotecarioDao, LibroDao libroDao, SancionDao sancionDao) {
        this.prestamoDao = prestamoDao;
        this.usuarioDao = usuarioDao;
        this.bibliotecarioDao = bibliotecarioDao;
        this.libroDao = libroDao;
        this.sancionDao = sancionDao;
    }
    
    public ResultadoOperacion buscarPrestamo(String codigo){
        if(codigo.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CodigoVacio", null);
        Prestamo prestamo = prestamoDao.buscar(codigo);
        if(prestamo == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Prestamo", null);
        return new ResultadoOperacion(true, "mensajePrestamo_Encontrado", prestamo);
    }
    
    public ResultadoOperacion registrarPrestamo(String codigoPrestamo, String isbnLibro, String cedulaBibliotecario, String cedulaUsuario){
        if(codigoPrestamo.isBlank()) 
            return new ResultadoOperacion(false, "mensajeError_CodigoVacio", null);
        if(isbnLibro.isBlank()) 
            return new ResultadoOperacion(false, "mensajeError_ISBNVacio", null);
        if(cedulaBibliotecario.isBlank()) 
            return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        if(cedulaUsuario.isBlank()) 
            return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        
        if(prestamoDao.existe(codigoPrestamo)) 
            return new ResultadoOperacion(false, "mensajeYaExiste_Prestamo", null);
        
        Libro libro = libroDao.buscar(isbnLibro);
        if(libro == null) 
            return new ResultadoOperacion(false, "mensajeNoExiste_Libro", null);
        
        Bibliotecario bibliotecario = bibliotecarioDao.buscar(cedulaBibliotecario);
        if(bibliotecario == null) 
            return new ResultadoOperacion(false, "mensajeNoExiste_Bibliotecario", null);
        
        Usuario usuario = usuarioDao.buscar(cedulaUsuario);
        if(usuario == null) 
            return new ResultadoOperacion(false, "mensajeNoExiste_Usuario", null);
        if(!usuario.esValido())
            return new ResultadoOperacion(false,"mensajeErrorUsuario_Invalido",null);
        
        if(libro.getCantidadDisponible() <= 0) 
            return new ResultadoOperacion(false, "mensajeDisponibilidad_NoHayDisponibilidad", null);
        
        Prestamo nuevoPrestamo = new Prestamo(codigoPrestamo, bibliotecario, usuario, libro);

        bibliotecario.agregarPrestamo(nuevoPrestamo);
        usuario.agregarPrestamo(nuevoPrestamo);
        prestamoDao.agregar(nuevoPrestamo);
        
        return new ResultadoOperacion(true, "mensajePrestamo_GeneradoExitosamente", null);
    }
    
    public ResultadoOperacion eliminarPrestamo(String codigoPrestamo, String cedulaSupervisor){
        
        if(cedulaSupervisor.isBlank()) 
            return new ResultadoOperacion(false, "mensajeError_CedulaSupervisorVacio", null);
        if(!bibliotecarioDao.tienePermiso(cedulaSupervisor)) 
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
        
        Prestamo p = prestamoDao.buscar(codigoPrestamo);
        if(p != null) {
            bibliotecarioDao.eliminarPrestamoDeBibliotecario(p.getBibliotecario().getCedula(), codigoPrestamo);
            usuarioDao.EliminarPrestamoDeUsuario(codigoPrestamo);
            prestamoDao.eliminar(codigoPrestamo);
        }
        
        return new ResultadoOperacion(true, "mensajePrestamo_EliminadoExitosamente", null);
    }
    
    public ResultadoOperacion modificarPrestamo(String codigo, String cedulaUsuario, String isbnLibro, Date fechaDevolucion){
        
        Usuario usuario = usuarioDao.buscar(cedulaUsuario);
        Libro libro = libroDao.buscar(isbnLibro);
        
        if(usuario == null) 
            return new ResultadoOperacion(false, "mensajeNoExiste_Usuario", null);
        if(libro == null) 
            return new ResultadoOperacion(false, "mensajeNoExiste_Libro", null);
        if(fechaDevolucion == null) 
            return new ResultadoOperacion(false, "mensajeError_FechaDePublicacionVacio", null);
        
        LocalDate fechaD = fechaDevolucion.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        
        Prestamo p = prestamoDao.buscar(codigo);
        Prestamo actualizado = new Prestamo(codigo, p.getBibliotecario(), usuario, libro);

        prestamoDao.actualizar(actualizado);
        
        return new ResultadoOperacion(true, "mensajePrestamo_ModificadoExitosamente", null);
    }
    
    public ResultadoOperacion obtenerListaPrestamos(){
        return new ResultadoOperacion(true, "", prestamoDao.obtenerLista());
    }
    
    public ResultadoOperacion obtenerListaDePrestamosPorUsuario(String cedulaUsuario){
        if(cedulaUsuario.isBlank()) return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        Usuario u = usuarioDao.buscar(cedulaUsuario);
        if(u == null) 
            return new ResultadoOperacion(false, "mensajeNoExiste_Usuario", null);
        return new ResultadoOperacion(true, "", u.getPrestamos());
    }
    
    public ResultadoOperacion registrarDevolucion(String codigoPrestamo){
        if(codigoPrestamo.isBlank()) 
            return new ResultadoOperacion(false, "mensajeError_CodigoVacio", null);
        Prestamo p = prestamoDao.buscar(codigoPrestamo);
        if(p == null) 
            return new ResultadoOperacion(false, "mensajeNoExiste_Prestamo", null);
        p.cambiarEstadoFalse(); 
        
        prestamoDao.actualizar(p); 

        if(LocalDate.now().isAfter(p.getFechaLimiteDePrestamo())){
            Sancion s = new Sancion(codigoPrestamo, LocalDate.now(), "Devolución tardía", 10.0, p);
            sancionDao.agregar(s);
            Usuario usuarioSancionado = p.getUsuario();
            usuarioSancionado.noEsValido();
            return new ResultadoOperacion(true, "mensajeDevolucion_Tardia", null);
        }
        
        return new ResultadoOperacion(true, "mensajePrestamo_DevolucionExitosa", null);
    }
}
