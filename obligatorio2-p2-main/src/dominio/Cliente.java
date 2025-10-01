/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.util.*;
import java.io.Serializable;

//import java.time.*;

/**
 *
 * @author feded
 */
public class Cliente implements Serializable {

  private String cedula;
  private String nombre;
  private String direccion;
  private String celular;
  private int anioAlta;
  private int cantidadVehiculos;
  private final HashMap<Integer, Contrato> mapaContratos;

  public Cliente(
    String nombre,
    String cedula,
    String direccion,
    String celular,
    int anioAlta
  ) {
    this.nombre = nombre;
    this.cedula = cedula;
    this.direccion = direccion;
    this.celular = celular;
    this.anioAlta = anioAlta;
    this.cantidadVehiculos = 0;
    this.mapaContratos = new HashMap<>();
  }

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

  public String getCelular() {
    return celular;
  }

  public void setCelular(String celular) {
    this.celular = celular;
  }

  public int getAnioAlta() {
    return anioAlta;
  }

  public void setAnioAlta(int anioAlta) {
    this.anioAlta = anioAlta;
  }

  public int getCantidadVehiculos() {
    return cantidadVehiculos;
  }

  public void setCantidadVehiculos(int cantidadVehiculos) {
    this.cantidadVehiculos = cantidadVehiculos;
  }

  public HashMap<Integer, Contrato> getMapaContratos() {
    return this.mapaContratos;
  }

  @Override
  public String toString() {
    return cedula + " - " + nombre;
  }

  public void agregarContrato(int id, Contrato contrato) {
    this.mapaContratos.put(id, contrato);
  }
}
