/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.util.Locale;
import java.util.ResourceBundle;

/**
 *
 * @author User
 */
public class GestorIdioma {
    
    private ResourceBundle bundle;

    public GestorIdioma() {
        cambiarIdioma("es");
    }

    public void cambiarIdioma(String idioma) {
        bundle = ResourceBundle.getBundle("mensajes", new Locale(idioma));
    }

    public String get(String codigo) {
        return bundle.getString(codigo);
    }
}
