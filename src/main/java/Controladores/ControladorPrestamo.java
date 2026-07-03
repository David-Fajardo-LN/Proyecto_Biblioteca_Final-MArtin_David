/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Logica.GestorIdioma;
import Logica.Prestamo;
import Logica.ResultadoOperacion;
import Servicios.PrestamoServicio;
import Vistas.PrestamoViews.BuscarPrestamoView;
import Vistas.PrestamoViews.EliminarPrestamoView;
import Vistas.PrestamoViews.ListarPrestamosView;
import Vistas.PrestamoViews.ModificarPrestamoView;
import Vistas.PrestamoViews.RegistrarDevolucionView;
import Vistas.PrestamoViews.RegistrarPrestamoView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author User
 */
public class ControladorPrestamo {

    private final PrestamoServicio prestamoServicio;
    private final GestorIdioma gestorIdiomas;

    private RegistrarPrestamoView registrarPrestamoView;
    private BuscarPrestamoView buscarPrestamoView;
    private EliminarPrestamoView eliminarPrestamoView;
    private ModificarPrestamoView modificarPrestamoView;
    private RegistrarDevolucionView registrarDevolucionView;
    private ListarPrestamosView listarPrestamosView;

    private Runnable regresarMenu;
    private Prestamo prestamoEncontrado;

    public ControladorPrestamo(PrestamoServicio prestamoServicio, GestorIdioma gestorIdiomas) {

        this.gestorIdiomas = gestorIdiomas;
        this.prestamoServicio = prestamoServicio;

        this.registrarPrestamoView = new RegistrarPrestamoView();
        this.buscarPrestamoView = new BuscarPrestamoView();
        this.eliminarPrestamoView = new EliminarPrestamoView();
        this.modificarPrestamoView = new ModificarPrestamoView();
        this.registrarDevolucionView = new RegistrarDevolucionView();
        this.listarPrestamosView = new ListarPrestamosView();

        this.prestamoEncontrado = null;

        configurarEventos();
    }

    public void setRegresarMenu(Runnable regresarMenu) {
        this.regresarMenu = regresarMenu;
    }

    public void configurarEventos() {
        eventoRegistrarPrestamo();
        eventoBuscarPrestamo();
        eventoBuscarPrestamoAEliminar();
        eventoEliminarPrestamo();
        eventoBuscarPrestamoAModificar();
        eventoModificarPrestamo();
        eventoBuscarPrestamoADevolver();
        eventoRegistrarDevolucion();
        eventoLimpiarCamposDevolucion();
        eventoListarPrestamos();

        regresarDeRegistrarPrestamo();
        regresarDeBuscarPrestamo();
        regresarDeEliminarPrestamo();
        regresarDeModificarPrestamo();
        regresarDeRegistrarDevolucion();
        regresarDeListarPrestamos();
    }

    private void limpiarDatosAuxiliares() {
        prestamoEncontrado = null;
    }

