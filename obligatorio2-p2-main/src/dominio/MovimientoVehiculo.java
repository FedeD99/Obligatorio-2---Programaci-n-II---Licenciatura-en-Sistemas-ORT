package dominio;

import java.io.Serializable;
import java.time.LocalDateTime;

public class MovimientoVehiculo implements Serializable {

  public enum Tipo {
    ENTRADA,
    SALIDA,
    SERVICIO,
  }

  private Tipo tipo;
  private LocalDateTime fechaHora;
  private String descripcion;
  private Empleado empleado;
  private Integer costo;
  private Vehiculo vehiculo;

  public MovimientoVehiculo(
    Tipo tipo,
    LocalDateTime fechaHora,
    String descripcion,
    Empleado empleado,
    Vehiculo vehiculo
  ) {
    this(tipo, fechaHora, descripcion, empleado, null, vehiculo);
  }

  public MovimientoVehiculo(
    Tipo tipo,
    LocalDateTime fechaHora,
    String descripcion,
    Empleado empleado,
    Integer costo,
    Vehiculo vehiculo
  ) {
    this.tipo = tipo;
    this.fechaHora = fechaHora;
    this.descripcion = descripcion;
    this.empleado = empleado;
    this.costo = costo;
    this.vehiculo = vehiculo;
  }

  public Tipo getTipo() {
    return tipo;
  }

  public LocalDateTime getFechaHora() {
    return fechaHora;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public Empleado getEmpleado() {
    return empleado;
  }

  public Integer getCosto() {
    return costo;
  }

  public Vehiculo getVehiculo() {
    return vehiculo;
  }

  public void setCosto(Integer costo) {
    this.costo = costo;
  }
}
