/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import BaseDeDatos.UsuarioData;
import Logica.Usuario;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class UsuarioDao implements InterfazDao<Usuario>{
    
    private UsuarioData usuarios;

    public UsuarioDao(UsuarioData usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public void agregar(Usuario u) {
       usuarios.agregarUsuario(u);
    }

    @Override
    public Usuario buscar(String cedula) {
        return usuarios.obtenerUsuarioPorCedula(cedula);
    }

    @Override
    public void actualizar(Usuario u) {
        usuarios.actualizarUsuario(u);
    }

    @Override
    public void eliminar(String cedula) {
       usuarios.eliminarUsuarioPorCedula(cedula);
    }

    @Override
    public boolean existe(String cedula) {
        return usuarios.existeUsuario(cedula);
    }

    @Override
    public ArrayList obtenerLista() {
        return usuarios.getUsuarios();
    }
    
    public void EliminarPrestamoDeUsuario(String codigoPrestamo){
        usuarios.eliminarPrestamoDeUsuario(codigoPrestamo, codigoPrestamo);
    }
}
