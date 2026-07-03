/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Logica.Bibliotecario;
import Logica.GestorIdioma;
import Logica.Prestamo;
import Logica.ResultadoOperacion;
import Servicios.BibliotecarioServicio;
import Vistas.BibliotecarioViews.AgregarBibliotecarioView;
import Vistas.BibliotecarioViews.BuscarBibliotecarioView;
import Vistas.BibliotecarioViews.EliminarBibliotecarioView;
import Vistas.BibliotecarioViews.ListarBibliotecariosView;
import Vistas.BibliotecarioViews.ModificarBibliotevcarioView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class ControladorBibliotecario {

    private final BibliotecarioServicio bibliotecarioServicio;
    private final GestorIdioma gestorIdiomas;

    private AgregarBibliotecarioView agregarBibliotecarioView;
    private BuscarBibliotecarioView buscarBibliotecarioView;
    private EliminarBibliotecarioView eliminarBibliotecarioView;
    private ModificarBibliotevcarioView modificarBibliotecarioView;
    private ListarBibliotecariosView listarBibliotecariosView;

    private Runnable regresarMenu;
    private Bibliotecario bibliotecarioEncontrado;

    public ControladorBibliotecario(BibliotecarioServicio bibliotecarioServicio, GestorIdioma gestorIdiomas) {

        this.gestorIdiomas = gestorIdiomas;
        this.bibliotecarioServicio = bibliotecarioServicio;

        this.agregarBibliotecarioView = new AgregarBibliotecarioView();
        this.buscarBibliotecarioView = new BuscarBibliotecarioView();
        this.eliminarBibliotecarioView = new EliminarBibliotecarioView();
        this.modificarBibliotecarioView = new ModificarBibliotevcarioView();
        this.listarBibliotecariosView = new ListarBibliotecariosView();

        this.bibliotecarioEncontrado = null;

        configurarEventos();
    }

    public void setRegresarMenu(Runnable regresarMenu) {
        this.regresarMenu = regresarMenu;
    }

    public void configurarEventos() {
        eventoAgregarBibliotecario();
        eventoBuscarBibliotecario();
        eventoBuscarBibliotecarioAEliminar();
        eventoEliminarBibliotecario();
        eventoBuscarBibliotecarioAModificar();
        eventoModificarBibliotecario();
        eventoListarBibliotecarios();

        regresarDeAgregarBibliotecario();
        regresarDeBuscarBibliotecario();
        regresarDeEliminarBibliotecario();
        regresarDeModificarBibliotecario();
        regresarDeListarBibliotecarios();
    }

    private void limpiarDatosAuxiliares() {
        bibliotecarioEncontrado = null;
    }

    private void agregarBibliotecario() {

        String cedula = agregarBibliotecarioView.getTxtCedulaBibliotecarioNuevo().getText();
        String nombre = agregarBibliotecarioView.getTxtNombreBibliotecarioNuevo().getText();
        String telefono = agregarBibliotecarioView.getTxtNumeroBibliotecarioNuevo().getText();
        String correo = agregarBibliotecarioView.getTxtCorreoBibliotecarioNuevo().getText();
        String sector = agregarBibliotecarioView.getTxtSectorBibliotecarioNuevo().getText();

        ResultadoOperacion resultado = bibliotecarioServicio.agregarBibliotecario(cedula, nombre, telefono, correo, sector);

        if (resultado.fueExitoso())
            agregarBibliotecarioView.limpiarTextos();
        agregarBibliotecarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void buscarBibliotecario() {
        String cedula = buscarBibliotecarioView.getTxtCedulaBibliotecarioBuscar().getText();

        ResultadoOperacion<Bibliotecario> resultado = bibliotecarioServicio.buscarBibliotecario(cedula);

        if (resultado.fueExitoso()) {
            Bibliotecario encontrado = resultado.getDato();
            buscarBibliotecarioView.mostrarInformacion(encontrado.getNombre(), encontrado.getTelefono(), encontrado.getEmail(), encontrado.getSector());

            ArrayList<Object[]> filas = new ArrayList<>();

            for (Prestamo prestamo : encontrado.getPrestamos()) {
                filas.add(new Object[]{
                    prestamo.getCodigo(),
                    prestamo.getFechaDePrestamo(),
                    prestamo.getFechaDeDevolucion(),
                    prestamo.getUsuario().getCedula(),
                    prestamo.getSancion() != null ? String.valueOf(prestamo.getSancion().getMonto()) : "Ninguna"
                });
            }

            buscarBibliotecarioView.cargarDatosTabla(filas);
        } else {
            buscarBibliotecarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        }
    }

    private void buscarBibliotecarioAEliminar() {
        String cedula = eliminarBibliotecarioView.getTxtCedulaBibliotecarioAEliminar().getText();

        ResultadoOperacion<Bibliotecario> resultado = bibliotecarioServicio.buscarBibliotecario(cedula);

        if (resultado.fueExitoso()) {
            this.bibliotecarioEncontrado = resultado.getDato();
            eliminarBibliotecarioView.mostrarInformacion(
                    bibliotecarioEncontrado.getNombre(),
                    bibliotecarioEncontrado.getTelefono(),
                    bibliotecarioEncontrado.getEmail(),
                    bibliotecarioEncontrado.getSector());
        } else {
            bibliotecarioEncontrado = null;
        }
        eliminarBibliotecarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void eliminarBibliotecario() {
        if (bibliotecarioEncontrado == null) {
            eliminarBibliotecarioView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarBibliotecario"));
            return;
        }

        String cedulaSupervisor = eliminarBibliotecarioView.getTxtCedulaSupervisor().getText();

        ResultadoOperacion resultado = bibliotecarioServicio.eliminarBibliotecario(cedulaSupervisor, bibliotecarioEncontrado.getCedula());
        eliminarBibliotecarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        if (resultado.fueExitoso()) {
            eliminarBibliotecarioView.limpiarTextos();
            this.bibliotecarioEncontrado = null;
        }
    }

    private void buscarBibliotecarioAModificar() {
        String cedula = modificarBibliotecarioView.getTxtCedulaBibliotecarioBuscar().getText();

        ResultadoOperacion<Bibliotecario> resultado = bibliotecarioServicio.buscarBibliotecario(cedula);

        if (resultado.fueExitoso()) {
            this.bibliotecarioEncontrado = resultado.getDato();
            modificarBibliotecarioView.mostrarInformacionBibliotecario(
                    bibliotecarioEncontrado.getNombre(),
                    bibliotecarioEncontrado.getTelefono(),
                    bibliotecarioEncontrado.getEmail(),
                    bibliotecarioEncontrado.getSector());
        } else {
            bibliotecarioEncontrado = null;
            modificarBibliotecarioView.limpiarTextos();
        }
        modificarBibliotecarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void modificarBibliotecario() {

        if (bibliotecarioEncontrado == null) {
            modificarBibliotecarioView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarBibliotecario"));
            return;
        }

        if (!modificarBibliotecarioView.getRbtnPermisoBasico().isSelected()
                && !modificarBibliotecarioView.getRbtnPermisoAvanzado().isSelected()) {
            modificarBibliotecarioView.mostrarMensaje(gestorIdiomas.get("mensajeError_NivelDePermisoVacio"));
            return;
        }

        String cedulaSupervisor = modificarBibliotecarioView.getTxtCedulaSupervisor().getText();
        String nuevoNombre = modificarBibliotecarioView.getTxtNombreBibliotecarioModificar().getText();
        String nuevoTelefono = modificarBibliotecarioView.getTxtNumeroBibliotecarioModificar().getText();
        String nuevoCorreo = modificarBibliotecarioView.getTxtCorreoBibliotecarioModificar().getText();
        String nuevoSector = modificarBibliotecarioView.getTxtSectorArea().getText();
        boolean nivelPermiso = modificarBibliotecarioView.getRbtnPermisoAvanzado().isSelected();

        ResultadoOperacion resultado = bibliotecarioServicio.modificarBibliotecario(
                cedulaSupervisor, bibliotecarioEncontrado.getCedula(), nuevoNombre, nuevoTelefono, nuevoCorreo, nivelPermiso, nuevoSector);

        modificarBibliotecarioView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));

        if (resultado.fueExitoso()) {
            modificarBibliotecarioView.limpiarTextos();
            this.bibliotecarioEncontrado = null;
        }
    }

    private void listarBibliotecarios() {
        ResultadoOperacion resultado = bibliotecarioServicio.obtenerListaBibliotecarios();

        ArrayList<Bibliotecario> bibliotecarios = (ArrayList<Bibliotecario>) resultado.getDato();
        ArrayList<Object[]> filas = new ArrayList<>();

        for (Bibliotecario b : bibliotecarios) {
            filas.add(new Object[]{
                b.getCedula(),
                b.getNombre(),
                b.getEmail(),
                b.getTelefono(),
                b.getSector(),
                b.getCargo()
            });
        }

        listarBibliotecariosView.cargarDatosTabla(filas);
    }

    public void eventoAgregarBibliotecario() {
        agregarBibliotecarioView.getBtnAgregarBibliotecario().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarBibliotecario();
            }
        });
    }

    public void eventoBuscarBibliotecario() {
        buscarBibliotecarioView.getBtnBuscarBibliotecario().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarBibliotecario();
            }
        });
    }

    public void eventoBuscarBibliotecarioAEliminar() {
        eliminarBibliotecarioView.getBtnBuscarBibliotecario().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarBibliotecarioAEliminar();
            }
        });
    }

    public void eventoEliminarBibliotecario() {
        eliminarBibliotecarioView.getBtnEliminarBibliotecario().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarBibliotecario();
            }
        });
    }

    public void eventoBuscarBibliotecarioAModificar() {
        modificarBibliotecarioView.getBtnBuscarBibliotecario().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarBibliotecarioAModificar();
            }
        });
    }

    public void eventoModificarBibliotecario() {
        modificarBibliotecarioView.getBtnModificar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarBibliotecario();
            }
        });
    }

    public void eventoListarBibliotecarios() {
        listarBibliotecariosView.getBtnListarBibliotecarios().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarBibliotecarios();
            }
        });
    }

    public void regresarDeAgregarBibliotecario() {
        agregarBibliotecarioView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarBibliotecarioView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                agregarBibliotecarioView.setVisible(false);
            }
        });
    }

    public void regresarDeBuscarBibliotecario() {
        buscarBibliotecarioView.getBtnRegresar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarBibliotecarioView.LimpiarTextos();
                buscarBibliotecarioView.LimpiarTabla();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                buscarBibliotecarioView.setVisible(false);
            }
        });
    }

    public void regresarDeEliminarBibliotecario() {
        eliminarBibliotecarioView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarBibliotecarioView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                eliminarBibliotecarioView.setVisible(false);
            }
        });
    }

    public void regresarDeModificarBibliotecario() {
        modificarBibliotecarioView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarBibliotecarioView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                modificarBibliotecarioView.setVisible(false);
            }
        });
    }

    public void regresarDeListarBibliotecarios() {
        listarBibliotecariosView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarBibliotecariosView.limpiarTabla();
                regresarMenu.run();
                listarBibliotecariosView.setVisible(false);
            }
        });
    }

    public void mostrarVentanaAgregarBibliotecario() {
        this.agregarBibliotecarioView.setLocationRelativeTo(null);
        this.agregarBibliotecarioView.setVisible(true);
    }

    public void mostrarVentanaBuscarBibliotecario() {
        this.buscarBibliotecarioView.setLocationRelativeTo(null);
        this.buscarBibliotecarioView.setVisible(true);
    }

    public void mostrarVentanaEliminarBibliotecario() {
        this.eliminarBibliotecarioView.setLocationRelativeTo(null);
        this.eliminarBibliotecarioView.setVisible(true);
    }

    public void mostrarVentanaModificarBibliotecario() {
        this.modificarBibliotecarioView.setLocationRelativeTo(null);
        this.modificarBibliotecarioView.setVisible(true);
    }

    public void mostrarVentanaListarBibliotecarios() {
        this.listarBibliotecariosView.setLocationRelativeTo(null);
        this.listarBibliotecariosView.setVisible(true);
    }

    public void actualizarIdioma() {
        agregarBibliotecarioView.actualizarIdioma(gestorIdiomas);
        buscarBibliotecarioView.actualizarIdioma(gestorIdiomas);
        eliminarBibliotecarioView.actualizarIdioma(gestorIdiomas);
        modificarBibliotecarioView.actualizarIdioma(gestorIdiomas);
        listarBibliotecariosView.actualizarIdioma(gestorIdiomas);
    }
}
