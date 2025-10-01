/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

//import java.util.*;
import java.io.Serializable;
import java.time.*;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author feded
 */
public class Servicio implements Serializable {

  private Enum tipoServicio;
  private LocalDateTime fechaHora;
  private Empleado empleado;
  private Vehiculo vehiculo;
  private int costo;

  public Servicio(
    Enum tipoServicio,
    LocalDateTime fechaHora,
    Empleado empleado,
    Vehiculo vehiculo,
    int costo
  ) {
    this.tipoServicio = tipoServicio;
    this.fechaHora = fechaHora;
    this.empleado = empleado;
    this.vehiculo = vehiculo;
    this.costo = costo;
  }

  public Enum getTipoServicio() {
    return tipoServicio;
  }

  public void setTipoServicio(Enum tipoServicio) {
    this.tipoServicio = tipoServicio;
  }

  public LocalDateTime getFechaHora() {
    return fechaHora;
  }

  public void setFechaHora(LocalDateTime fechaHora) {
    this.fechaHora = fechaHora;
  }

  public Empleado getEmpleado() {
    return empleado;
  }

  public void setEmpleado(Empleado empleado) {
    this.empleado = empleado;
  }

  public Vehiculo getVehiculo() {
    return vehiculo;
  }

  public void setVehiculo(Vehiculo vehiculo) {
    this.vehiculo = vehiculo;
  }

  public int getCosto() {
    return costo;
  }

  public void setCosto(int costo) {
    this.costo = costo;
  }

  @Override
  public String toString() {
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    String fechaHoraServicio = fechaHora.format(formato);
    return (
      tipoServicio +
      " - " +
      fechaHoraServicio +
      " - " +
      vehiculo.getMatricula() +
      " - " +
      vehiculo.getMarca()
    );
  }
}
