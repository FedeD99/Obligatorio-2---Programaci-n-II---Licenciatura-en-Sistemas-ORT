/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package obligatorio2_p2;

import javax.swing.*;
import interfaz.*;
import dominio.*;

/**
 *
 * @author feded
 */
public class Obligatorio2_p2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Uso de ChatGPT para configurar el estilo Windows automáticamente al iniciar la aplicación con un try catch
        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
        
        Sistema sistema = new Sistema();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuPrincipal(sistema).setVisible(true);
            }
        });
    }
    
}
