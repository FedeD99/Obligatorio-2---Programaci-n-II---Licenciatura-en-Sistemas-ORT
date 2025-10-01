/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import java.io.*;
import java.util.*;

/**
 *
 * @author feded
 */
public class ArchivoGrabacion {

  private Formatter out;
  public boolean sePudo = false;

  public ArchivoGrabacion(String unNombre) {
    try {
      out = new Formatter(unNombre);
      sePudo = true;
    } catch (FileNotFoundException e) {
      System.out.println("No se puede crear el archivo");
    }
  }

  public ArchivoGrabacion(String unNombre, boolean extender) {
    try {
      FileWriter f = new FileWriter(unNombre, extender);
      out = new Formatter(f);
      sePudo = true;
    } catch (IOException e) {
      System.out.println("No se puede crear el archivo");
    }
  }

  public void grabarLinea(String linea) {
    out.format("%s%n", linea);
  }

  public void cerrar() {
    out.close();
  }

  public ArchivoGrabacion() {
    setTitle("Archivo de Grabación");
    initComponents();
  }

  private void setTitle(String string) {
    //To change body of generated methods, choose Tools | Templates.
  }

  private void initComponents() {
    //To change body of generated methods, choose Tools | Templates.
  }
}
