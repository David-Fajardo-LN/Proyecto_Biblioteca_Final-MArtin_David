/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Logica.Autor;
import Logica.GestorIdioma;
import Logica.Libro;
import Logica.ResultadoOperacion;
import Servicios.AutorServicio;
import Vistas.AutoresViews.AgregarAutorView;
import Vistas.AutoresViews.BuscarAutorView;
import Vistas.AutoresViews.EliminarAutorView;
import Vistas.AutoresViews.ListarAutoresView;
import Vistas.AutoresViews.ModificarAutorView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.ZoneId;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;


public class ControladorAutor {

    private final AutorServicio autorServicio;
    private final GestorIdioma gestorIdiomas;

    private AgregarAutorView agregarAutorView;
    private BuscarAutorView buscarAutorView;
    private EliminarAutorView eliminarAutorView;
    private ModificarAutorView modificarAutorView;
    private ListarAutoresView listarAutoresView;

    private Runnable regresarMenu;
    private Autor autorEncontrado;

    public ControladorAutor(AutorServicio autorServicio, GestorIdioma gestorIdiomas) {

        this.gestorIdiomas = gestorIdiomas;
        this.autorServicio = autorServicio;

        this.agregarAutorView = new AgregarAutorView();
        this.buscarAutorView = new BuscarAutorView();
        this.eliminarAutorView = new EliminarAutorView();
        this.modificarAutorView = new ModificarAutorView();
        this.listarAutoresView = new ListarAutoresView();

        this.autorEncontrado = null;

        configurarEventos();
    }

    public void setRegresarMenu(Runnable regresarMenu) {
        this.regresarMenu = regresarMenu;
    }

    public void configurarEventos() {
        eventoAgregarAutor();
        eventoBuscarAutor();
        eventoBuscarAutorAEliminar();
        eventoEliminarAutor();
        eventoBuscarAutorAModificar();
        eventoModificarAutor();
        eventoListarAutores();

        regresarDeAgregarAutor();
        regresarDeBuscarAutor();
        regresarDeEliminarAutor();
        regresarDeModificarAutor();
        regresarDeListarAutores();
    }

    private void limpiarDatosAuxiliares() {
        autorEncontrado = null;
    }

    private Date localDateADate(LocalDate fecha) {
        return fecha == null ? null : Date.from(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private void agregarAutor() {

        String identificador = agregarAutorView.getTxtIdentificadorAutorNuevo().getText();
        String nombre = agregarAutorView.getTxtNombreAutorNuevo().getText();
        String estiloLiterario = agregarAutorView.getTxtEstiloLiterarioAutorNuevo().getText();
        String nacionalidad = agregarAutorView.getTxtNacionalidadAutorNuevo().getText();
        Date fechaNacimiento = agregarAutorView.getJcFechaNacimientoAutorNuevo().getDate();

        ResultadoOperacion resultado = autorServicio.agregarAutor(identificador, nombre, estiloLiterario, nacionalidad, fechaNacimiento);

        if (resultado.fueExitoso())
            agregarAutorView.limpiarTextos();
        agregarAutorView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void buscarAutor() {
        String identificador = buscarAutorView.getTxtIdentificadorAutorBuscar().getText();

        ResultadoOperacion<Autor> resultado = autorServicio.buscarAutor(identificador);

        if (resultado.fueExitoso()) {
            Autor encontrado = resultado.getDato();
            buscarAutorView.mostrarInformacion(
                    encontrado.getNombre(),
                    encontrado.getEstiloLiterario(),
                    encontrado.getNacionalidad(),
                    encontrado.getFechaDeNacimiento() != null ? encontrado.getFechaDeNacimiento().toString() : ""
            );

            ArrayList<Object[]> filas = new ArrayList<>();
            for (Libro libro : encontrado.getLibros()) {
                filas.add(new Object[]{
                    libro.getISBN(),
                    libro.getNombre(),
                    libro.getFechaDePublicacion(),
                    libro.getCantidadDisponible(),
                    libro.getCantidadTotal()
                });
            }
            buscarAutorView.cargarDatosTabla(filas);
        } else {
            buscarAutorView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        }
    }

    private void buscarAutorAEliminar() {
        String identificador = eliminarAutorView.getTxtIdentificadorAutorAEliminar().getText();

        ResultadoOperacion<Autor> resultado = autorServicio.buscarAutor(identificador);

        if (resultado.fueExitoso()) {
            this.autorEncontrado = resultado.getDato();
            eliminarAutorView.mostrarInformacion(
                    autorEncontrado.getNombre(),
                    autorEncontrado.getEstiloLiterario(),
                    autorEncontrado.getNacionalidad(),
                    autorEncontrado.getFechaDeNacimiento() != null ? autorEncontrado.getFechaDeNacimiento().toString() : ""
            );
        } else {
            autorEncontrado = null;
        }
        eliminarAutorView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void eliminarAutor() {
        if (autorEncontrado == null) {
            eliminarAutorView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarAutor"));
            return;
        }

        String cedulaSupervisor = eliminarAutorView.getTxtCedulaSupervisor().getText();

        ResultadoOperacion resultado = autorServicio.eliminarAutor(autorEncontrado.getIdentificador(), cedulaSupervisor);
        eliminarAutorView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        if (resultado.fueExitoso()) {
            eliminarAutorView.limpiarTextos();
            this.autorEncontrado = null;
        }
    }

    private void buscarAutorAModificar() {
        String identificador = modificarAutorView.getTxtIdentificadorAutorBuscar().getText();

        ResultadoOperacion<Autor> resultado = autorServicio.buscarAutor(identificador);

        if (resultado.fueExitoso()) {
            this.autorEncontrado = resultado.getDato();
            modificarAutorView.mostrarInformacionAutor(
                    autorEncontrado.getNombre(),
                    autorEncontrado.getEstiloLiterario(),
                    autorEncontrado.getNacionalidad(),
                    localDateADate(autorEncontrado.getFechaDeNacimiento())
            );
        } else {
            this.autorEncontrado = null;
            modificarAutorView.limpiarTextos();
        }
        modificarAutorView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void modificarAutor() {
        if (autorEncontrado == null) {
            modificarAutorView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarAutor"));
            return;
        }

        String cedulaSupervisor = modificarAutorView.getTxtCedulaSupervisor().getText();
        String nuevoNombre = modificarAutorView.getTxtNombreAutorModificar().getText();
        String nuevoEstiloL = modificarAutorView.getTxtEstiloLiterarioModificar().getText();
        String nuevaNacionalidad = modificarAutorView.getTxtNacionalidadModificar().getText();
        Date nuevaFechaNacimiento = modificarAutorView.getFechaNacimientoAutorAModificar().getDate();

        ResultadoOperacion resultado = autorServicio.modificarAutor(
                autorEncontrado.getIdentificador(), cedulaSupervisor, nuevoNombre, nuevoEstiloL, nuevaNacionalidad, nuevaFechaNacimiento);

        modificarAutorView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));

        if (resultado.fueExitoso()) {
            modificarAutorView.limpiarTextos();
            this.autorEncontrado = null;
        }
    }

    private void listarAutores() {
        ResultadoOperacion resultado = autorServicio.obtenerListaAutores();

        ArrayList<Autor> autores = (ArrayList<Autor>) resultado.getDato();
        ArrayList<Object[]> filas = new ArrayList<>();

        for (Autor a : autores) {
            filas.add(new Object[]{
                a.getIdentificador(),
                a.getNombre(),
                a.getNacionalidad(),
                a.getEstiloLiterario(),
                a.getFechaDeNacimiento()
            });
        }

        listarAutoresView.cargarDatosTabla(filas);
    }

    public void eventoAgregarAutor() {
        agregarAutorView.getBtnAgregarAutor().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarAutor();
            }
        });
    }

