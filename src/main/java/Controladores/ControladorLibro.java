/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Logica.GestorIdioma;
import Logica.Libro;
import Logica.ResultadoOperacion;
import Servicios.LibroServicio;
import Vistas.LibroViews.AgregarLibroView;
import Vistas.LibroViews.BuscarLibroView;
import Vistas.LibroViews.EliminarLibroView;
import Vistas.LibroViews.ListarLibrosView;
import Vistas.LibroViews.ModificarLibro;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author User
 */
public class ControladorLibro {

    private final LibroServicio libroServicio;
    private final GestorIdioma gestorIdiomas;

    private AgregarLibroView agregarLibroView;
    private BuscarLibroView buscarLibroView;
    private EliminarLibroView eliminarLibroView;
    private ModificarLibro modificarLibroView;
    private ListarLibrosView listarLibrosView;

    private Runnable regresarMenu;
    private Libro libroEncontrado;

    public ControladorLibro(LibroServicio libroServicio, GestorIdioma gestorIdiomas) {

        this.gestorIdiomas = gestorIdiomas;
        this.libroServicio = libroServicio;

        this.agregarLibroView = new AgregarLibroView();
        this.buscarLibroView = new BuscarLibroView();
        this.eliminarLibroView = new EliminarLibroView();
        this.modificarLibroView = new ModificarLibro();
        this.listarLibrosView = new ListarLibrosView();

        this.libroEncontrado = null;

        configurarEventos();
    }

    public void setRegresarMenu(Runnable regresarMenu) {
        this.regresarMenu = regresarMenu;
    }

    public void configurarEventos() {
        eventoAgregarLibro();
        eventoBuscarLibro();
        eventoBuscarLibroAEliminar();
        eventoEliminarLibro();
        eventoBuscarLibroAModificar();
        eventoModificarLibro();
        eventoListarLibros();

        regresarDeAgregarLibro();
        regresarDeBuscarLibro();
        regresarDeEliminarLibro();
        regresarDeModificarLibro();
        regresarDeListarLibros();
    }

    private void limpiarDatosAuxiliares() {
        libroEncontrado = null;
    }

    private Date localDateADate(LocalDate fecha) {
        return fecha == null ? null : Date.from(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private void agregarLibro() {

        String isbn = agregarLibroView.getTxtISBN().getText();
        String nombre = agregarLibroView.getTxtNombre().getText();
        String cantidadTotal = agregarLibroView.getTxtCantidadTotal().getText();
        String identificadorAutor = agregarLibroView.getTxtIdentificadorAutor().getText();
        String generoLiterario = agregarLibroView.getTxtGeneroLiterario().getText();
        Date fechaPublicacion = agregarLibroView.getJcFechaDePublicacion().getDate();

        ResultadoOperacion resultado = libroServicio.agregarLibro(isbn, nombre, cantidadTotal, identificadorAutor, generoLiterario, fechaPublicacion);

        if (resultado.fueExitoso())
            agregarLibroView.limpiarTextos();
        agregarLibroView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void buscarLibro() {
        String isbn = buscarLibroView.getTxtISBNBuscar().getText();

        ResultadoOperacion<Libro> resultado = libroServicio.buscarLibro(isbn);

        if (resultado.fueExitoso()) {
            Libro l = resultado.getDato();
            buscarLibroView.mostrarInformacion(
                    l.getNombre(),
                    l.getGeneroLiterario(),
                    String.valueOf(l.getCantidadDisponible()),
                    String.valueOf(l.getCantidadTotal()),
                    l.getFechaDePublicacion() != null ? l.getFechaDePublicacion().toString() : "",
                    l.getAutor() != null ? l.getAutor().getNombre() : ""
            );
        } else {
            buscarLibroView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        }
    }

    private void buscarLibroAEliminar() {
        String isbn = eliminarLibroView.getTxtISBNAEliminar().getText();

        ResultadoOperacion<Libro> resultado = libroServicio.buscarLibro(isbn);

        if (resultado.fueExitoso()) {
            this.libroEncontrado = resultado.getDato();
            eliminarLibroView.mostrarInformacion(
                    libroEncontrado.getNombre(),
                    libroEncontrado.getAutor() != null ? libroEncontrado.getAutor().getNombre() : "",
                    libroEncontrado.getGeneroLiterario(),
                    libroEncontrado.getFechaDePublicacion() != null ? libroEncontrado.getFechaDePublicacion().toString() : "",
                    String.valueOf(libroEncontrado.getCantidadTotal()),
                    String.valueOf(libroEncontrado.getCantidadDisponible())
            );
        } else {
            libroEncontrado = null;
        }
        eliminarLibroView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void eliminarLibro() {
        if (libroEncontrado == null) {
            eliminarLibroView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarLibro"));
            return;
        }

        String cedulaSupervisor = eliminarLibroView.getTxtCedulaSupervisor().getText();

        ResultadoOperacion resultado = libroServicio.eliminarLibro(libroEncontrado.getISBN(), cedulaSupervisor);
        eliminarLibroView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        if (resultado.fueExitoso()) {
            eliminarLibroView.limpiarTextos();
            this.libroEncontrado = null;
        }
    }

    private void buscarLibroAModificar() {
        String isbn = modificarLibroView.getTxtISBNBuscar().getText();

        ResultadoOperacion<Libro> resultado = libroServicio.buscarLibro(isbn);

        if (resultado.fueExitoso()) {
            this.libroEncontrado = resultado.getDato();
            modificarLibroView.mostrarInformacionLibro(
                    libroEncontrado.getNombre(),
                    libroEncontrado.getGeneroLiterario(),
                    String.valueOf(libroEncontrado.getCantidadTotal()),
                    String.valueOf(libroEncontrado.getCantidadDisponible()),
                    localDateADate(libroEncontrado.getFechaDePublicacion())
            );
        } else {
            this.libroEncontrado = null;
            modificarLibroView.limpiarTextos();
        }
        modificarLibroView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void modificarLibro() {
        if (libroEncontrado == null) {
            modificarLibroView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarLibro"));
            return;
        }

        String cedulaSupervisor = modificarLibroView.getTxtCedulaSupervisor().getText();
        String nuevoNombre = modificarLibroView.getTxtNombreModificar().getText();
        String nuevoGeneroL = modificarLibroView.getTxtGeneroLiterarioModificar().getText();
        String nuevaCantidadTotal = modificarLibroView.getTxtCantidadTotalModificar().getText();
        Date nuevaFechaPublicacion = modificarLibroView.getJcFechaPublicacionModificar().getDate();

        ResultadoOperacion resultado = libroServicio.modificarLibro(
                cedulaSupervisor, libroEncontrado.getISBN(), nuevoNombre, nuevoGeneroL, nuevaCantidadTotal, nuevaFechaPublicacion);

        modificarLibroView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));

        if (resultado.fueExitoso()) {
            modificarLibroView.limpiarTextos();
            this.libroEncontrado = null;
        }
    }

    private void listarLibros() {
        ResultadoOperacion resultado = libroServicio.obtenerListaLibros();

        ArrayList<Libro> libros = (ArrayList<Libro>) resultado.getDato();
        ArrayList<Object[]> filas = new ArrayList<>();

        for (Libro l : libros) {
            filas.add(new Object[]{
                l.getISBN(),
                l.getNombre(),
                l.getFechaDePublicacion(),
                l.getCantidadDisponible(),
                l.getCantidadTotal(),
                l.getGeneroLiterario(),
                l.getAutor() != null ? l.getAutor().getNombre() : ""
            });
        }

        listarLibrosView.cargarDatosTabla(filas);
    }

    public void eventoAgregarLibro() {
        agregarLibroView.getBtnAgregarLibro().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarLibro();
            }
        });
    }

