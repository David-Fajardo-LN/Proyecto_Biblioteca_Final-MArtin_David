/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import BaseDeDatos.AutorData;
import BaseDeDatos.BibliotecarioData;
import BaseDeDatos.LibroData;
import BaseDeDatos.PrestamoData;
import Modelos.BaseDeDatos.SancionData;
import BaseDeDatos.UsuarioData;
import DAO.AutorDao;
import DAO.BibliotecarioDao;
import DAO.LibroDao;
import DAO.PrestamoDao;
import DAO.SancionDao;
import DAO.UsuarioDao;
import Logica.GestorIdioma;
import Servicios.AutorServicio;
import Servicios.BibliotecarioServicio;
import Servicios.LibroServicio;
import Servicios.PrestamoServicio;
import Servicios.SancionesServicio;
import Servicios.UsuarioServicio;
import Vistas.VPrincipalView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author User
 */
public class ControladorPrincipal {

    private GestorIdioma gestorIdiomas;
    private VPrincipalView principalView;

    private ControladorUsuario controladorUsuario;
    private ControladorBibliotecario controladorBibliotecario;
    private ControladorAutor controladorAutor;
    private ControladorLibro controladorLibro;
    private ControladorPrestamo controladorPrestamo;
    private ControladorSancion controladorSancion;

    public ControladorPrincipal() {

        this.gestorIdiomas = new GestorIdioma();
        this.principalView = new VPrincipalView();

        UsuarioData usuarioData = new UsuarioData();
        BibliotecarioData bibliotecarioData = new BibliotecarioData();
        AutorData autorData = new AutorData();
        LibroData libroData = new LibroData(autorData.getAutores());
        PrestamoData prestamoData = new PrestamoData(bibliotecarioData.getBibliotecario(), usuarioData.getUsuarios(), libroData.getLibros());
        SancionData sancionData = new SancionData(prestamoData.getPrestamos());

        UsuarioDao usuarioDao = new UsuarioDao(usuarioData);
        BibliotecarioDao bibliotecarioDao = new BibliotecarioDao(bibliotecarioData);
        AutorDao autorDao = new AutorDao(autorData);
        LibroDao libroDao = new LibroDao(libroData);
        PrestamoDao prestamoDao = new PrestamoDao(prestamoData);
        SancionDao sancionDao = new SancionDao(sancionData);

        UsuarioServicio usuarioServicio = new UsuarioServicio(usuarioDao, bibliotecarioDao);
        BibliotecarioServicio bibliotecarioServicio = new BibliotecarioServicio(bibliotecarioDao);
        AutorServicio autorServicio = new AutorServicio(autorDao, bibliotecarioDao);
        LibroServicio libroServicio = new LibroServicio(bibliotecarioDao, libroDao, autorDao);
        PrestamoServicio prestamoServicio = new PrestamoServicio(prestamoDao, usuarioDao, bibliotecarioDao, libroDao, sancionDao);
        SancionesServicio sancionesServicio = new SancionesServicio(sancionDao);

        this.controladorUsuario = new ControladorUsuario(usuarioServicio, gestorIdiomas);
        this.controladorBibliotecario = new ControladorBibliotecario(bibliotecarioServicio, gestorIdiomas);
        this.controladorAutor = new ControladorAutor(autorServicio, gestorIdiomas);
        this.controladorLibro = new ControladorLibro(libroServicio, gestorIdiomas);
        this.controladorPrestamo = new ControladorPrestamo(prestamoServicio, gestorIdiomas);
        this.controladorSancion = new ControladorSancion(sancionesServicio,prestamoServicio, gestorIdiomas);

        configurarRegresoAMenu();
        configurarEventosMenu();
        configurarEventosIdioma();
    }


    private void configurarRegresoAMenu() {
        Runnable regresarMenu = () -> principalView.setVisible(true);

        controladorUsuario.setRegresarMenu(regresarMenu);
        controladorBibliotecario.setRegresarMenu(regresarMenu);
        controladorAutor.setRegresarMenu(regresarMenu);
        controladorLibro.setRegresarMenu(regresarMenu);
        controladorPrestamo.setRegresarMenu(regresarMenu);
        controladorSancion.setRegresarMenu(regresarMenu);
    }

