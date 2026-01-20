/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import controlador.Controlador;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author jdgal
 */
public class PanelDatos extends JPanel {

    private Controlador ctrl;
    private int nuevoA, nuevoB;
    private JLabel labelVarA, labelVarB;
    private JTextField campo1, campo2;

    public PanelDatos(Controlador ctrl) {
        this.ctrl = ctrl;
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.yellow), BorderFactory.createTitledBorder("Operandos")));
        labelVarA = new JLabel("Dividiendo.");
        add(labelVarA);

        campo1 = new JTextField(10);
        campo1.setText(String.valueOf(ctrl.getProceso().getVarA())); 
        add(campo1);

        labelVarB = new JLabel("Divisor.");
        add(labelVarB);

        campo2 = new JTextField(10);
        campo2.setText(String.valueOf(ctrl.getProceso().getVarB()));
        add(campo2); 
    }

    public int getNuevoA() {
        return Integer.parseInt(campo1.getText());
    }

    public void setNuevoA(int nuevoA) {
        this.nuevoA = nuevoA;
    }

    public int getNuevoB() {
        return Integer.parseInt(campo2.getText());
    }

    public void setNuevoB(int nuevoB) {
        this.nuevoB = nuevoB;
    }
}