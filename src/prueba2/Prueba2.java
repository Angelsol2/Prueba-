/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba2;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 *
 * @author ANGEL
 */
public class Prueba2 {
public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                crearYMostrarVentana();
            }
        });
    }

 private static void crearYMostrarVentana() {
        try {
            JFrame ventana = new JFrame("Spinner prueba");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
            ventana.setSize(400, 450);
            
            // 1. En lugar de coordenadas manuales, usamos una plomada para centrar
            ventana.setLayout(new java.awt.GridBagLayout());
            
            // 2. Encendemos la luz tenue (fondo oscuro) para que la piedra contraste
            ventana.getContentPane().setBackground(new Color(20, 20, 20));

            // 3. Traemos la escultura
            Spinnertumba spinnerGotico = new Spinnertumba(0);
            
            // 4. Le damos sus medidas exactas de exhibición (Ej: 200 de ancho x 300 de alto)
            spinnerGotico.setPreferredSize(new java.awt.Dimension(200, 300)); 

            ventana.add(spinnerGotico);
            ventana.setLocationRelativeTo(null); // Centra el cuarto en tu pantalla
            ventana.setVisible(true);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}