    private void registrarPrestamo() {

        String codigoPrestamo = registrarPrestamoView.getTxtCodigoPrestamo().getText();
        String isbnLibro = registrarPrestamoView.getTxtISBNDeLibroAPrestar().getText();
        String cedulaBibliotecario = registrarPrestamoView.getTxtCedulaDeBibliotecario().getText();
        String cedulaUsuario = registrarPrestamoView.getTxtCedulaDeUsuario().getText();

        
        ResultadoOperacion resultado = prestamoServicio.registrarPrestamo(codigoPrestamo, isbnLibro, cedulaBibliotecario, cedulaUsuario);

        if (resultado.fueExitoso())
            registrarPrestamoView.limpiarTextos();
        registrarPrestamoView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void buscarPrestamo() {
        String codigo = buscarPrestamoView.getTxtCodigoPrestamoBuscar().getText();

        ResultadoOperacion<Prestamo> resultado = prestamoServicio.buscarPrestamo(codigo);

        if (resultado.fueExitoso()) {
            Prestamo p = resultado.getDato();
            buscarPrestamoView.mostrarInformacion(
                    p.getUsuario().getNombre(),
                    p.getLibro().getNombre(),
                    p.getFechaDePrestamo() != null ? p.getFechaDePrestamo().toString() : "",
                    p.getFechaLimiteDePrestamo() != null ? p.getFechaLimiteDePrestamo().toString() : "",
                    p.getFechaDeDevolucion() != null ? p.getFechaDeDevolucion().toString() : "",
                    p.getSancion() != null ? String.valueOf(p.getSancion().getMonto()) : ""
            );
        } else {
            buscarPrestamoView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        }
    }

    private void buscarPrestamoAEliminar() {
        String codigo = eliminarPrestamoView.getTxtCodigoPrestamoAEliminar().getText();

        ResultadoOperacion<Prestamo> resultado = prestamoServicio.buscarPrestamo(codigo);

        if (resultado.fueExitoso()) {
            this.prestamoEncontrado = resultado.getDato();
            Prestamo p = prestamoEncontrado;
            eliminarPrestamoView.mostrarInformacion(
                    p.getUsuario().getNombre(),
                    p.getLibro().getNombre(),
                    p.getFechaDePrestamo() != null ? p.getFechaDePrestamo().toString() : "",
                    p.getFechaLimiteDePrestamo() != null ? p.getFechaLimiteDePrestamo().toString() : "",
                    p.getFechaDeDevolucion() != null ? p.getFechaDeDevolucion().toString() : "",
                    p.getSancion() != null ? String.valueOf(p.getSancion().getMonto()) : ""
            );
        } else {
            prestamoEncontrado = null;
        }
        eliminarPrestamoView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void eliminarPrestamo() {
        if (prestamoEncontrado == null) {
            eliminarPrestamoView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarPrestamo"));
            return;
        }

        String cedulaSupervisor = eliminarPrestamoView.getTxtCedulaSupervisor().getText();

        ResultadoOperacion resultado = prestamoServicio.eliminarPrestamo(prestamoEncontrado.getCodigo(), cedulaSupervisor);
        eliminarPrestamoView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        if (resultado.fueExitoso()) {
            eliminarPrestamoView.limpiarTextos();
            this.prestamoEncontrado = null;
        }
    }

    private void buscarPrestamoAModificar() {
        String codigo = modificarPrestamoView.getTxtCodigoPrestamoModificar().getText();

        ResultadoOperacion<Prestamo> resultado = prestamoServicio.buscarPrestamo(codigo);

        if (resultado.fueExitoso()) {
            this.prestamoEncontrado = resultado.getDato();
        } else {
            this.prestamoEncontrado = null;
            modificarPrestamoView.limpiarTextos();
        }
        modificarPrestamoView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void modificarPrestamo() {
        if (prestamoEncontrado == null) {
            modificarPrestamoView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarPrestamo"));
            return;
        }

        String cedulaUsuario = modificarPrestamoView.getTxtCedulaUsuarioModificar().getText();
        String isbnLibro = modificarPrestamoView.getTxtISBNLibroModificar().getText();
        Date fechaDevolucion = modificarPrestamoView.getJDateChooser1().getDate();

        ResultadoOperacion resultado = prestamoServicio.modificarPrestamo(prestamoEncontrado.getCodigo(), cedulaUsuario, isbnLibro, fechaDevolucion);

        modificarPrestamoView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));

        if (resultado.fueExitoso()) {
            modificarPrestamoView.limpiarTextos();
            this.prestamoEncontrado = null;
        }
    }

    private void buscarPrestamoADevolver() {
        String codigo = registrarDevolucionView.getTxtCodigoPrestamoBuscar().getText();

        ResultadoOperacion<Prestamo> resultado = prestamoServicio.buscarPrestamo(codigo);

        if (resultado.fueExitoso()) {
            this.prestamoEncontrado = resultado.getDato();
            Prestamo p = prestamoEncontrado;
            registrarDevolucionView.mostrarInformacion(
                    p.getUsuario().getNombre(),
                    p.getLibro().getNombre(),
                    p.getFechaLimiteDePrestamo() != null ? p.getFechaLimiteDePrestamo().toString() : "",
                    p.getFechaDePrestamo() != null ? p.getFechaDePrestamo().toString() : "",
                    p.getFechaDeDevolucion() != null ? p.getFechaDeDevolucion().toString() : "",
                    p.getSancion() != null ? p.getSancion().getDescripción() : "",
                    p.getSancion() != null ? String.valueOf(p.getSancion().getMonto()) : ""
            );
        } else {
            this.prestamoEncontrado = null;
        }
        registrarDevolucionView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void registrarDevolucion() {
        if (prestamoEncontrado == null) {
            registrarDevolucionView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarPrestamo"));
            return;
        }

        ResultadoOperacion resultado = prestamoServicio.registrarDevolucion(prestamoEncontrado.getCodigo());
        registrarDevolucionView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));

        if (resultado.fueExitoso()) {
            registrarDevolucionView.limpiarTextos();
            this.prestamoEncontrado = null;
        }
    }

