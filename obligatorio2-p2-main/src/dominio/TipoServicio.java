/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.io.Serializable;

/**
 *
 * @author feded
 */
public enum TipoServicio implements Serializable {
  LAVADO("Lavado"),
  CAMBIO_RUEDA("Cambio de rueda"),
  LIMPIEZA_TAPIZADO("Limpieza de tapizado"),
  CAMBIO_LUCES("Cambio de luces"),
  OTRO("Otro");

  private final String descripcion;

  private TipoServicio(String descripcion) {
    this.descripcion = descripcion;
  }

  @Override
  public String toString() {
    return descripcion;
  }
}
