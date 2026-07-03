/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Logica.GestorIdioma;
import Logica.Prestamo;
import Logica.ResultadoOperacion;
import Logica.Sancion;
import Servicios.PrestamoServicio;
import Servicios.SancionesServicio;
import Vistas.SancionesViews.BuscarSancionView;
import Vistas.SancionesViews.CancelarMontoSancionView;
import Vistas.SancionesViews.ListarSancionesView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class ControladorSancion {

    private final SancionesServicio sancionesServicio;
    private final GestorIdioma gestorIdiomas;

    private BuscarSancionView buscarSancionView;
    private CancelarMontoSancionView cancelarMontoSancionView;
    private ListarSancionesView listarSancionesView;
    private PrestamoServicio prestamoServicio;

    private Runnable regresarMenu;
    private Sancion sancionEncontrada;

    public ControladorSancion(SancionesServicio sancionesServicio, PrestamoServicio prestamoServicio, GestorIdioma gestorIdiomas) {
        this.prestamoServicio = prestamoServicio;
        this.gestorIdiomas = gestorIdiomas;
        this.sancionesServicio = sancionesServicio;

        this.buscarSancionView = new BuscarSancionView();
        this.cancelarMontoSancionView = new CancelarMontoSancionView();
        this.listarSancionesView = new ListarSancionesView();

        this.sancionEncontrada = null;

        configurarEventos();
    }

    public void setRegresarMenu(Runnable regresarMenu) {
        this.regresarMenu = regresarMenu;
    }

    public void configurarEventos() {
        eventoBuscarSancion();
        eventoBuscarSancionACancelar();
        eventoCancelarMontoSancion();
        eventoListarSanciones();

        regresarDeBuscarSancion();
        regresarDeCancelarMontoSancion();
        regresarDeListarSanciones();
    }

    private void limpiarDatosAuxiliares() {
        sancionEncontrada = null;
    }

    private String estadoATexto(boolean estado) {
        return estado ? gestorIdiomas.get("labelSancion_Pendiente") : gestorIdiomas.get("labelSancion_Pagada");
    }

    private void buscarSancion() {
        String codigo = buscarSancionView.getTxtCodigoSancionBuscar().getText();

        ResultadoOperacion<Sancion> resultado = sancionesServicio.buscarSancion(codigo);

        Sancion encontrada = resultado.getDato();
        Prestamo relacionado = encontrada.getPrestamo();
        
        if (resultado.fueExitoso()) {
            Sancion s = resultado.getDato();
            buscarSancionView.mostrarInformacion(
                    s.getFechaDeSancion() != null ? s.getFechaDeSancion().toString() : "",
                    s.getDescripción(),
                    String.valueOf(s.getMonto()),
                    s.getPrestamo() != null ? s.getPrestamo().getCodigo() : "",
                    estadoATexto(s.getEstado()),
                    relacionado.getUsuario().getNombre()
                    
            );
        } else {
            buscarSancionView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
        }
    }

    private void buscarSancionACancelar() {
        String codigo = cancelarMontoSancionView.getTxtCodigoSancionBuscar().getText();

        ResultadoOperacion<Sancion> resultado = sancionesServicio.buscarSancion(codigo);

        if (resultado.fueExitoso()) {
            this.sancionEncontrada = resultado.getDato();
            Sancion s = sancionEncontrada;
            cancelarMontoSancionView.mostrarInformacion(
                    s.getFechaDeSancion() != null ? s.getFechaDeSancion().toString() : "",
                    s.getDescripción(),
                    String.valueOf(s.getMonto()),
                    s.getPrestamo() != null ? s.getPrestamo().getCodigo() : "",
                    estadoATexto(s.getEstado())
            );
        } else {
            this.sancionEncontrada = null;
        }
        cancelarMontoSancionView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));
    }

    private void cancelarMontoSancion() {
        if (sancionEncontrada == null) {
            cancelarMontoSancionView.mostrarMensaje(gestorIdiomas.get("mensajeError_PrimeroBuscarSancion"));
            return;
        }

        String montoAPagar = cancelarMontoSancionView.getTxtMontoAPagar().getText();

        ResultadoOperacion resultado = sancionesServicio.cancelarMontoSancion(sancionEncontrada.getCodigo(), montoAPagar);
        cancelarMontoSancionView.mostrarMensaje(gestorIdiomas.get(resultado.getMensaje()));

        if (resultado.fueExitoso()) {
            cancelarMontoSancionView.limpiarTextos();
            this.sancionEncontrada = null;
        }
    }

    private void listarSanciones() {
        ResultadoOperacion resultado = sancionesServicio.listarSanciones();

        ArrayList<Sancion> sanciones = (ArrayList<Sancion>) resultado.getDato();
        ArrayList<Object[]> filas = new ArrayList<>();

        for (Sancion s : sanciones) {
            filas.add(new Object[]{
                s.getCodigo(),
                s.getFechaDeSancion(),
                s.getDescripción(),
                s.getMonto(),
                estadoATexto(s.getEstado()),
                s.getPrestamo() != null ? s.getPrestamo().getCodigo() : ""
            });
        }

        listarSancionesView.cargarDatosTabla(filas);
    }

    public void eventoBuscarSancion() {
        buscarSancionView.getBtnBuscarSancion().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarSancion();
            }
        });
    }

    public void eventoBuscarSancionACancelar() {
        cancelarMontoSancionView.getBtnBuscarSancion().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarSancionACancelar();
            }
        });
    }

    public void eventoCancelarMontoSancion() {
        cancelarMontoSancionView.getBtnCancelarMonto().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelarMontoSancion();
            }
        });
    }

    public void eventoListarSanciones() {
        listarSancionesView.getBtnListarSanciones().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarSanciones();
            }
        });
    }

    public void regresarDeBuscarSancion() {
        buscarSancionView.getBtnRegresar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarSancionView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                buscarSancionView.setVisible(false);
            }
        });
    }

    public void regresarDeCancelarMontoSancion() {
        cancelarMontoSancionView.getBtnRegresar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelarMontoSancionView.limpiarTextos();
                limpiarDatosAuxiliares();
                regresarMenu.run();
                cancelarMontoSancionView.setVisible(false);
            }
        });
    }

    public void regresarDeListarSanciones() {
        listarSancionesView.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarSancionesView.limpiarTabla();
                regresarMenu.run();
                listarSancionesView.setVisible(false);
            }
        });
    }

    public void mostrarVentanaBuscarSancion() {
        this.buscarSancionView.setLocationRelativeTo(null);
        this.buscarSancionView.setVisible(true);
    }

    public void mostrarVentanaCancelarMontoSancion() {
        this.cancelarMontoSancionView.setLocationRelativeTo(null);
        this.cancelarMontoSancionView.setVisible(true);
    }

    public void mostrarVentanaListarSanciones() {
        this.listarSancionesView.setLocationRelativeTo(null);
        this.listarSancionesView.setVisible(true);
    }

    public void actualizarIdioma() {
        buscarSancionView.actualizarIdioma(gestorIdiomas);
        cancelarMontoSancionView.actualizarIdioma(gestorIdiomas);
        listarSancionesView.actualizarIdioma(gestorIdiomas);
    }
}