    private void configurarEventosMenu() {

        // USUARIOS
        principalView.getAgregarUsuarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorUsuario.mostrarVentanaAgregarUsuario();
                principalView.setVisible(false);
            }
        });

        principalView.getBuscarUsuarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorUsuario.mostrarVentanaBuscarUsuario();
                principalView.setVisible(false);
            }
        });

        principalView.getModificarUsuarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorUsuario.mostrarVentanaModificarUsuario();
                principalView.setVisible(false);
            }
        });

        principalView.getEliminarUsuarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorUsuario.mostrarVentanaEliminarUsuario();
                principalView.setVisible(false);
            }
        });

        principalView.getListarUsuarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorUsuario.mostrarVentanaListarUsuarios();
                principalView.setVisible(false);
            }
        });

        // BIBLIOTECARIOS
        principalView.getAgregarBibliotecarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorBibliotecario.mostrarVentanaAgregarBibliotecario();
                principalView.setVisible(false);
            }
        });

        principalView.getBuscarBibliotecarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorBibliotecario.mostrarVentanaBuscarBibliotecario();
                principalView.setVisible(false);
            }
        });

        principalView.getModificarBibliotecarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorBibliotecario.mostrarVentanaModificarBibliotecario();
                principalView.setVisible(false);
            }
        });

        principalView.getEliminarBibliotecarioMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorBibliotecario.mostrarVentanaEliminarBibliotecario();
                principalView.setVisible(false);
            }
        });

        principalView.getListarBibliotecariosMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorBibliotecario.mostrarVentanaListarBibliotecarios();
                principalView.setVisible(false);
            }
        });

        // AUTORES
        principalView.getAgregarAutorMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorAutor.mostrarVentanaAgregarAutor();
                principalView.setVisible(false);
            }
        });

        principalView.getBuscarAutorMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorAutor.mostrarVentanaBuscarAutor();
                principalView.setVisible(false);
            }
        });

        principalView.getModificarAutorMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorAutor.mostrarVentanaModificarAutor();
                principalView.setVisible(false);
            }
        });

        principalView.getEliminarAutorMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorAutor.mostrarVentanaEliminarAutor();
                principalView.setVisible(false);
            }
        });

        principalView.getListarAutoresMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorAutor.mostrarVentanaListarAutores();
                principalView.setVisible(false);
            }
        });

        // LIBROS
        principalView.getAgregarLibroMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorLibro.mostrarVentanaAgregarLibro();
                principalView.setVisible(false);
            }
        });

        principalView.getBuscarLibroMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorLibro.mostrarVentanaBuscarLibro();
                principalView.setVisible(false);
            }
        });

        principalView.getModificarLibroMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorLibro.mostrarVentanaModificarLibro();
                principalView.setVisible(false);
            }
        });

        principalView.getEliminarLibroMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorLibro.mostrarVentanaEliminarLibro();
                principalView.setVisible(false);
            }
        });

        principalView.getListarLibrosMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorLibro.mostrarVentanaListarLibros();
                principalView.setVisible(false);
            }
        });

        // PRESTAMOS
        principalView.getRegistrarPrestamoMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorPrestamo.mostrarVentanaRegistrarPrestamo();
                principalView.setVisible(false);
            }
        });

        principalView.getBuscarPrestamoMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorPrestamo.mostrarVentanaBuscarPrestamo();
                principalView.setVisible(false);
            }
        });

        principalView.getModificarPrestamoMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorPrestamo.mostrarVentanaModificarPrestamo();
                principalView.setVisible(false);
            }
        });

        principalView.getEliminarPrestamoMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorPrestamo.mostrarVentanaEliminarPrestamo();
                principalView.setVisible(false);
            }
        });

        principalView.getListarprestamosMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorPrestamo.mostrarVentanaListarPrestamos();
                principalView.setVisible(false);
            }
        });

        // SANCIONES
        principalView.getBuscarSancionmenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorSancion.mostrarVentanaBuscarSancion();
                principalView.setVisible(false);
            }
        });

        principalView.getCancelarMontoSancionMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorSancion.mostrarVentanaCancelarMontoSancion();
                principalView.setVisible(false);
            }
        });

        principalView.getListarSancionesMenu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorSancion.mostrarVentanaListarSanciones();
                principalView.setVisible(false);
            }
        });

        // ACCESOS DIRECTOS DE LA PANTALLA PRINCIPAL
        principalView.getBtnBuscarUsuario().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorUsuario.mostrarVentanaBuscarUsuario();
                principalView.setVisible(false);
            }
        });

        principalView.getBtnBuscarLibro().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorLibro.mostrarVentanaBuscarLibro();
                principalView.setVisible(false);
            }
        });

        principalView.getBtnRegistrarPrestamo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorPrestamo.mostrarVentanaRegistrarPrestamo();
                principalView.setVisible(false);
            }
        });

        principalView.getBtnRegistrarDevolucion().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controladorPrestamo.mostrarVentanaRegistrarDevolucion();
                principalView.setVisible(false);
            }
        });
    }

    private void configurarEventosIdioma() {
        principalView.getItemMenuIdiomaEspanol().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarIdioma("es");
            }
        });

        principalView.getItemMenuIdiomaIngles().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarIdioma("en");
            }
        });
    }

    private void cambiarIdioma(String idioma) {
        gestorIdiomas.cambiarIdioma(idioma);

        principalView.actualizarIdioma(gestorIdiomas);
        controladorUsuario.actualizarIdioma();
        controladorBibliotecario.actualizarIdioma();
        controladorAutor.actualizarIdioma();
        controladorLibro.actualizarIdioma();
        controladorPrestamo.actualizarIdioma();
        controladorSancion.actualizarIdioma();
    }

    public void mostrarVentanaPrincipal() {
        this.principalView.setLocationRelativeTo(null);
        this.principalView.setVisible(true);
    }
}
