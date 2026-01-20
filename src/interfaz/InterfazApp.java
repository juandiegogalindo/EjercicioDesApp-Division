/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interfaz;

import controlador.Controlador;
import javax.swing.JFrame;

/**
 *
 * @author jdgal
 */
public class InterfazApp extends JFrame {

    private PanelDatos pnlDatos;
    private PanelDatos2 pnlDatos2;
    private PanelDatos3 pnlDatos3;
    private Controlador ctrl = new Controlador();

    public InterfazApp() {
        this.ctrl = ctrl;
        getContentPane().setLayout(null);

        pnlDatos = new PanelDatos(ctrl);
        pnlDatos.setBounds(30, 18, 520, 60); // Panel INterno 300
        getContentPane().add(pnlDatos);
        
        pnlDatos2 = new PanelDatos2(ctrl);
        pnlDatos2.setBounds(30, 98, 520, 60);
        getContentPane().add(pnlDatos2);
        
        pnlDatos3 = new PanelDatos3(ctrl, pnlDatos, pnlDatos2);
        pnlDatos3.setBounds(30, 178, 520, 60);
        getContentPane().add(pnlDatos3);
        

        this.setTitle("División.");
        this.setSize(600, 350);
        this.setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        InterfazApp frmMain = new InterfazApp();
        frmMain.setVisible(true);
    }

}
