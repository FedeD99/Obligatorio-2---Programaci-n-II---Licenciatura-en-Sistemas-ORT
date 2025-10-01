/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.io.Serializable;
import java.util.*;

//import java.time.*;

/**
 *
 * @author feded
 */
public class Contrato implements Serializable {

  private int numeroContrato;
  private int valorMensual;
  private Vehiculo vehiculo;
  private Empleado empleado;
  private Cliente cliente;

  public Contrato(
    int valorMensual,
    Vehiculo vehiculo,
    Empleado empleado,
    Cliente cliente
  ) {
    this.valorMensual = valorMensual;
    this.vehiculo = vehiculo;
    this.empleado = empleado;
    this.cliente = cliente;
  }

  public int getNumeroContrato() {
    return numeroContrato;
  }

  public void setNumeroContrato(int numeroContrato) {
    this.numeroContrato = numeroContrato;
  }

  public int getValorMensual() {
    return valorMensual;
  }

  public void setValorMensual(int valorMensual) {
    this.valorMensual = valorMensual;
  }

  public Vehiculo getVehiculo() {
    return vehiculo;
  }

  public void setVehiculo(Vehiculo vehiculo) {
    this.vehiculo = vehiculo;
  }

  public Empleado getEmpleado() {
    return empleado;
  }

  public void setEmpleado(Empleado empleado) {
    this.empleado = empleado;
  }

  public Cliente getCliente() {
    return cliente;
  }

  public void setCliente(Cliente cliente) {
    this.cliente = cliente;
  }

  @Override
  public String toString() {
    return (
      numeroContrato +
      " - " +
      vehiculo.getMatricula() +
      " - " +
      vehiculo.getMarca()
    );
  }
}
