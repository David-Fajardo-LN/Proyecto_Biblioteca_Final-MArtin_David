/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import DAO.BibliotecarioDao;
import DAO.UsuarioDao;
import Logica.ResultadoOperacion;
import Logica.Usuario;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class UsuarioServicio {
    
    private UsuarioDao usuarioDao;
    private BibliotecarioDao bibliotecarioDao;

    public UsuarioServicio(UsuarioDao usuarioDao, BibliotecarioDao bibliotecarioDao) {
        this.usuarioDao = usuarioDao;
        this.bibliotecarioDao = bibliotecarioDao;
    }
    
    public ResultadoOperacion buscarUsuario(String cedula){
        if(cedula.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        Usuario encontrado = usuarioDao.buscar(cedula);
        if(encontrado == null)
            return new ResultadoOperacion(false,"mensajeNoExiste_Usuario",null);
        return new ResultadoOperacion(true,"mensajeUsuario_Encontrado",encontrado);
    }
    
    public ResultadoOperacion agregarUsuario(String cedula, String nombre, String telefono, String correoElectronico){
        if(cedula.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        if(nombre.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NombreVacio", null);
        if(telefono.isBlank())
            return new ResultadoOperacion(false, "mensajeError_TelefonoVacio", null);
        if(correoElectronico.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CorreoVacio", null);
        if(usuarioDao.existe(cedula))
            return new ResultadoOperacion(false,"mensajeYaExiste_Usuario",null);
        Usuario nuevo = new Usuario(cedula, nombre, correoElectronico, telefono);
        usuarioDao.agregar(nuevo);
        return new ResultadoOperacion(true,"mensajeUsuario_GeneradoExitosamente",null);
    }
    
    public ResultadoOperacion eliminarUsuario(String cedula, String cedulaSupervisor){
        
        if(cedulaSupervisor.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaSupervisorVacio", null);
        if(!bibliotecarioDao.tienePermiso(cedulaSupervisor))
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
        
        usuarioDao.eliminar(cedula);
        return new ResultadoOperacion(true,"mensajeUsuario_EliminadoExitosamente",null);
    }
    
    public ResultadoOperacion modificarUsuario(String cedulaSupervisor,String cedula, String nuevoNom, String nuevoTelf, String nuevoCorreo){
        if(cedula.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaVacio", null);
        if(nuevoNom.isBlank())
            return new ResultadoOperacion(false, "mensajeError_NombreVacio", null);
        if(nuevoTelf.isBlank())
            return new ResultadoOperacion(false, "mensajeError_TelefonoVacio", null);
        if(nuevoCorreo.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CorreoVacio", null);
        if(cedulaSupervisor.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CedulaSupervisorVacio", null);
        if(!bibliotecarioDao.tienePermiso(cedulaSupervisor))
            return new ResultadoOperacion(false, "mensajePermisoInvalido", null);
        Usuario modificado = new Usuario(cedula, nuevoNom, nuevoCorreo, nuevoTelf);
        usuarioDao.actualizar(modificado);
        return new ResultadoOperacion(true,"mensajeUsuario_ModificadoExitosamente",null);
    }
    
    public ResultadoOperacion obtenerListaUsuarios(){
        ArrayList<Usuario> usuarios = usuarioDao.obtenerLista();
        return new ResultadoOperacion(true, "", usuarios);
    }
}
