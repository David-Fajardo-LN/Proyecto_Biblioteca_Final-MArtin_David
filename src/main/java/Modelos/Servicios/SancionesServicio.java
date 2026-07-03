/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import DAO.SancionDao;
import Logica.ResultadoOperacion;
import Logica.Sancion;

/**
 *
 * @author User
 */
public class SancionesServicio {
    private SancionDao sancionDao;

    public SancionesServicio(SancionDao sancionDao) {
        this.sancionDao = sancionDao;
    }
    
    public ResultadoOperacion buscarSancion(String codigo){
        if(codigo.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CodigoVacio", null);
        
        Sancion sancion = sancionDao.buscar(codigo);
        if(sancion == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Sancion", null);
            
        return new ResultadoOperacion(true, "mensajeSancion_Encontrado", sancion);
    }
    
    public ResultadoOperacion cancelarMontoSancion(String codigoSancion, String montoAPagar){
        if(codigoSancion.isBlank())
            return new ResultadoOperacion(false, "mensajeError_CodigoVacio", null);
        if(montoAPagar.isBlank())
            return new ResultadoOperacion(false, "mensajeError_MontoAPagarVacio", null);
        
        Sancion sancion = sancionDao.buscar(codigoSancion);
        if(sancion == null)
            return new ResultadoOperacion(false, "mensajeNoExiste_Sancion", null);
        
        double pago;
        try {
            pago = Double.parseDouble(montoAPagar);
        } catch(NumberFormatException e) {
            return new ResultadoOperacion(false, "mensajeError_NumberFormat", null);
        }
        
        if(pago >= sancion.getMonto()){
            sancion.setEstado(false);
            sancionDao.actualizar(sancion);
            return new ResultadoOperacion(true, "mensajeSancion_PagadaExitosamente", null);
        } else {
            return new ResultadoOperacion(false, "mensajeError_PagoInsuficiente", null);
        }
    }
    
    public ResultadoOperacion listarSanciones(){
        return new ResultadoOperacion(true, "", sancionDao.obtenerLista());
    }
}
