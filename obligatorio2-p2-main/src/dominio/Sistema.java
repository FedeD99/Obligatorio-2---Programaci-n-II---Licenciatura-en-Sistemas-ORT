/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.io.Serializable;
import java.util.*;

/**
 *
 * @author feded
 */
public class Sistema extends Observable implements Serializable {

  private HashMap<String, Cliente> mapaClientes;
  private HashMap<String, Empleado> mapaEmpleados;
  private HashMap<String, Vehiculo> mapaVehiculos;
  
  private int numeroContrato = 0;

  public Sistema() {
    mapaClientes = new HashMap<>();
    mapaEmpleados = new HashMap<>();
    mapaVehiculos = new HashMap<>();
  }

  public HashMap<String, Cliente> getMapaClientes() {
    return mapaClientes;
  }

  public void setMapaClientes(HashMap<String, Cliente> mapaClientes) {
    this.mapaClientes = mapaClientes;
  }

  public HashMap<String, Empleado> getMapaEmpleados() {
    return mapaEmpleados;
  }

  public void setMapaEmpleados(HashMap<String, Empleado> mapaEmpleados) {
    this.mapaEmpleados = mapaEmpleados;
  }

  public HashMap<String, Vehiculo> getMapaVehiculos() {
    return mapaVehiculos;
  }

  public int getNumeroContrato() {
    return numeroContrato;
  }

  public void aumentarNumeroContrato() {
    numeroContrato++;
  }
  
  public static Contrato[] todosLosContratos(
    HashMap<String, Cliente> clientes
  ) {
    List<Contrato> listaContratos = new ArrayList<>();
    if (!clientes.isEmpty()) {
      for (String clave : clientes.keySet()) {
        Cliente cli = clientes.get(clave);
        HashMap<Integer, Contrato> mapaContratos = cli.getMapaContratos();
        if (!mapaContratos.isEmpty()) {
          for (Integer id : mapaContratos.keySet()) {
            Contrato cont = mapaContratos.get(id);
            listaContratos.add(cont);
          }
        }
      }
    }
    Contrato[] arrayContratos = listaContratos.toArray(new Contrato[0]);
    return arrayContratos;
  }

  public static Estadia[] revisarEstadias(HashMap<String, Vehiculo> vehiculos) {
    List<Estadia> estadiasAdentro = new ArrayList<>();
    if (!vehiculos.isEmpty()) {
      for (String clave : vehiculos.keySet()) {
        Vehiculo v = vehiculos.get(clave);
        if (v.getAdentro()) {
          boolean encontrada = false;
          for (int i = 0; i < v.getEstadias().size() && !encontrada; i++) {
            Estadia e = v.getEstadias().get(i);
            if (e.getActiva()) {
              estadiasAdentro.add(e);
              encontrada = true;
            }
          }
        }
      }
    }
    Estadia[] estadias = estadiasAdentro.toArray(new Estadia[0]);
    return estadias;
  }

  public static Servicio[] armarArrayServicios(
    HashMap<String, Vehiculo> vehiculos
  ) {
    List<Servicio> listaServicios = new ArrayList<>();
    if (!vehiculos.isEmpty()) {
      for (String clave : vehiculos.keySet()) {
        Vehiculo v = vehiculos.get(clave);
        if (!v.getServicios().isEmpty()) {
          for (int i = 0; i < v.getServicios().size(); i++) {
            Servicio s = v.getServicios().get(i);
            listaServicios.add(s);
          }
        }
      }
    }
    Servicio[] arrayServicios = listaServicios.toArray(new Servicio[0]);
    return arrayServicios;
  }

  public void setMapaVehiculos(HashMap<String, Vehiculo> mapaVehiculos) {
    this.mapaVehiculos = mapaVehiculos;
  }

  public void agregarCliente(String cedula, Cliente cliente) {
    this.mapaClientes.put(cedula, cliente);
    setChanged();
    notifyObservers();
  }

  public void eliminarCliente(Cliente cliente) {
    this.mapaClientes.remove(cliente.getCedula());
    setChanged();
    notifyObservers();
  }

  public void agregarVehiculo(String matricula, Vehiculo vehiculo) {
    this.mapaVehiculos.put(matricula, vehiculo);
    setChanged();
    notifyObservers();
  }

  public void agregarEmpleado(String cedula, Empleado empleado) {
    this.mapaEmpleados.put(cedula, empleado);
    setChanged();
    notifyObservers();
  }

