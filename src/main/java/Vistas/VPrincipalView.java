/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/MDIApplication.java to edit this template
 */
package Vistas;

import Logica.GestorIdioma;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

/**
 *
 * @author User
 */
public class VPrincipalView extends javax.swing.JFrame {

    /**
     * Creates new form VPrincipalView
     */
    public VPrincipalView() {
        initComponents();
    }

    public JMenuItem getAgregarAutorMenu() {
        return AgregarAutorMenu;
    }

    public JMenuItem getAgregarBibliotecarioMenu() {
        return AgregarBibliotecarioMenu;
    }

    public JMenuItem getAgregarLibroMenu() {
        return AgregarLibroMenu;
    }

    public JMenuItem getAgregarUsuarioMenu() {
        return AgregarUsuarioMenu;
    }

    public JMenuItem getBuscarAutorMenu() {
        return BuscarAutorMenu;
    }

    public JMenuItem getBuscarBibliotecarioMenu() {
        return BuscarBibliotecarioMenu;
    }

    public JMenuItem getBuscarLibroMenu() {
        return BuscarLibroMenu;
    }

    public JMenuItem getBuscarPrestamoMenu() {
        return BuscarPrestamoMenu;
    }

    public JMenuItem getBuscarSancionmenu() {
        return BuscarSancionmenu;
    }

    public JMenuItem getBuscarUsuarioMenu() {
        return BuscarUsuarioMenu;
    }

    public JMenuItem getCancelarMontoSancionMenu() {
        return CancelarMontoSancionMenu;
    }

    public JMenuItem getEliminarAutorMenu() {
        return EliminarAutorMenu;
    }

    public JMenuItem getEliminarBibliotecarioMenu() {
        return EliminarBibliotecarioMenu;
    }

    public JMenuItem getEliminarLibroMenu() {
        return EliminarLibroMenu;
    }

    public JMenuItem getEliminarPrestamoMenu() {
        return EliminarPrestamoMenu;
    }

    public JMenu getEliminarSancionMenu() {
        return EliminarSancionMenu;
    }

    public JMenuItem getEliminarUsuarioMenu() {
        return EliminarUsuarioMenu;
    }

    public JMenuItem getListarAutoresMenu() {
        return ListarAutoresMenu;
    }

    public JMenuItem getListarBibliotecariosMenu() {
        return ListarBibliotecariosMenu;
    }

    public JMenuItem getListarLibrosMenu() {
        return ListarLibrosMenu;
    }

    public JMenuItem getListarSancionesMenu() {
        return ListarSancionesMenu;
    }

    public JMenuItem getListarUsuarioMenu() {
        return ListarUsuarioMenu;
    }

    public JMenuItem getListarprestamosMenu() {
        return ListarprestamosMenu;
    }

    public JMenuItem getModificarAutorMenu() {
        return ModificarAutorMenu;
    }

    public JMenuItem getModificarBibliotecarioMenu() {
        return ModificarBibliotecarioMenu;
    }

    public JMenuItem getModificarLibroMenu() {
        return ModificarLibroMenu;
    }

    public JMenuItem getModificarPrestamoMenu() {
        return ModificarPrestamoMenu;
    }

    public JMenuItem getModificarUsuarioMenu() {
        return ModificarUsuarioMenu;
    }

    public JMenuItem getRegistrarPrestamoMenu() {
        return RegistrarPrestamoMenu;
    }

    public JButton getBtnBuscarLibro() {
        return btnBuscarLibro;
    }

    public JButton getBtnBuscarUsuario() {
        return btnBuscarUsuario;
    }

    public JButton getBtnRegistrarDevolucion() {
        return btnRegistrarDevolucion;
    }

    public JButton getBtnRegistrarPrestamo() {
        return btnRegistrarPrestamo;
    }

    public JMenuItem getItemMenuIdiomaEspanol() {
        return itemMenuIdiomaEspanol;
    }

    public JMenuItem getItemMenuIdiomaIngles() {
        return itemMenuIdiomaIngles;
    }

