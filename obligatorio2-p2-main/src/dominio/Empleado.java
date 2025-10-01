/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

//import java.util.*;
//import java.time.*;
import java.io.Serializable;

/**
 *
 * @author feded
 */
public class Empleado implements Serializable {

  private String nombre;
  private String cedula;
  private String direccion;
  private int numeroEmpleado;

  public Empleado(
    String nombre,
    String cedula,
    String direccion,
    int numeroEmpleado
  ) {
    this.nombre = nombre;
    this.cedula = cedula;
    this.direccion = direccion;
    this.numeroEmpleado = numeroEmpleado;
  }

  public Empleado() {}

  //Getters y Setters

  public String getCedula() {
    return cedula;
  }

  public void setCedula(String cedula) {
    this.cedula = cedula;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getDireccion() {
    return direccion;
  }

  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  public int getNumeroEmpleado() {
    return numeroEmpleado;
  }

  public void setNumeroEmpleado(int numeroEmpleado) {
    this.numeroEmpleado = numeroEmpleado;
  }

  @Override
  public String toString() {
    return cedula + " - " + nombre + " - " + numeroEmpleado;
  }
}