    public void eventoBuscarAutor() {
        buscarAutorView.getBtnBuscarAutor().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarAutor();
            }
        });
    }

    public void eventoBuscarAutorAEliminar() {
        eliminarAutorView.getBtnBuscarAutor().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarAutorAEliminar();
            }
        });
    }

    public void eventoEliminarAutor() {
        eliminarAutorView.getBtnEliminarAutor().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarAutor();
            }
        });
    }

    public void eventoBuscarAutorAModificar() {
        modificarAutorView.getBtnBuscarAutor().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarAutorAModificar();
            }
        });
    }

    public void eventoModificarAutor() {
        modificarAutorView.getBtnModificar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarAutor();
            }
        });
    }

    public void eventoListarAutores() {
        listarAutoresView.getBtnListarAutores().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarAutores();
            }
        });
    }

    public void regresarDeAgregarAutor() {
        agregarAutorView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarAutorView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                agregarAutorView.setVisible(false);
            }
        });
    }

    public void regresarDeBuscarAutor() {
        buscarAutorView.getBtnRegresar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarAutorView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                buscarAutorView.setVisible(false);
            }
        });
    }

    public void regresarDeEliminarAutor() {
        eliminarAutorView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarAutorView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                eliminarAutorView.setVisible(false);
            }
        });
    }

    public void regresarDeModificarAutor() {
        modificarAutorView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarAutorView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                modificarAutorView.setVisible(false);
            }
        });
    }

    public void regresarDeListarAutores() {
        listarAutoresView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarAutoresView.limpiarTabla();
                regresarMenu.run();
                listarAutoresView.setVisible(false);
            }
        });
    }

    public void mostrarVentanaAgregarAutor() {
        this.agregarAutorView.setLocationRelativeTo(null);
        this.agregarAutorView.setVisible(true);
    }

    public void mostrarVentanaBuscarAutor() {
        this.buscarAutorView.setLocationRelativeTo(null);
        this.buscarAutorView.setVisible(true);
    }

    public void mostrarVentanaEliminarAutor() {
        this.eliminarAutorView.setLocationRelativeTo(null);
        this.eliminarAutorView.setVisible(true);
    }

    public void mostrarVentanaModificarAutor() {
        this.modificarAutorView.setLocationRelativeTo(null);
        this.modificarAutorView.setVisible(true);
    }

    public void mostrarVentanaListarAutores() {
        this.listarAutoresView.setLocationRelativeTo(null);
        this.listarAutoresView.setVisible(true);
    }

    public void actualizarIdioma() {
        agregarAutorView.actualizarIdioma(gestorIdiomas);
        buscarAutorView.actualizarIdioma(gestorIdiomas);
        eliminarAutorView.actualizarIdioma(gestorIdiomas);
        modificarAutorView.actualizarIdioma(gestorIdiomas);
        listarAutoresView.actualizarIdioma(gestorIdiomas);
    }
}