    public void actualizarIdioma(GestorIdioma gestorIdiomas){
        jLabel2.setText(gestorIdiomas.get("tituloVPrincipal"));
        btnBuscarUsuario.setText(gestorIdiomas.get("btnVPrincipal_BuscarUsuario"));
        btnRegistrarDevolucion.setText(gestorIdiomas.get("btnVPrincipal_RegistrarDevolucion"));
        btnRegistrarPrestamo.setText(gestorIdiomas.get("btnVPrincipal_RegistrarPrestamo"));
        btnBuscarLibro.setText(gestorIdiomas.get("btnVPrincipal_BuscarLibro"));

        fileMenu.setText(gestorIdiomas.get("tituloMenu_Usuarios"));
        AgregarUsuarioMenu.setText(gestorIdiomas.get("itemMenu_AgregarUsuario"));
        BuscarUsuarioMenu.setText(gestorIdiomas.get("itemMenu_BuscarUsuario"));
        ModificarUsuarioMenu.setText(gestorIdiomas.get("itemMenu_ModificarUsuario"));
        EliminarUsuarioMenu.setText(gestorIdiomas.get("itemMenu_EliminarUsuario"));
        ListarUsuarioMenu.setText(gestorIdiomas.get("itemMenu_ListarUsuarios"));

        editMenu.setText(gestorIdiomas.get("tituloMenu_Bibliotecarios"));
        AgregarBibliotecarioMenu.setText(gestorIdiomas.get("itemMenu_AgregarBibliotecario"));
        BuscarBibliotecarioMenu.setText(gestorIdiomas.get("itemMenu_BuscarBibliotecario"));
        ModificarBibliotecarioMenu.setText(gestorIdiomas.get("itemMenu_ModificarBibliotecario"));
        EliminarBibliotecarioMenu.setText(gestorIdiomas.get("itemMenu_EliminarBibliotecario"));
        ListarBibliotecariosMenu.setText(gestorIdiomas.get("itemMenu_ListarBibliotecarios"));

        helpMenu.setText(gestorIdiomas.get("tituloMenu_Autores"));
        AgregarAutorMenu.setText(gestorIdiomas.get("itemMenu_AgregarAutor"));
        BuscarAutorMenu.setText(gestorIdiomas.get("itemMenu_BuscarAutor"));
        ModificarAutorMenu.setText(gestorIdiomas.get("itemMenu_ModificarAutor"));
        EliminarAutorMenu.setText(gestorIdiomas.get("itemMenu_EliminarAutor"));
        ListarAutoresMenu.setText(gestorIdiomas.get("itemMenu_ListarAutores"));

        jMenu1.setText(gestorIdiomas.get("tituloMenu_Libros"));
        AgregarLibroMenu.setText(gestorIdiomas.get("itemMenu_AgregarLibro"));
        BuscarLibroMenu.setText(gestorIdiomas.get("itemMenu_BuscarLibro"));
        ModificarLibroMenu.setText(gestorIdiomas.get("itemMenu_ModificarLibro"));
        EliminarLibroMenu.setText(gestorIdiomas.get("itemMenu_EliminarLibro"));
        ListarLibrosMenu.setText(gestorIdiomas.get("itemMenu_ListarLibros"));

        jMenu2.setText(gestorIdiomas.get("tituloMenu_Prestamos"));
        RegistrarPrestamoMenu.setText(gestorIdiomas.get("itemMenu_AgregarPrestamo"));
        BuscarPrestamoMenu.setText(gestorIdiomas.get("itemMenu_BuscarPrestamo"));
        ModificarPrestamoMenu.setText(gestorIdiomas.get("itemMenu_ModificarPrestamo"));
        EliminarPrestamoMenu.setText(gestorIdiomas.get("itemMenu_EliminarPrestamo"));
        ListarprestamosMenu.setText(gestorIdiomas.get("itemMenu_ListarPrestamos"));

        EliminarSancionMenu.setText(gestorIdiomas.get("tituloMenu_Sanciones"));
        BuscarSancionmenu.setText(gestorIdiomas.get("itemMenu_BuscarSancion"));
        CancelarMontoSancionMenu.setText(gestorIdiomas.get("itemMenu_CancelarMontoSancion"));
        ListarSancionesMenu.setText(gestorIdiomas.get("itemMenu_ListarSanciones"));

        jMenu3.setText(gestorIdiomas.get("tituloMenu_Idioma"));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnBuscarUsuario = new javax.swing.JButton();
        btnRegistrarDevolucion = new javax.swing.JButton();
        btnRegistrarPrestamo = new javax.swing.JButton();
        btnBuscarLibro = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        fileMenu = new javax.swing.JMenu();
        AgregarUsuarioMenu = new javax.swing.JMenuItem();
        BuscarUsuarioMenu = new javax.swing.JMenuItem();
        ModificarUsuarioMenu = new javax.swing.JMenuItem();
        EliminarUsuarioMenu = new javax.swing.JMenuItem();
        ListarUsuarioMenu = new javax.swing.JMenuItem();
        editMenu = new javax.swing.JMenu();
        AgregarBibliotecarioMenu = new javax.swing.JMenuItem();
        BuscarBibliotecarioMenu = new javax.swing.JMenuItem();
        ModificarBibliotecarioMenu = new javax.swing.JMenuItem();
        EliminarBibliotecarioMenu = new javax.swing.JMenuItem();
        ListarBibliotecariosMenu = new javax.swing.JMenuItem();
        helpMenu = new javax.swing.JMenu();
        AgregarAutorMenu = new javax.swing.JMenuItem();
        BuscarAutorMenu = new javax.swing.JMenuItem();
        ModificarAutorMenu = new javax.swing.JMenuItem();
        EliminarAutorMenu = new javax.swing.JMenuItem();
        ListarAutoresMenu = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        AgregarLibroMenu = new javax.swing.JMenuItem();
        BuscarLibroMenu = new javax.swing.JMenuItem();
        ModificarLibroMenu = new javax.swing.JMenuItem();
        EliminarLibroMenu = new javax.swing.JMenuItem();
        ListarLibrosMenu = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        RegistrarPrestamoMenu = new javax.swing.JMenuItem();
        BuscarPrestamoMenu = new javax.swing.JMenuItem();
        ModificarPrestamoMenu = new javax.swing.JMenuItem();
        EliminarPrestamoMenu = new javax.swing.JMenuItem();
        ListarprestamosMenu = new javax.swing.JMenuItem();
        EliminarSancionMenu = new javax.swing.JMenu();
        BuscarSancionmenu = new javax.swing.JMenuItem();
        CancelarMontoSancionMenu = new javax.swing.JMenuItem();
        ListarSancionesMenu = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        itemMenuIdiomaEspanol = new javax.swing.JMenuItem();
        itemMenuIdiomaIngles = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 51, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("SISTEMA BIBLIOTECARIO");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, 600, 50));

        btnBuscarUsuario.setBackground(new java.awt.Color(204, 204, 204));
        btnBuscarUsuario.setText("BUSCAR USUARIO");
        jPanel1.add(btnBuscarUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 280, 340, 70));

        btnRegistrarDevolucion.setBackground(new java.awt.Color(204, 204, 204));
        btnRegistrarDevolucion.setText("REGISTRAR DEVOLUCIÓN");
        jPanel1.add(btnRegistrarDevolucion, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 330, 70));

        btnRegistrarPrestamo.setBackground(new java.awt.Color(204, 204, 204));
        btnRegistrarPrestamo.setText("REGISTRAR PRSTAMO");
        jPanel1.add(btnRegistrarPrestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 330, 70));

        btnBuscarLibro.setBackground(new java.awt.Color(204, 204, 204));
        btnBuscarLibro.setText("BUSCAR LIBRO");
        jPanel1.add(btnBuscarLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 180, 340, 70));

        menuBar.setBackground(new java.awt.Color(255, 255, 0));

        fileMenu.setMnemonic('f');
        fileMenu.setText("Usuarios");

        AgregarUsuarioMenu.setMnemonic('o');
        AgregarUsuarioMenu.setText("Agregar Usuario");
        fileMenu.add(AgregarUsuarioMenu);

        BuscarUsuarioMenu.setMnemonic('s');
        BuscarUsuarioMenu.setText("Buscar Usuario");
        fileMenu.add(BuscarUsuarioMenu);

        ModificarUsuarioMenu.setMnemonic('a');
        ModificarUsuarioMenu.setText("Modificar Usuario");
        fileMenu.add(ModificarUsuarioMenu);

        EliminarUsuarioMenu.setMnemonic('x');
        EliminarUsuarioMenu.setText("Eliminar Usuario");
        fileMenu.add(EliminarUsuarioMenu);

        ListarUsuarioMenu.setText("Listar Usuarios");
        fileMenu.add(ListarUsuarioMenu);

        menuBar.add(fileMenu);

        editMenu.setMnemonic('e');
        editMenu.setText("Bibliotecarios");

        AgregarBibliotecarioMenu.setMnemonic('t');
        AgregarBibliotecarioMenu.setText("Agregar Bibliotecario");
        editMenu.add(AgregarBibliotecarioMenu);

        BuscarBibliotecarioMenu.setMnemonic('y');
        BuscarBibliotecarioMenu.setText("Buscar Bibliotecario");
        editMenu.add(BuscarBibliotecarioMenu);

        ModificarBibliotecarioMenu.setText("Modificar Bibliotecario");
        editMenu.add(ModificarBibliotecarioMenu);

        EliminarBibliotecarioMenu.setText("Eliminar Bibliotecario");
        editMenu.add(EliminarBibliotecarioMenu);

        ListarBibliotecariosMenu.setText("Listar Bibliotecarios");
        ListarBibliotecariosMenu.addActionListener(this::ListarBibliotecariosMenuActionPerformed);
        editMenu.add(ListarBibliotecariosMenu);

        menuBar.add(editMenu);

        helpMenu.setMnemonic('h');
        helpMenu.setText("Autores");

        AgregarAutorMenu.setMnemonic('c');
        AgregarAutorMenu.setText("Agregar Autor");
        helpMenu.add(AgregarAutorMenu);

        BuscarAutorMenu.setMnemonic('a');
        BuscarAutorMenu.setText("Buscar Autor");
        helpMenu.add(BuscarAutorMenu);

        ModificarAutorMenu.setText("Modificar Autor");
        ModificarAutorMenu.addActionListener(this::ModificarAutorMenuActionPerformed);
        helpMenu.add(ModificarAutorMenu);

        EliminarAutorMenu.setText("Eliminar Autor");
        helpMenu.add(EliminarAutorMenu);

        ListarAutoresMenu.setText("Listar Autores");
        helpMenu.add(ListarAutoresMenu);

        menuBar.add(helpMenu);

        jMenu1.setText("Libros");

        AgregarLibroMenu.setText("Agregar Libro");
        jMenu1.add(AgregarLibroMenu);

        BuscarLibroMenu.setText("Buscar Libro");
        jMenu1.add(BuscarLibroMenu);

        ModificarLibroMenu.setText("Modificar Libro");
        jMenu1.add(ModificarLibroMenu);

        EliminarLibroMenu.setText("Eliminar Libro");
        jMenu1.add(EliminarLibroMenu);

        ListarLibrosMenu.setText("Listar Libros");
        jMenu1.add(ListarLibrosMenu);

        menuBar.add(jMenu1);

        jMenu2.setText("Prestamos");

        RegistrarPrestamoMenu.setText("Registrar Prestamo");
        RegistrarPrestamoMenu.addActionListener(this::RegistrarPrestamoMenuActionPerformed);
        jMenu2.add(RegistrarPrestamoMenu);

        BuscarPrestamoMenu.setText("Buscar Prestamo");
        jMenu2.add(BuscarPrestamoMenu);

        ModificarPrestamoMenu.setText("Modificar Prestamo");
        jMenu2.add(ModificarPrestamoMenu);

        EliminarPrestamoMenu.setText("Eliminar Prestamo");
        jMenu2.add(EliminarPrestamoMenu);

        ListarprestamosMenu.setText("Listar Prestamos");
        jMenu2.add(ListarprestamosMenu);

        menuBar.add(jMenu2);

        EliminarSancionMenu.setText("Sanciones");

        BuscarSancionmenu.setText("Buscar Sancion");
        EliminarSancionMenu.add(BuscarSancionmenu);

        CancelarMontoSancionMenu.setText("Cancelar Monto de Sancion");
        EliminarSancionMenu.add(CancelarMontoSancionMenu);

        ListarSancionesMenu.setText("Listar Sanciones");
        EliminarSancionMenu.add(ListarSancionesMenu);

        menuBar.add(EliminarSancionMenu);

        jMenu3.setText("Idioma");

        itemMenuIdiomaEspanol.setText("Español");
        jMenu3.add(itemMenuIdiomaEspanol);

        itemMenuIdiomaIngles.setText("Ingles");
        jMenu3.add(itemMenuIdiomaIngles);

        menuBar.add(jMenu3);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 729, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ModificarAutorMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModificarAutorMenuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ModificarAutorMenuActionPerformed

    private void RegistrarPrestamoMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegistrarPrestamoMenuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RegistrarPrestamoMenuActionPerformed

    private void ListarBibliotecariosMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ListarBibliotecariosMenuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ListarBibliotecariosMenuActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VPrincipalView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VPrincipalView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VPrincipalView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VPrincipalView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VPrincipalView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem AgregarAutorMenu;
    private javax.swing.JMenuItem AgregarBibliotecarioMenu;
    private javax.swing.JMenuItem AgregarLibroMenu;
    private javax.swing.JMenuItem AgregarUsuarioMenu;
    private javax.swing.JMenuItem BuscarAutorMenu;
    private javax.swing.JMenuItem BuscarBibliotecarioMenu;
    private javax.swing.JMenuItem BuscarLibroMenu;
    private javax.swing.JMenuItem BuscarPrestamoMenu;
    private javax.swing.JMenuItem BuscarSancionmenu;
    private javax.swing.JMenuItem BuscarUsuarioMenu;
    private javax.swing.JMenuItem CancelarMontoSancionMenu;
    private javax.swing.JMenuItem EliminarAutorMenu;
    private javax.swing.JMenuItem EliminarBibliotecarioMenu;
    private javax.swing.JMenuItem EliminarLibroMenu;
    private javax.swing.JMenuItem EliminarPrestamoMenu;
    private javax.swing.JMenu EliminarSancionMenu;
    private javax.swing.JMenuItem EliminarUsuarioMenu;
    private javax.swing.JMenuItem ListarAutoresMenu;
    private javax.swing.JMenuItem ListarBibliotecariosMenu;
    private javax.swing.JMenuItem ListarLibrosMenu;
    private javax.swing.JMenuItem ListarSancionesMenu;
    private javax.swing.JMenuItem ListarUsuarioMenu;
    private javax.swing.JMenuItem ListarprestamosMenu;
    private javax.swing.JMenuItem ModificarAutorMenu;
    private javax.swing.JMenuItem ModificarBibliotecarioMenu;
    private javax.swing.JMenuItem ModificarLibroMenu;
    private javax.swing.JMenuItem ModificarPrestamoMenu;
    private javax.swing.JMenuItem ModificarUsuarioMenu;
    private javax.swing.JMenuItem RegistrarPrestamoMenu;
    private javax.swing.JButton btnBuscarLibro;
    private javax.swing.JButton btnBuscarUsuario;
    private javax.swing.JButton btnRegistrarDevolucion;
    private javax.swing.JButton btnRegistrarPrestamo;
    private javax.swing.JMenu editMenu;
    private javax.swing.JMenu fileMenu;
    private javax.swing.JMenu helpMenu;
    private javax.swing.JMenuItem itemMenuIdiomaEspanol;
    private javax.swing.JMenuItem itemMenuIdiomaIngles;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JMenuBar menuBar;
    // End of variables declaration//GEN-END:variables

}