  public static boolean hayDatosParaReportes(Sistema sis) {
    boolean hayMovimientos = false;
    if (
      !sis.getMapaClientes().isEmpty() &&
      !sis.getMapaVehiculos().isEmpty() &&
      !sis.getMapaEmpleados().isEmpty()
    ) {
      for (Vehiculo v : sis.getMapaVehiculos().values()) {
        if (!v.getEstadias().isEmpty() || !v.getServicios().isEmpty()) {
          hayMovimientos = true;
          break;
        }
      }
    }
    return hayMovimientos;
  }

  public List<String> getServiciosMasUtilizados() {
    HashMap<String, Integer> mapaServicios = new HashMap<>();
    for (Vehiculo vehiculo : mapaVehiculos.values()) {
      for (Servicio servicio : vehiculo.getServicios()) {
        String tipoServicio = servicio.getTipoServicio().toString();
        mapaServicios.put(
          tipoServicio,
          mapaServicios.getOrDefault(tipoServicio, 0) + 1
        );
      }
    }
    int cantidadMaximaServicios = 0;
    for (int cantidad : mapaServicios.values()) {
      if (cantidad > cantidadMaximaServicios) cantidadMaximaServicios =
        cantidad;
    }
    List<String> listaServiciosMasUtilizados = new ArrayList<>();
    for (String tipoServicio : mapaServicios.keySet()) {
      if (
        mapaServicios.get(tipoServicio) == cantidadMaximaServicios &&
        cantidadMaximaServicios > 0
      ) {
        listaServiciosMasUtilizados.add(
          tipoServicio + " (" + cantidadMaximaServicios + ")"
        );
      }
    }
    if (listaServiciosMasUtilizados.isEmpty()) listaServiciosMasUtilizados.add(
      "-"
    );
    return listaServiciosMasUtilizados;
  }

  public List<String> getEmpleadosConMenosMovimientos() {
    HashMap<String, Integer> mapaEmpleadosMovimientos = new HashMap<>();
    for (Vehiculo vehiculo : mapaVehiculos.values()) {
      for (Estadia estadia : vehiculo.getEstadias()) {
        String empleadoIngreso = estadia.getEmpIngreso() != null
          ? estadia.getEmpIngreso().toString()
          : "-";
        mapaEmpleadosMovimientos.put(
          empleadoIngreso,
          mapaEmpleadosMovimientos.getOrDefault(empleadoIngreso, 0) + 1
        );
        if (!estadia.getActiva() && estadia.getEmpSalida() != null) {
          String empleadoSalida = estadia.getEmpSalida().toString();
          mapaEmpleadosMovimientos.put(
            empleadoSalida,
            mapaEmpleadosMovimientos.getOrDefault(empleadoSalida, 0) + 1
          );
        }
      }
      for (Servicio servicio : vehiculo.getServicios()) {
        String empleadoServicio = servicio.getEmpleado() != null
          ? servicio.getEmpleado().toString()
          : "-";
        mapaEmpleadosMovimientos.put(
          empleadoServicio,
          mapaEmpleadosMovimientos.getOrDefault(empleadoServicio, 0) + 1
        );
      }
    }

    for (Empleado empleado : mapaEmpleados.values()) {
      String nombreEmpleado = empleado.toString();
      if (!mapaEmpleadosMovimientos.containsKey(nombreEmpleado)) {
        mapaEmpleadosMovimientos.put(nombreEmpleado, 0);
      }
    }

    int cantidadMinimaMovimientos = Integer.MAX_VALUE;
    for (int cantidad : mapaEmpleadosMovimientos.values()) {
      if (cantidad < cantidadMinimaMovimientos) cantidadMinimaMovimientos =
        cantidad;
    }
    List<String> listaEmpleadosMenosMovimientos = new ArrayList<>();
    for (String empleado : mapaEmpleadosMovimientos.keySet()) {
      if (
        mapaEmpleadosMovimientos.get(empleado) == cantidadMinimaMovimientos &&
        cantidadMinimaMovimientos < Integer.MAX_VALUE
      ) {
        listaEmpleadosMenosMovimientos.add(
          empleado + " (" + cantidadMinimaMovimientos + ")"
        );
      }
    }
    if (
      listaEmpleadosMenosMovimientos.isEmpty()
    ) listaEmpleadosMenosMovimientos.add("-");
    return listaEmpleadosMenosMovimientos;
  }

