/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Logica.GestorIdioma;
import Logica.Prestamo;
import Logica.ResultadoOperacion;
import Logica.Usuario;
import Servicios.UsuarioServicio;
import Vistas.UsuarioViews.AgregarUsuarioView;
import Vistas.UsuarioViews.BuscarUsuarioView;
import Vistas.UsuarioViews.EliminarUsuarioView;
import Vistas.UsuarioViews.ListarUsuariosView;
import Vistas.UsuarioViews.ModificarUsuarioView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.event.AncestorListener;

/**
 *
 * @author User
 */
public class ControladorUsuario {
    
    private final UsuarioServicio usuarioServicio;
    private final GestorIdioma gestorIdiomas;
    
    private AgregarUsuarioView agregarUsuarioView;
    private BuscarUsuarioView buscarUsuarioView;
    private EliminarUsuarioView eliminarUsuarioView;
    private ModificarUsuarioView modificarUsuarioView;
    private ListarUsuariosView listarUsuariosView;
    
    private Runnable regresarMenu;
    private Usuario usuarioEncontrado;
    
    public ControladorUsuario(UsuarioServicio usuarioServicio, GestorIdioma gestorIdiomas) {
        
        this.gestorIdiomas = gestorIdiomas;
        this.usuarioServicio = usuarioServicio;
        this.agregarUsuarioView = new AgregarUsuarioView();
        this.buscarUsuarioView = new BuscarUsuarioView();
        this.eliminarUsuarioView = new EliminarUsuarioView();
        this.modificarUsuarioView = new ModificarUsuarioView();
        this.listarUsuariosView = new ListarUsuariosView();
        
        this.usuarioEncontrado = null;
        
        configurarEventos();
    }
    
    public void setRegresarMenu(Runnable regresarMenu) {
        this.regresarMenu = regresarMenu;
    }
    
    public void configurarEventos(){
        eventoAgregarUsuario();
        eventoBuscarUsuario();
        eventoBuscarUsuarioAEliminar();
        eventoBuscarUsuarioAModificar();
        eventoEliminarUsuario();
        eventoModificarUsuario();
        eventoListarUsuarios();
        
        regresarDeAgregarUsuario();
        regresarDeBuscarUsuario();
        regresarDeEliminarUsuario();
        regresarDeModificarUsuario();
        regresarDeListarUsuarios();
    }
    
    
    private void limpiarDatosAuxiliares() {
        usuarioEncontrado = null;
    }
    
    private void agregarUsuario(){
        
        String nombre = agregarUsuarioView.getTxtNombreUsuarioNuevo().getText();
        String cedula = agregarUsuarioView.getTxtCedulaUsuarioNuevo().getText();
        String correo = agregarUsuarioView.getTxtCorreoUsuarioNuevo().getText();
        String telefono = agregarUsuarioView.getTxtTelefonoUsuarioNuevo().getText();
        
        ResultadoOperacion resultado = usuarioServicio.agregarUsuario(cedula, nombre, telefono, correo);
        
        if(resultado.fueExitoso())
            agregarUsuarioView.limpiarTextos();
        agregarUsuarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }
    
    private void buscarUsuario(){
        String cedula = buscarUsuarioView.getTxtCedulaUsuarioBuscar().getText();
        
        ResultadoOperacion<Usuario> resultado = usuarioServicio.buscarUsuario(cedula);
        
        if(resultado.fueExitoso()){
            Usuario encontrado = resultado.getDato();
            buscarUsuarioView.mostrarInformacion(encontrado.getNombre(),encontrado.getTelefono(),encontrado.getEmail());
            
            ArrayList<Object[]> filas = new ArrayList<>();

            for (Prestamo prestamo : encontrado.getPrestamos()) {
            filas.add(new Object[]{
                prestamo.getCodigo(),
                prestamo.getFechaDePrestamo(),
                prestamo.getLibro().getNombre(),
                prestamo.getEstado()
                });

            }
            
            buscarUsuarioView.cargarDatosTabla(filas);
        }else{
            buscarUsuarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        }
    }
    
    private void buscarUsuarioAModificar(){
        String cedulaUsuario = modificarUsuarioView.getTxtCedulaUsuarioModificar().getText();
        
        ResultadoOperacion<Usuario> resultado = usuarioServicio.buscarUsuario(cedulaUsuario);
        
        if(resultado.fueExitoso()){
            this.usuarioEncontrado = resultado.getDato();
            modificarUsuarioView.mostrarInformacionUsuario(usuarioEncontrado.getNombre(), usuarioEncontrado.getTelefono(), usuarioEncontrado.getEmail());
        }else{
            usuarioEncontrado = null;
            modificarUsuarioView.limpiarTextos();
        }
        modificarUsuarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }
    
    private void modificarUsuario(){
        
        if(usuarioEncontrado == null){
            modificarUsuarioView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarUsuario"));
            return;
        }
        
        String cedulaSupervisor = modificarUsuarioView.getTxtCedulaSupervisor().getText();
        String nuevoNombre = modificarUsuarioView.getTxtNombreUsuarioModificar().getText();
        String nuevoCorreo = modificarUsuarioView.getTxtCorreoUsuarioModificar().getText();
        String nuevoTelefono = modificarUsuarioView.getTxtNumeroUsuarioModificar().getText();
        
        ResultadoOperacion resultado = usuarioServicio.modificarUsuario(cedulaSupervisor, usuarioEncontrado.getCedula(), nuevoNombre, nuevoTelefono, nuevoCorreo);
        
        modificarUsuarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        
        if(resultado.fueExitoso()){
            modificarUsuarioView.limpiarTextos();
            this.usuarioEncontrado=null;
        }  
    }
    
