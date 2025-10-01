/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.io.Serializable;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 *
 * @author feded
 */
public class Estadia extends Observable implements Serializable {

  private Empleado empIngreso;
  private LocalDateTime fechaHoraIngreso;
  private String notaIngreso;
  private Empleado empSalida;
  private LocalDateTime fechaHoraSalida;
  private String comentarioSalida;
  private Vehiculo vehiculo;
  private boolean activa;

  public Estadia(
    String notaIngreso,
    Empleado empIngreso,
    boolean tieneContrato,
    LocalDateTime fechaHoraIngreso,
    Vehiculo vehiculo
  ) {
    this.notaIngreso = notaIngreso;
    this.empIngreso = empIngreso;
    this.fechaHoraIngreso = fechaHoraIngreso;
    this.vehiculo = vehiculo;
    this.activa = true;
  }

  public Empleado getEmpIngreso() {
    return empIngreso;
  }

  public void setEmpIngreso(Empleado empIngreso) {
    this.empIngreso = empIngreso;
  }

  public LocalDateTime getFechaHoraIngreso() {
    return fechaHoraIngreso;
  }

  public void setFechaHoraIngreso(
    int anio,
    int mes,
    int dia,
    int hora,
    int minutos
  ) {
    this.fechaHoraIngreso = LocalDateTime.of(anio, mes, dia, hora, minutos);
  }

  public String getNotaIngreso() {
    return notaIngreso;
  }

  public void setNotaIngreso(String notaIngreso) {
    this.notaIngreso = notaIngreso;
  }

  public Empleado getEmpSalida() {
    return empSalida;
  }

  public void setEmpSalida(Empleado empSalida) {
    this.empSalida = empSalida;
  }

  public LocalDateTime getFechaHoraSalida() {
    return fechaHoraSalida;
  }

  public void setFechaHoraSalida(LocalDateTime fechaHoraSalida) {
    this.fechaHoraSalida = fechaHoraSalida;
  }

  public String getComentarioSalida() {
    return comentarioSalida;
  }

  public void setComentarioSalida(String comentarioSalida) {
    this.comentarioSalida = comentarioSalida;
  }

  public Vehiculo getVehiculo() {
    return vehiculo;
  }

  public void setVehiculo(Vehiculo vehiculo) {
    this.vehiculo = vehiculo;
  }

  public boolean getVehiculoTieneContrato() {
    return vehiculo.getTieneContrato();
  }

  public boolean getActiva() {
    return activa;
  }

  public void setActiva(boolean activa) {
    this.activa = activa;
    setChanged();
    notifyObservers();
  }

  @Override
  public String toString() {
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    String fechaHoraEntrada = fechaHoraIngreso.format(formato);
    return (
      vehiculo.getMatricula() +
      " - " +
      vehiculo.getMarca() +
      " - " +
      fechaHoraEntrada
    );
  }

  public void cerrarEstadia(
    Empleado empleado,
    LocalDateTime fechaHoraSalida,
    String comentario
  ) {
    this.empSalida = empleado;
    this.fechaHoraSalida = fechaHoraSalida;
    this.comentarioSalida = comentario;
    this.activa = false;
    setChanged();
    notifyObservers();
  }
}
