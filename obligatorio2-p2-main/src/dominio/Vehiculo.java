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
public class Vehiculo extends Observable implements Serializable {

  private String matricula;
  private String marca;
  private String modelo;
  private String estado;
  private boolean adentro;
  private boolean tieneContrato;
  private final List<Estadia> estadias;
  private final List<Servicio> servicios;

  public Vehiculo(
    String matricula,
    String marca,
    String modelo,
    String estado
  ) {
    this.matricula = matricula;
    this.marca = marca;
    this.modelo = modelo;
    this.estado = estado;
    this.adentro = false;
    this.tieneContrato = false;
    this.estadias = new ArrayList<>();
    this.servicios = new ArrayList<>();
  }

  public String getMatricula() {
    return matricula;
  }

  public void setMatricula(String matricula) {
    this.matricula = matricula;
  }

  public String getMarca() {
    return marca;
  }

  public void setMarca(String marca) {
    this.marca = marca;
  }

  public String getModelo() {
    return modelo;
  }

  public void setModelo(String modelo) {
    this.modelo = modelo;
  }

  public String getEstado() {
    return estado;
  }

  public void setEstado(String estado) {
    this.estado = estado;
  }

  public boolean getAdentro() {
    return adentro;
  }

  public void setAdentro(boolean adentro) {
    this.adentro = adentro;
  }

  public boolean getTieneContrato() {
    return tieneContrato;
  }

  public void setTieneContrato(boolean tieneContrato) {
    this.tieneContrato = tieneContrato;
  }

  public List<Estadia> getEstadias() {
    return estadias;
  }

  public void agregarEstadia(Estadia estadia) {
    estadias.add(estadia);
    setChanged();
    notifyObservers();
  }

  public List<Servicio> getServicios() {
    return servicios;
  }

  public void agregarServicio(Servicio servicio) {
    servicios.add(servicio);
    setChanged();
    notifyObservers();
  }

  @Override
  public String toString() {
    String pal = "Con";
    if (!tieneContrato) {
      pal = "Sin";
    }
    return (
      matricula + " - " + marca + " - " + modelo + " - " + pal + " contrato"
    );
  }

  public List<MovimientoVehiculo> getMovimientosUnificados() {
    List<MovimientoVehiculo> movimientos = new ArrayList<>();
    for (Estadia estadia : estadias) {
      movimientos.add(
        new MovimientoVehiculo(
          MovimientoVehiculo.Tipo.ENTRADA,
          estadia.getFechaHoraIngreso(),
          "Entrada: " +
          (estadia.getNotaIngreso() != null ? estadia.getNotaIngreso() : ""),
          estadia.getEmpIngreso(),
          null,
          this
        )
      );
      if (estadia.getFechaHoraSalida() != null) {
        movimientos.add(
          new MovimientoVehiculo(
            MovimientoVehiculo.Tipo.SALIDA,
            estadia.getFechaHoraSalida(),
            "Salida: " +
            (estadia.getComentarioSalida() != null
                ? estadia.getComentarioSalida()
                : ""),
            estadia.getEmpSalida(),
            null,
            this
          )
        );
      }
    }
    for (Servicio servicio : servicios) {
      movimientos.add(
        new MovimientoVehiculo(
          MovimientoVehiculo.Tipo.SERVICIO,
          servicio.getFechaHora(),
          "Servicio: " + servicio.getTipoServicio(),
          servicio.getEmpleado(),
          servicio.getCosto(),
          this
        )
      );
    }
    return movimientos;
  }
}