    private void buscarUsuarioAEliminar(){
        String cedulaUsuario = eliminarUsuarioView.getTxtCedulaUsuarioAEliminar().getText();
        
        ResultadoOperacion<Usuario> resultado = usuarioServicio.buscarUsuario(cedulaUsuario);
        
        if(resultado.fueExitoso()){
            this.usuarioEncontrado = resultado.getDato();
            eliminarUsuarioView.mostrarInformacion(usuarioEncontrado.getEmail(), usuarioEncontrado.getNombre(), usuarioEncontrado.getTelefono());
        } else {
            usuarioEncontrado = null;
        }
        eliminarUsuarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }
    
    private void eliminarUsuario(){
        if(usuarioEncontrado == null){
            eliminarUsuarioView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarUsuario"));
            return;
        }
        
        String cedulaSupervisor = eliminarUsuarioView.getTxtCedulaSupervisor().getText();
        
        ResultadoOperacion resultado = usuarioServicio.eliminarUsuario(usuarioEncontrado.getCedula(), cedulaSupervisor);
        eliminarUsuarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        if(resultado.fueExitoso()){
            eliminarUsuarioView.limpiarTextos();
            this.usuarioEncontrado= null;
        }
    }
    
    private void listarUsuarios(){
        ResultadoOperacion resultado = usuarioServicio.obtenerListaUsuarios();
        
        ArrayList<Usuario> usuarios = (ArrayList<Usuario>) resultado.getDato();
        ArrayList<Object[]> filas = new ArrayList<>();
        
        for (Usuario u : usuarios) {
            filas.add(new Object[]{
                u.getCedula(),
                u.getNombre(),
                u.getEmail(),
                u.getTelefono()
            });
        }
        
        listarUsuariosView.cargarDatosTabla(filas);
    }
    
    public void eventoBuscarUsuario(){
        buscarUsuarioView.getBtnBuscarUsuario().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarUsuario();
            }
        });
    }
    
    public void eventoAgregarUsuario(){
        agregarUsuarioView.getBtnAgregarUsuario().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarUsuario();
            }
        });
    }
    
    public void eventoBuscarUsuarioAEliminar(){
        eliminarUsuarioView.getBtnBuscarUsuario().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarUsuarioAEliminar();
            }
        });
    }
    
    public void eventoEliminarUsuario(){
        eliminarUsuarioView.getBtnEliminar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarUsuario();
            }
        });
    }
    
    public void eventoBuscarUsuarioAModificar(){
        modificarUsuarioView.getBtnBuscarUsuarioAModificar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarUsuarioAModificar();
            }
        });
    }
    
    public void eventoModificarUsuario(){
        modificarUsuarioView.getBtnModificar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarUsuario();
            }
        });
    }
    
    public void eventoListarUsuarios(){
        listarUsuariosView.getBtnListar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                listarUsuarios();
            }
        });
    }
    
    public void regresarDeAgregarUsuario(){
        agregarUsuarioView.getBtnCancelar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarDatosAuxiliares();
                regresarMenu.run();
                agregarUsuarioView.setVisible(false);
            }
        });
    }
    
    public void regresarDeBuscarUsuario(){
        
        buscarUsuarioView.getBtnRegresar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarDatosAuxiliares();
                regresarMenu.run();
                buscarUsuarioView.setVisible(false);
            }
            
        });
    }
    
    public void regresarDeEliminarUsuario(){
        eliminarUsuarioView.getBtnCancelar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarDatosAuxiliares();
                regresarMenu.run();
                eliminarUsuarioView.setVisible(false);
            }
        });
    }
    
    public void regresarDeModificarUsuario(){
        modificarUsuarioView.getBtnCancelar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarDatosAuxiliares();
                regresarMenu.run();
                modificarUsuarioView.setVisible(false);
            }
        });
    }
    
    public void regresarDeListarUsuarios(){
        listarUsuariosView.getBtnRegresar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                regresarMenu.run();
                listarUsuariosView.setVisible(false);
            }
        });
    }
    
    public void mostrarVentanaAgregarUsuario(){
        this.agregarUsuarioView.setLocationRelativeTo(null);
        this.agregarUsuarioView.setVisible(true);
    }
    
    public void mostrarVentanaBuscarUsuario(){
        this.buscarUsuarioView.setLocationRelativeTo(null);
        this.buscarUsuarioView.setVisible(true);
    }
    
    public void mostrarVentanaEliminarUsuario(){
        this.eliminarUsuarioView.setLocationRelativeTo(null);
        this.eliminarUsuarioView.setVisible(true);
    }
    
    public void mostrarVentanaModificarUsuario(){
        this.modificarUsuarioView.setLocationRelativeTo(null);
        this.modificarUsuarioView.setVisible(true);
    }   
    
    public void mostrarVentanaListarUsuarios(){
        this.listarUsuariosView.setLocationRelativeTo(null);
        this.listarUsuariosView.setVisible(true);
    }
    
    public void actualizarIdioma(){
        agregarUsuarioView.actualizarIdioma(gestorIdiomas);
        buscarUsuarioView.actualizarIdioma(gestorIdiomas);
        eliminarUsuarioView.actualizarIdioma(gestorIdiomas);
        modificarUsuarioView.actualizarIdioma(gestorIdiomas);
        listarUsuariosView.actualizarIdioma(gestorIdiomas);
    }
}