  public List<String> getClientesConMasContratos() {
    HashMap<String, Integer> mapaClientesContratos = new HashMap<>();
    for (Cliente cliente : mapaClientes.values()) {
      String nombreCliente = cliente.toString();
      int cantidadContratos = cliente.getMapaContratos().size();
      mapaClientesContratos.put(nombreCliente, cantidadContratos);
    }
    int cantidadMaximaContratos = 0;
    for (int cantidad : mapaClientesContratos.values()) {
      if (cantidad > cantidadMaximaContratos) cantidadMaximaContratos =
        cantidad;
    }
    List<String> listaClientesMasContratos = new ArrayList<>();
    for (String cliente : mapaClientesContratos.keySet()) {
      if (
        mapaClientesContratos.get(cliente) == cantidadMaximaContratos &&
        cantidadMaximaContratos > 0
      ) {
        listaClientesMasContratos.add(
          cliente + " (" + cantidadMaximaContratos + ")"
        );
      }
    }
    if (listaClientesMasContratos.isEmpty()) listaClientesMasContratos.add("-");
    return listaClientesMasContratos;
  }

  public Estadia getEstadiaMasLarga() {
    Estadia estadiaMasLarga = null;
    long maxDuracion = -1;
    for (Vehiculo vehiculo : mapaVehiculos.values()) {
      for (Estadia estadia : vehiculo.getEstadias()) {
        if (
          !estadia.getActiva() &&
          estadia.getFechaHoraIngreso() != null &&
          estadia.getFechaHoraSalida() != null
        ) {
          long duracion = java.time.Duration.between(
            estadia.getFechaHoraIngreso(),
            estadia.getFechaHoraSalida()
          ).toMillis();
          if (duracion > maxDuracion) {
            maxDuracion = duracion;
            estadiaMasLarga = estadia;
          }
        }
      }
    }
    return estadiaMasLarga;
  }

  public String getResumenEstadiaMasLarga() {
    Estadia e = getEstadiaMasLarga();
    if (e == null) return "-";
    StringBuilder sb = new StringBuilder();
    sb
      .append("Vehículo: ")
      .append(e.getVehiculo() != null ? e.getVehiculo().toString() : "-")
      .append("\n");
    long duracion = java.time.Duration.between(
      e.getFechaHoraIngreso(),
      e.getFechaHoraSalida()
    ).toMillis();
    long dias = duracion / (1000 * 60 * 60 * 24);
    long horas = (duracion / (1000 * 60 * 60)) % 24;
    long minutos = (duracion / (1000 * 60)) % 60;
    sb.append("Duración: ");
    if (dias > 0) sb.append(dias).append("d ");
    sb.append(horas).append("h ").append(minutos).append("m");
    return sb.toString();
  }

  public boolean hayVehiculosFuera() {
    boolean hayAfuera = false;

    for (String clave : this.mapaVehiculos.keySet()) {
      if (!hayAfuera) {
        Vehiculo v = this.mapaVehiculos.get(clave);
        if (!v.getAdentro()) {
          hayAfuera = true;
        }
      }
    }

    return hayAfuera;
  }

  public static void grabarDatos(Sistema sis) {
    try {
      java.io.FileOutputStream fos = new java.io.FileOutputStream("DATOS.ser");
      java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(fos);
      oos.writeObject(sis);
      oos.close();
      fos.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public static Sistema recuperarDatos() {
    Sistema sis = null;
    try {
      java.io.FileInputStream fis = new java.io.FileInputStream("DATOS.ser");
      java.io.ObjectInputStream ois = new java.io.ObjectInputStream(fis);
      sis = (Sistema) ois.readObject();
      ois.close();
      fis.close();
    } catch (java.io.FileNotFoundException e) {
      sis = new Sistema();
    } catch (Exception e) {
      e.printStackTrace();
      sis = new Sistema();
    }
    return sis;
  }

  public List<MovimientoVehiculo> getMovimientosFecha(
    java.time.LocalDate fecha
  ) {
    List<MovimientoVehiculo> movimientos = new ArrayList<>();
    for (Vehiculo vehiculo : mapaVehiculos.values()) {
      for (MovimientoVehiculo mov : vehiculo.getMovimientosUnificados()) {
        if (
          mov.getFechaHora() != null &&
          mov.getFechaHora().toLocalDate().equals(fecha)
        ) {
          movimientos.add(mov);
        }
      }
    }
    movimientos.sort(Comparator.comparing(MovimientoVehiculo::getFechaHora));
    return movimientos;
  }
}
