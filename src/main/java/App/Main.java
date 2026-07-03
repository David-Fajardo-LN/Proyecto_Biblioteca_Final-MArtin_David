/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package App;

import Controladores.ControladorPrincipal;

/**
 *
 * @author User
 */
public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            ControladorPrincipal controladorPrincipal = new ControladorPrincipal();
            controladorPrincipal.mostrarVentanaPrincipal();
        });
    }
}