    public void eventoBuscarLibro() {
        buscarLibroView.getBtnBuscarLibro().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarLibro();
            }
        });
    }

    public void eventoBuscarLibroAEliminar() {
        eliminarLibroView.getBtnBuscarLibro().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarLibroAEliminar();
            }
        });
    }

    public void eventoEliminarLibro() {
        eliminarLibroView.getBtnEliminar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarLibro();
            }
        });
    }

    public void eventoBuscarLibroAModificar() {
        modificarLibroView.getBtnBuscarLibro().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarLibroAModificar();
            }
        });
    }

    public void eventoModificarLibro() {
        modificarLibroView.getBtnModificar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarLibro();
            }
        });
    }

    public void eventoListarLibros() {
        listarLibrosView.getBtnListarLibros().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarLibros();
            }
        });
    }

    public void regresarDeAgregarLibro() {
        agregarLibroView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarLibroView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                agregarLibroView.setVisible(false);
            }
        });
    }

    public void regresarDeBuscarLibro() {
        buscarLibroView.getBtnRegresar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarLibroView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                buscarLibroView.setVisible(false);
            }
        });
    }

    public void regresarDeEliminarLibro() {
        eliminarLibroView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarLibroView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                eliminarLibroView.setVisible(false);
            }
        });
    }

    public void regresarDeModificarLibro() {
        modificarLibroView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarLibroView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                modificarLibroView.setVisible(false);
            }
        });
    }

    public void regresarDeListarLibros() {
        listarLibrosView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarLibrosView.limpiarTabla();
                regresarMenu.run();
                listarLibrosView.setVisible(false);
            }
        });
    }

    public void mostrarVentanaAgregarLibro() {
        this.agregarLibroView.setLocationRelativeTo(null);
        this.agregarLibroView.setVisible(true);
    }

    public void mostrarVentanaBuscarLibro() {
        this.buscarLibroView.setLocationRelativeTo(null);
        this.buscarLibroView.setVisible(true);
    }

    public void mostrarVentanaEliminarLibro() {
        this.eliminarLibroView.setLocationRelativeTo(null);
        this.eliminarLibroView.setVisible(true);
    }

    public void mostrarVentanaModificarLibro() {
        this.modificarLibroView.setLocationRelativeTo(null);
        this.modificarLibroView.setVisible(true);
    }

    public void mostrarVentanaListarLibros() {
        this.listarLibrosView.setLocationRelativeTo(null);
        this.listarLibrosView.setVisible(true);
    }

    public void actualizarIdioma() {
        agregarLibroView.actualizarIdioma(gestorIdiomas);
        buscarLibroView.actualizarIdioma(gestorIdiomas);
        eliminarLibroView.actualizarIdioma(gestorIdiomas);
        modificarLibroView.actualizarIdioma(gestorIdiomas);
        listarLibrosView.actualizarIdioma(gestorIdiomas);
    }
}