    private void listarPrestamos() {
        ResultadoOperacion resultado = prestamoServicio.obtenerListaPrestamos();

        ArrayList<Prestamo> prestamos = (ArrayList<Prestamo>) resultado.getDato();
        ArrayList<Object[]> filas = new ArrayList<>();

        for (Prestamo p : prestamos) {
            filas.add(new Object[]{
                p.getCodigo(),
                p.getFechaDePrestamo(),
                p.getFechaLimiteDePrestamo(),
                p.getFechaDeDevolucion(),
                p.getUsuario().getCedula(),
                p.getLibro().getISBN()
            });
        }

        listarPrestamosView.cargarDatosTabla(filas);
    }

    public void eventoRegistrarPrestamo() {
        registrarPrestamoView.getBtnRegistrarPrestamo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarPrestamo();
            }
        });
    }

    public void eventoBuscarPrestamo() {
        buscarPrestamoView.getBtnBuscarPrestamo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPrestamo();
            }
        });
    }

    public void eventoBuscarPrestamoAEliminar() {
        eliminarPrestamoView.getBtnBuscarPrestamo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPrestamoAEliminar();
            }
        });
    }

    public void eventoEliminarPrestamo() {
        eliminarPrestamoView.getBtnEliminarPrestamo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarPrestamo();
            }
        });
    }

    public void eventoBuscarPrestamoAModificar() {
        modificarPrestamoView.getBtnBuscarPrestamo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPrestamoAModificar();
            }
        });
    }

    public void eventoModificarPrestamo() {
        modificarPrestamoView.getBtnModificar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarPrestamo();
            }
        });
    }

    public void eventoBuscarPrestamoADevolver() {
        registrarDevolucionView.getBtnBuscarPrestamo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPrestamoADevolver();
            }
        });
    }

    public void eventoRegistrarDevolucion() {
        registrarDevolucionView.getBtnRegistrarDevolucion().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarDevolucion();
            }
        });
    }

    public void eventoLimpiarCamposDevolucion() {
        registrarDevolucionView.getBtnLimpiarCampos().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarDevolucionView.limpiarTextos();
                limpiarDatosAuxiliares();
            }
        });
    }

    public void eventoListarPrestamos() {
        listarPrestamosView.getBtnListarPrestamos().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarPrestamos();
            }
        });
    }

    public void regresarDeRegistrarPrestamo() {
        registrarPrestamoView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarPrestamoView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                registrarPrestamoView.setVisible(false);
            }
        });
    }

    public void regresarDeBuscarPrestamo() {
        buscarPrestamoView.getBtnRegresar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPrestamoView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                buscarPrestamoView.setVisible(false);
            }
        });
    }

    public void regresarDeEliminarPrestamo() {
        eliminarPrestamoView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarPrestamoView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                eliminarPrestamoView.setVisible(false);
            }
        });
    }

    public void regresarDeModificarPrestamo() {
        modificarPrestamoView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarPrestamoView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                modificarPrestamoView.setVisible(false);
            }
        });
    }

    public void regresarDeRegistrarDevolucion() {
        registrarDevolucionView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarDevolucionView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                registrarDevolucionView.setVisible(false);
            }
        });
    }

    public void regresarDeListarPrestamos() {
        listarPrestamosView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarPrestamosView.limpiarTabla();
                regresarMenu.run();
                listarPrestamosView.setVisible(false);
            }
        });
    }

    public void mostrarVentanaRegistrarPrestamo() {
        this.registrarPrestamoView.setLocationRelativeTo(null);
        this.registrarPrestamoView.setVisible(true);
    }

    public void mostrarVentanaBuscarPrestamo() {
        this.buscarPrestamoView.setLocationRelativeTo(null);
        this.buscarPrestamoView.setVisible(true);
    }

    public void mostrarVentanaEliminarPrestamo() {
        this.eliminarPrestamoView.setLocationRelativeTo(null);
        this.eliminarPrestamoView.setVisible(true);
    }

    public void mostrarVentanaModificarPrestamo() {
        this.modificarPrestamoView.setLocationRelativeTo(null);
        this.modificarPrestamoView.setVisible(true);
    }

    public void mostrarVentanaRegistrarDevolucion() {
        this.registrarDevolucionView.setLocationRelativeTo(null);
        this.registrarDevolucionView.setVisible(true);
    }

    public void mostrarVentanaListarPrestamos() {
        this.listarPrestamosView.setLocationRelativeTo(null);
        this.listarPrestamosView.setVisible(true);
    }

    public void actualizarIdioma() {
        registrarPrestamoView.actualizarIdioma(gestorIdiomas);
        buscarPrestamoView.actualizarIdioma(gestorIdiomas);
        eliminarPrestamoView.actualizarIdioma(gestorIdiomas);
        modificarPrestamoView.actualizarIdioma(gestorIdiomas);
        registrarDevolucionView.actualizarIdioma(gestorIdiomas);
        listarPrestamosView.actualizarIdioma(gestorIdiomas);
    }
}
