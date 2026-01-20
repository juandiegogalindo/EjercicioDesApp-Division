/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import controlador.Controlador;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author jdgal
 */
public class PanelDatos3 extends JPanel {

    private Controlador ctrl;
    private JTextField campo1;
    private PanelDatos pnlDatos;
    private PanelDatos2 pnlDatos2;
    private int dividiendo, divisor, resultado;

    public PanelDatos3(Controlador ctrl, PanelDatos pnlDatos, PanelDatos2 pnlDatos2) {
        this.ctrl = ctrl;
        this.pnlDatos = pnlDatos;
        this.pnlDatos2 = pnlDatos2;

        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.red), BorderFactory.createTitledBorder("Resultado")));

        campo1 = new JTextField(20);
        campo1.setEditable(false);
        campo1.setText("0");
        add(campo1);

        ejecucionBoton();
    }

    private void ejecucionBoton() {

        JButton boton = new JButton("Ejecutar");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int dividiendo = pnlDatos.getNuevoA();
                int divisor = pnlDatos.getNuevoB();
                
                if (divisor == 0) {
                    campo1.setText("Error: División por 0");
                    return;
                }   
                if (pnlDatos2.getSeleccion() == 1) {
                    resultado = dividiendo / divisor;
                    campo1.setText(String.valueOf(resultado));
                } else if (pnlDatos2.getSeleccion() == 2) {
                    resultado = dividiendo % divisor;
                    campo1.setText(String.valueOf(resultado));
                } else if (pnlDatos2.getSeleccion() == 3) {
                    double resultadoDecimal = (double) dividiendo / divisor;
                    campo1.setText(String.valueOf(resultadoDecimal));
                }
            }
        });
        add(boton);
    }
}
