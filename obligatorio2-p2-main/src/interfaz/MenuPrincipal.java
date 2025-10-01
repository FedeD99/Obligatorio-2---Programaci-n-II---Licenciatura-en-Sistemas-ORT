/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package interfaz;

import dominio.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.*;
import java.util.*;
import javax.swing.*;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

/**
 *
 * @author feded
 */
public class MenuPrincipal extends javax.swing.JFrame implements Observer {

  private static final java.util.logging.Logger logger =
    java.util.logging.Logger.getLogger(MenuPrincipal.class.getName());
  private boolean modoOscuro = false;

  /**
   * Creates new form MenuParking
   * @param sis
   */
  public MenuPrincipal(Sistema sis) {
    sistema = sis;
    sistema.addObserver(this);
    setTitle(
      "Obligatorio Programación 2 - Autores: Federico Derquin (230929) y Maia Chamorro (255588)"
    );
    initComponents();

    verificarSistemaContrato(
      sistema.getMapaClientes(),
      sistema.getMapaVehiculos(),
      sistema.getMapaEmpleados()
    );
    verificarSistemaEntrada(
      sistema.getMapaVehiculos(),
      sistema.getMapaEmpleados()
    );
    verificarSistemaSalida(
      sistema.getMapaVehiculos(),
      sistema.getMapaEmpleados()
    );
    verificarSistemaServicio(
      sistema.getMapaVehiculos(),
      sistema.getMapaEmpleados()
    );

    btnAgrCliente.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          MenuCliente ventana = new MenuCliente(sistema, "modo1");
          ventana.setVisible(true);
        }
      }
    );

    btnListarClientes.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (!sistema.getMapaClientes().isEmpty()) {
            MenuCliente ventana = new MenuCliente(sistema, "modo2");
            ventana.setVisible(true);
          } else {
            JOptionPane.showMessageDialog(
              null,
              "No hay clientes en el sistema.",
              "Error",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnElimCliente.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (!sistema.getMapaClientes().isEmpty()) {
            MenuCliente ventana = new MenuCliente(sistema, "modo3");
            ventana.setVisible(true);
          } else {
            JOptionPane.showMessageDialog(
              null,
              "No hay clientes en el sistema.",
              "Error",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnAgrVehiculo.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          MenuVehiculo ventana = new MenuVehiculo(sistema, "modo1");
          ventana.setVisible(true);
        }
      }
    );

    btnListarVehiculos.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (!sistema.getMapaVehiculos().isEmpty()) {
            MenuVehiculo ventana = new MenuVehiculo(sistema, "modo2");
            ventana.setVisible(true);
          } else {
            JOptionPane.showMessageDialog(
              null,
              "No hay vehiculos en el sistema.",
              "Error",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnAgrEmp.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          MenuEmpleado ventana = new MenuEmpleado(sistema, "modo1");
          ventana.setVisible(true);
        }
      }
    );

    btnListarEmp.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (!sistema.getMapaEmpleados().isEmpty()) {
            MenuEmpleado ventana = new MenuEmpleado(sistema, "modo2");
            ventana.setVisible(true);
          } else {
            JOptionPane.showMessageDialog(
              null,
              "No hay empleados en el sistema.",
              "Error",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnAgrContrato.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (
            jListaClientes.getSelectedValue() != null &&
            jListaVehiculos.getSelectedValue() != null &&
            jListaEmpleados.getSelectedValue() != null
          ) {
            Cliente cliente = jListaClientes.getSelectedValue();
            Vehiculo vehiculo = jListaVehiculos.getSelectedValue();
            Empleado empleado = jListaEmpleados.getSelectedValue();
            AgregarContrato ventana = new AgregarContrato(
              sistema,
              cliente,
              vehiculo,
              empleado
            );
            ventana.setVisible(true);
          }
        }
      }
    );

    btnListarContratos.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (Sistema.todosLosContratos(sistema.getMapaClientes()).length != 0) {
            ListaContratos ventana = new ListaContratos(sistema);
            ventana.setVisible(true);
          } else {
            JOptionPane.showMessageDialog(
              null,
              "No hay clientes con contratos en el sistema.",
              "Error",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnAgrEntrada.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          String diaT = fldDiaEnt.getText();
          String mesT = fldMesEnt.getText();
          String anioT = fldAnioEnt.getText();
          String horaT = fldHoraEnt.getText();
          String minT = fldMinEnt.getText();
          String notas = fldNotasEnt.getText();
          if (
            jListaVehiculosEnt.getSelectedValue() != null &&
            jListaEmpleadosEnt.getSelectedValue() != null &&
            Interfaz.validarNumero(diaT) &&
            Interfaz.validarNumero(mesT) &&
            Interfaz.validarNumero(anioT) &&
            Interfaz.validarNumero(horaT) &&
            Interfaz.validarNumero(minT)
          ) {
            int anio = Integer.parseInt(anioT);
            int mes = Integer.parseInt(mesT);
            int dia = Integer.parseInt(diaT);
            int hora = Integer.parseInt(horaT);
            int min = Integer.parseInt(minT);
            LocalDateTime fechaHoraIngreso = LocalDateTime.of(
              anio,
              mes,
              dia,
              hora,
              min
            );
            Vehiculo vehiculo = jListaVehiculosEnt.getSelectedValue();
            Empleado empIngreso = jListaEmpleadosEnt.getSelectedValue();
            vehiculo.addObserver(MenuPrincipal.this);
            Estadia entrada = new Estadia(
              notas,
              empIngreso,
              vehiculo.getTieneContrato(),
              fechaHoraIngreso,
              vehiculo
            );
            vehiculo.setAdentro(true);
            vehiculo.agregarEstadia(entrada);
            fldDiaEnt.setText("");
            fldMesEnt.setText("");
            fldAnioEnt.setText("");
            fldHoraEnt.setText("");
            fldMinEnt.setText("");
            fldNotasEnt.setText("");
            JOptionPane.showMessageDialog(
              null,
              "La Entrada fue agregada correctamente al sistema.",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );
          } else {
            JOptionPane.showMessageDialog(
              null,
              "Ese cliente ya existe en el sistema.",
              "Cliente duplicado",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnAgrSalida.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          String diaT = fldDiaSal.getText();
          String mesT = fldMesSal.getText();
          String anioT = fldAnioSal.getText();
          String horaT = fldHoraSal.getText();
          String minT = fldMinSal.getText();
          String coment = fldComentario.getText();
          if (
            jListaEntradasSal.getSelectedValue() != null &&
            jListaEmpleadosSal.getSelectedValue() != null &&
            Interfaz.validarNumero(diaT) &&
            Interfaz.validarNumero(mesT) &&
            Interfaz.validarNumero(anioT) &&
            Interfaz.validarNumero(horaT) &&
            Interfaz.validarNumero(minT)
          ) {
            int anio = Integer.parseInt(anioT);
            int mes = Integer.parseInt(mesT);
            int dia = Integer.parseInt(diaT);
            int hora = Integer.parseInt(horaT);
            int min = Integer.parseInt(minT);
            LocalDateTime fechaHoraSalida = LocalDateTime.of(
              anio,
              mes,
              dia,
              hora,
              min
            );
            Estadia estadia = jListaEntradasSal.getSelectedValue();
            if (fechaHoraSalida.isAfter(estadia.getFechaHoraIngreso())) {
              estadia.getVehiculo().addObserver(MenuPrincipal.this);
              estadia.addObserver(MenuPrincipal.this);
              Empleado empSalida = jListaEmpleadosSal.getSelectedValue();
              estadia.cerrarEstadia(empSalida, fechaHoraSalida, coment);
              estadia.getVehiculo().setAdentro(false);
              estadia.setActiva(false);
              fldDiaSal.setText("");
              fldMesSal.setText("");
              fldAnioSal.setText("");
              fldHoraSal.setText("");
              fldMinSal.setText("");
              fldComentario.setText("");
              Duration duracion = Duration.between(
                estadia.getFechaHoraIngreso(),
                estadia.getFechaHoraSalida()
              );
              int horas = (int) duracion.toHours();
              int minutos = ((int) duracion.toMinutes() % 60);
              String duracionEstadia = horas + " horas " + minutos + " minutos";
              if (estadia.getVehiculoTieneContrato()) {
                JOptionPane.showMessageDialog(
                  null,
                  "La Salida fue registrada correctamente al sistema. El vehiculo retirado tiene contrato y la duración de la estadia fue de: " +
                  duracionEstadia,
                  "Éxito",
                  JOptionPane.INFORMATION_MESSAGE
                );
              } else {
                JOptionPane.showMessageDialog(
                  null,
                  "La Salida fue registrada correctamente al sistema. El vehiculo retirado no tiene contrato y la duración de la estadia fue de: " +
                  duracionEstadia,
                  "Éxito",
                  JOptionPane.INFORMATION_MESSAGE
                );
              }
            } else {
              DateTimeFormatter formato = DateTimeFormatter.ofPattern(
                "dd/MM/yyyy HH:mm"
              );
              String fechaHoraMal = estadia
                .getFechaHoraIngreso()
                .format(formato);
              JOptionPane.showMessageDialog(
                null,
                "La fecha y hora de salida no pueden ser anteriores al ingreso. Fecha y hora de ingreso: " +
                fechaHoraMal,
                "Error en la fecha y hora",
                JOptionPane.WARNING_MESSAGE
              );
            }
          } else {
            JOptionPane.showMessageDialog(
              null,
              "Debe completar todos los datos.",
              "Informacion incompleta",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnAgrServicio.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          String diaT = fldDiaServ.getText();
          String mesT = fldMesServ.getText();
          String anioT = fldAnioServ.getText();
          String horaT = fldHoraServ.getText();
          String minT = fldMinServ.getText();
          String costoT = fldCostoServ.getText();
          if (
            jListaVehiculosServ.getSelectedValue() != null &&
            jListaEmpleadosServ.getSelectedValue() != null &&
            Interfaz.validarNumero(diaT) &&
            Interfaz.validarNumero(mesT) &&
            Interfaz.validarNumero(anioT) &&
            Interfaz.validarNumero(horaT) &&
            Interfaz.validarNumero(minT) &&
            Interfaz.validarNumero(costoT)
          ) {
            int anio = Integer.parseInt(anioT);
            int mes = Integer.parseInt(mesT);
            int dia = Integer.parseInt(diaT);
            int hora = Integer.parseInt(horaT);
            int min = Integer.parseInt(minT);
            int costo = Integer.parseInt(costoT);
            TipoServicio tipo = (TipoServicio) jComboBoxServ.getSelectedItem();
            LocalDateTime fechaHoraServicio = LocalDateTime.of(
              anio,
              mes,
              dia,
              hora,
              min
            );
            Vehiculo vehiculo = jListaVehiculosServ.getSelectedValue();
            Empleado empServ = jListaEmpleadosServ.getSelectedValue();
            vehiculo.addObserver(MenuPrincipal.this);
            Servicio servicio = new Servicio(
              tipo,
              fechaHoraServicio,
              empServ,
              vehiculo,
              costo
            );
            vehiculo.agregarServicio(servicio);
            fldDiaServ.setText("");
            fldMesServ.setText("");
            fldAnioServ.setText("");
            fldHoraServ.setText("");
            fldMinServ.setText("");
            fldCostoServ.setText("");
            JOptionPane.showMessageDialog(
              null,
              "El servicio fue agregado correctamente al sistema.",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );
          } else {
            JOptionPane.showMessageDialog(
              null,
              "Debe completar todos los datos.",
              "Servicio inválido",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnListarServicios.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (Sistema.armarArrayServicios(sistema.getMapaVehiculos()).length != 0) {
            ListaServicios ventana = new ListaServicios(sistema);
            ventana.setVisible(true);
          } else {
            JOptionPane.showMessageDialog(
              null,
              "No hay vehículos con servicios en el sistema.",
              "Error",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnReportes.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          if (Sistema.hayDatosParaReportes(sistema)) {
            MenuReportes ventana = new MenuReportes(sistema);
            ventana.setVisible(true);
          } else {
            JOptionPane.showMessageDialog(
              null,
              "Debe haber al menos un cliente, un vehículo, un empleado y algún movimiento registrado para acceder a los reportes.",
              "Datos insuficientes",
              JOptionPane.WARNING_MESSAGE
            );
          }
        }
      }
    );

    btnMiniJuego.addActionListener(e -> {
      new MiniJuego().setVisible(true);
    });
    
    btnModo.addActionListener(
      new ActionListener() {
        public void actionPerformed(ActionEvent e) {
          try {
              if (modoOscuro) {
                UIManager.setLookAndFeel(new FlatLightLaf());
              } else {
                UIManager.setLookAndFeel(new FlatDarkLaf());
              }

              modoOscuro = !modoOscuro;

              for (Window window : Window.getWindows()) {
                SwingUtilities.updateComponentTreeUI(window);
              }

          } catch (Exception ex) {
            ex.printStackTrace();
          }
        }
      }
    );
    
    btnSalir.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.exit(0);
        }
    });
  }

  /**
   * This method is called from within the constructor to initialize the form. WARNING: Do NOT modify this code. The content of this method is always regenerated by the Form Editor.
   */
  @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menuPrin = new javax.swing.JTabbedPane();
        menuGestion = new javax.swing.JTabbedPane();
        gestClientes = new javax.swing.JPanel();
        btnAgrCliente = new javax.swing.JButton();
        btnElimCliente = new javax.swing.JButton();
        btnListarClientes = new javax.swing.JButton();
        gestVehiculos = new javax.swing.JPanel();
        btnAgrVehiculo = new javax.swing.JButton();
        btnListarVehiculos = new javax.swing.JButton();
        gestEmp = new javax.swing.JPanel();
        btnAgrEmp = new javax.swing.JButton();
        btnListarEmp = new javax.swing.JButton();
        gestContratos = new javax.swing.JPanel();
        layAgregarContrato = new javax.swing.JLayeredPane();
        labelClientes = new javax.swing.JLabel();
        labelVehiculos = new javax.swing.JLabel();
        labelEmpleados = new javax.swing.JLabel();
        jScrollClientes = new javax.swing.JScrollPane();
        jListaClientes = new javax.swing.JList<>();
        jScrollVehiculos = new javax.swing.JScrollPane();
        jListaVehiculos = new javax.swing.JList<>();
        jScrollEmpleados = new javax.swing.JScrollPane();
        jListaEmpleados = new javax.swing.JList<>();
        btnListarContratos = new javax.swing.JButton();
        btnAgrContrato = new javax.swing.JButton();
        layFaltaAlgo = new javax.swing.JLayeredPane();
        jTextAreaFalta = new javax.swing.JTextArea();
        menuMovi = new javax.swing.JTabbedPane();
        entradas = new javax.swing.JPanel();
        layAgregarEntrada = new javax.swing.JLayeredPane();
        jScrollVehiculosEnt = new javax.swing.JScrollPane();
        jListaVehiculosEnt = new javax.swing.JList<>();
        jScrollEmpleadosEnt = new javax.swing.JScrollPane();
        jListaEmpleadosEnt = new javax.swing.JList<>();
        lblDiaEnt = new javax.swing.JLabel();
        lblMesEnt = new javax.swing.JLabel();
        lblAnioEnt = new javax.swing.JLabel();
        lblHoraEnt = new javax.swing.JLabel();
        lblMinEnt = new javax.swing.JLabel();
        fldDiaEnt = new javax.swing.JTextField();
        fldMesEnt = new javax.swing.JTextField();
        fldAnioEnt = new javax.swing.JTextField();
        fldHoraEnt = new javax.swing.JTextField();
        fldMinEnt = new javax.swing.JTextField();
        lblNotasEnt = new javax.swing.JLabel();
        fldNotasEnt = new javax.swing.JTextField();
        btnAgrEntrada = new javax.swing.JButton();
        layFaltaAlgoEntrada = new javax.swing.JLayeredPane();
        jTextAreaFaltaEntrada = new javax.swing.JTextArea();
        salidas = new javax.swing.JPanel();
        layAgregarSalida = new javax.swing.JLayeredPane();
        jScrollEntradasSal = new javax.swing.JScrollPane();
        jListaEntradasSal = new javax.swing.JList<>();
        jScrollEmpleadosSal = new javax.swing.JScrollPane();
        jListaEmpleadosSal = new javax.swing.JList<>();
        lblDiaSal = new javax.swing.JLabel();
        lblMesSal = new javax.swing.JLabel();
        lblAnioSal = new javax.swing.JLabel();
        lblHoraSal = new javax.swing.JLabel();
        lblMinSal = new javax.swing.JLabel();
        fldDiaSal = new javax.swing.JTextField();
        fldMesSal = new javax.swing.JTextField();
        fldAnioSal = new javax.swing.JTextField();
        fldHoraSal = new javax.swing.JTextField();
        fldMinSal = new javax.swing.JTextField();
        lblComentario = new javax.swing.JLabel();
        fldComentario = new javax.swing.JTextField();
        btnAgrSalida = new javax.swing.JButton();
        layFaltaAlgoSalida = new javax.swing.JLayeredPane();
        jTextAreaFaltaSalida = new javax.swing.JTextArea();
        serviAdic = new javax.swing.JPanel();
        layAgregarServicio = new javax.swing.JLayeredPane();
        jScrollVehiculosServ = new javax.swing.JScrollPane();
        jListaVehiculosServ = new javax.swing.JList<>();
        jScrollEmpleadoServ = new javax.swing.JScrollPane();
        jListaEmpleadosServ = new javax.swing.JList<>();
        lblDiaServ = new javax.swing.JLabel();
        lblMesServ = new javax.swing.JLabel();
        lblAnioServ = new javax.swing.JLabel();
        lblHoraServ = new javax.swing.JLabel();
        lblMinServ = new javax.swing.JLabel();
        lblCostoServ = new javax.swing.JLabel();
        fldDiaServ = new javax.swing.JTextField();
        fldMesServ = new javax.swing.JTextField();
        fldAnioServ = new javax.swing.JTextField();
        fldHoraServ = new javax.swing.JTextField();
        fldMinServ = new javax.swing.JTextField();
        fldCostoServ = new javax.swing.JTextField();
        jComboBoxServ = new javax.swing.JComboBox<>();
        btnAgrServicio = new javax.swing.JButton();
        lblTipoServicio = new javax.swing.JLabel();
        btnListarServicios = new javax.swing.JButton();
        layFaltaAlgoServicio = new javax.swing.JLayeredPane();
        jTextAreaFaltaServicio = new javax.swing.JTextArea();
        menuVarios = new javax.swing.JPanel();
        jPanelVarios = new javax.swing.JPanel();
        btnInfoAutores = new javax.swing.JButton();
        btnMiniJuego = new javax.swing.JButton();
        btnGrabar = new javax.swing.JButton();
        btnRecuperar = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        btnModo = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        menuGestion.setMaximumSize(new java.awt.Dimension(141, 125));

        btnAgrCliente.setText("Agregar Cliente");
        btnAgrCliente.setMaximumSize(new java.awt.Dimension(121, 23));
        btnAgrCliente.setMinimumSize(new java.awt.Dimension(121, 23));
        btnAgrCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgrClienteActionPerformed(evt);
            }
        });

        btnElimCliente.setText("Eliminar Cliente");
        btnElimCliente.setMaximumSize(new java.awt.Dimension(121, 23));
        btnElimCliente.setMinimumSize(new java.awt.Dimension(121, 23));

        btnListarClientes.setText("Listar Clientes");
        btnListarClientes.setMaximumSize(new java.awt.Dimension(121, 23));
        btnListarClientes.setMinimumSize(new java.awt.Dimension(121, 23));

        javax.swing.GroupLayout gestClientesLayout = new javax.swing.GroupLayout(gestClientes);
        gestClientes.setLayout(gestClientesLayout);
        gestClientesLayout.setHorizontalGroup(
            gestClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gestClientesLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(gestClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAgrCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnElimCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)
                    .addComponent(btnListarClientes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(399, Short.MAX_VALUE))
        );
        gestClientesLayout.setVerticalGroup(
            gestClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gestClientesLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnAgrCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnElimCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnListarClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(289, Short.MAX_VALUE))
        );

        menuGestion.addTab("Gestión de Clientes", gestClientes);

        btnAgrVehiculo.setText("Agregar Vehículo");
        btnAgrVehiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgrVehiculoActionPerformed(evt);
            }
        });

        btnListarVehiculos.setText("Listar Vehículos");

        javax.swing.GroupLayout gestVehiculosLayout = new javax.swing.GroupLayout(gestVehiculos);
        gestVehiculos.setLayout(gestVehiculosLayout);
        gestVehiculosLayout.setHorizontalGroup(
            gestVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gestVehiculosLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(gestVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnListarVehiculos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAgrVehiculo, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE))
                .addContainerGap(399, Short.MAX_VALUE))
        );
        gestVehiculosLayout.setVerticalGroup(
            gestVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gestVehiculosLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnAgrVehiculo)
                .addGap(30, 30, 30)
                .addComponent(btnListarVehiculos)
                .addContainerGap(342, Short.MAX_VALUE))
        );

        menuGestion.addTab("Gestión de Vehículos", gestVehiculos);

        btnAgrEmp.setText("Agregar Empleado");
        btnAgrEmp.setMaximumSize(new java.awt.Dimension(121, 23));
        btnAgrEmp.setMinimumSize(new java.awt.Dimension(121, 23));

        btnListarEmp.setText("Listar Empleados");

        javax.swing.GroupLayout gestEmpLayout = new javax.swing.GroupLayout(gestEmp);
        gestEmp.setLayout(gestEmpLayout);
        gestEmpLayout.setHorizontalGroup(
            gestEmpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gestEmpLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(gestEmpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAgrEmp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnListarEmp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(399, Short.MAX_VALUE))
        );
        gestEmpLayout.setVerticalGroup(
            gestEmpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gestEmpLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnAgrEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnListarEmp)
                .addContainerGap(342, Short.MAX_VALUE))
        );

        menuGestion.addTab("Gestión de Empleados", gestEmp);

        labelClientes.setText("Clientes");

        labelVehiculos.setText("Vehiculos");

        labelEmpleados.setText("Empleados");

        jScrollClientes.setViewportView(jListaClientes);

        jScrollVehiculos.setViewportView(jListaVehiculos);

        jScrollEmpleados.setViewportView(jListaEmpleados);

        btnListarContratos.setText("Listar Contratos");

        btnAgrContrato.setText("Agregar Contrato");

        layAgregarContrato.setLayer(labelClientes, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarContrato.setLayer(labelVehiculos, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarContrato.setLayer(labelEmpleados, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarContrato.setLayer(jScrollClientes, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarContrato.setLayer(jScrollVehiculos, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarContrato.setLayer(jScrollEmpleados, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarContrato.setLayer(btnListarContratos, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarContrato.setLayer(btnAgrContrato, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout layAgregarContratoLayout = new javax.swing.GroupLayout(layAgregarContrato);
        layAgregarContrato.setLayout(layAgregarContratoLayout);
        layAgregarContratoLayout.setHorizontalGroup(
            layAgregarContratoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layAgregarContratoLayout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addComponent(labelClientes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(labelVehiculos)
                .addGap(127, 127, 127)
                .addComponent(labelEmpleados)
                .addGap(76, 76, 76))
            .addGroup(layAgregarContratoLayout.createSequentialGroup()
                .addGroup(layAgregarContratoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layAgregarContratoLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jScrollClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layAgregarContratoLayout.createSequentialGroup()
                        .addGap(139, 139, 139)
                        .addComponent(btnListarContratos, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52)
                        .addComponent(btnAgrContrato)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        layAgregarContratoLayout.setVerticalGroup(
            layAgregarContratoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layAgregarContratoLayout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addGroup(layAgregarContratoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelVehiculos)
                    .addComponent(labelEmpleados)
                    .addComponent(labelClientes))
                .addGap(18, 18, 18)
                .addGroup(layAgregarContratoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollClientes, javax.swing.GroupLayout.DEFAULT_SIZE, 330, Short.MAX_VALUE)
                    .addComponent(jScrollVehiculos)
                    .addComponent(jScrollEmpleados))
                .addGap(18, 18, 18)
                .addGroup(layAgregarContratoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgrContrato)
                    .addComponent(btnListarContratos))
                .addGap(17, 17, 17))
        );

        jTextAreaFalta.setEditable(false);
        jTextAreaFalta.setColumns(20);
        jTextAreaFalta.setRows(5);

        layFaltaAlgo.setLayer(jTextAreaFalta, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout layFaltaAlgoLayout = new javax.swing.GroupLayout(layFaltaAlgo);
        layFaltaAlgo.setLayout(layFaltaAlgoLayout);
        layFaltaAlgoLayout.setHorizontalGroup(
            layFaltaAlgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layFaltaAlgoLayout.createSequentialGroup()
                .addContainerGap(142, Short.MAX_VALUE)
                .addComponent(jTextAreaFalta, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(122, Short.MAX_VALUE))
        );
        layFaltaAlgoLayout.setVerticalGroup(
            layFaltaAlgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layFaltaAlgoLayout.createSequentialGroup()
                .addContainerGap(150, Short.MAX_VALUE)
                .addComponent(jTextAreaFalta, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(146, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout gestContratosLayout = new javax.swing.GroupLayout(gestContratos);
        gestContratos.setLayout(gestContratosLayout);
        gestContratosLayout.setHorizontalGroup(
            gestContratosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(layAgregarContrato, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(gestContratosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(gestContratosLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(layFaltaAlgo)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        gestContratosLayout.setVerticalGroup(
            gestContratosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gestContratosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(layAgregarContrato)
                .addContainerGap())
            .addGroup(gestContratosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(gestContratosLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(layFaltaAlgo)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        menuGestion.addTab("Gestión de Contratos", gestContratos);

        menuPrin.addTab("Gestión", menuGestion);

        jScrollVehiculosEnt.setViewportView(jListaVehiculosEnt);

        jScrollEmpleadosEnt.setViewportView(jListaEmpleadosEnt);

        lblDiaEnt.setText("Día:");

        lblMesEnt.setText("Mes:");

        lblAnioEnt.setText("Año:");

        lblHoraEnt.setText("Hora:");

        lblMinEnt.setText("Minutos");

        fldDiaEnt.setText("jTextField1");

        fldMesEnt.setText("jTextField2");

        fldAnioEnt.setText("jTextField3");

        fldHoraEnt.setText("jTextField4");

        fldMinEnt.setText("jTextField5");

        lblNotasEnt.setText("Notas:");

        fldNotasEnt.setText("jTextField6");

        btnAgrEntrada.setText("Agregar");

        layAgregarEntrada.setLayer(jScrollVehiculosEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(jScrollEmpleadosEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(lblDiaEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(lblMesEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(lblAnioEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(lblHoraEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(lblMinEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(fldDiaEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(fldMesEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(fldAnioEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(fldHoraEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(fldMinEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(lblNotasEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(fldNotasEnt, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarEntrada.setLayer(btnAgrEntrada, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout layAgregarEntradaLayout = new javax.swing.GroupLayout(layAgregarEntrada);
        layAgregarEntrada.setLayout(layAgregarEntradaLayout);
        layAgregarEntradaLayout.setHorizontalGroup(
            layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layAgregarEntradaLayout.createSequentialGroup()
                .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layAgregarEntradaLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAgrEntrada))
                    .addGroup(layAgregarEntradaLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jScrollVehiculosEnt, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 196, Short.MAX_VALUE)
                        .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layAgregarEntradaLayout.createSequentialGroup()
                                    .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(lblHoraEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblAnioEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblMesEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblDiaEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(lblMinEnt))
                                    .addGap(30, 30, 30)
                                    .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(fldMinEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(fldHoraEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(fldAnioEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(fldMesEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(fldDiaEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addComponent(lblNotasEnt, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(fldNotasEnt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(34, 34, 34))
            .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layAgregarEntradaLayout.createSequentialGroup()
                    .addGap(196, 196, 196)
                    .addComponent(jScrollEmpleadosEnt, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(197, Short.MAX_VALUE)))
        );
        layAgregarEntradaLayout.setVerticalGroup(
            layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layAgregarEntradaLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(jScrollVehiculosEnt, javax.swing.GroupLayout.DEFAULT_SIZE, 330, Short.MAX_VALUE)
                .addGap(54, 54, 54))
            .addGroup(layAgregarEntradaLayout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDiaEnt)
                    .addComponent(fldDiaEnt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMesEnt)
                    .addComponent(fldMesEnt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAnioEnt)
                    .addComponent(fldAnioEnt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHoraEnt)
                    .addComponent(fldHoraEnt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMinEnt)
                    .addComponent(fldMinEnt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblNotasEnt)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fldNotasEnt, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAgrEntrada)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layAgregarEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layAgregarEntradaLayout.createSequentialGroup()
                    .addGap(53, 53, 53)
                    .addComponent(jScrollEmpleadosEnt)
                    .addGap(53, 53, 53)))
        );

        jTextAreaFaltaEntrada.setEditable(false);
        jTextAreaFaltaEntrada.setColumns(20);
        jTextAreaFaltaEntrada.setRows(5);

        layFaltaAlgoEntrada.setLayer(jTextAreaFaltaEntrada, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout layFaltaAlgoEntradaLayout = new javax.swing.GroupLayout(layFaltaAlgoEntrada);
        layFaltaAlgoEntrada.setLayout(layFaltaAlgoEntradaLayout);
        layFaltaAlgoEntradaLayout.setHorizontalGroup(
            layFaltaAlgoEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layFaltaAlgoEntradaLayout.createSequentialGroup()
                .addContainerGap(140, Short.MAX_VALUE)
                .addComponent(jTextAreaFaltaEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(126, 126, 126))
        );
        layFaltaAlgoEntradaLayout.setVerticalGroup(
            layFaltaAlgoEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layFaltaAlgoEntradaLayout.createSequentialGroup()
                .addGap(119, 119, 119)
                .addComponent(jTextAreaFaltaEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(157, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout entradasLayout = new javax.swing.GroupLayout(entradas);
        entradas.setLayout(entradasLayout);
        entradasLayout.setHorizontalGroup(
            entradasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(entradasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(layAgregarEntrada)
                .addContainerGap())
            .addGroup(entradasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(entradasLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layFaltaAlgoEntrada)
                    .addContainerGap()))
        );
        entradasLayout.setVerticalGroup(
            entradasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(entradasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(layAgregarEntrada)
                .addContainerGap())
            .addGroup(entradasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(entradasLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layFaltaAlgoEntrada)
                    .addContainerGap()))
        );

        menuMovi.addTab("Entradas", entradas);

        jScrollEntradasSal.setViewportView(jListaEntradasSal);

        jScrollEmpleadosSal.setViewportView(jListaEmpleadosSal);

        lblDiaSal.setText("Día:");

        lblMesSal.setText("Mes:");

        lblAnioSal.setText("Año:");

        lblHoraSal.setText("Hora:");

        lblMinSal.setText("Minutos");

        fldDiaSal.setText("jTextField1");

        fldMesSal.setText("jTextField2");

        fldAnioSal.setText("jTextField3");

        fldHoraSal.setText("jTextField4");

        fldMinSal.setText("jTextField5");

        lblComentario.setText("Comentario:");

        fldComentario.setText("jTextField6");

        btnAgrSalida.setText("Agregar");

        layAgregarSalida.setLayer(jScrollEntradasSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(jScrollEmpleadosSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(lblDiaSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(lblMesSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(lblAnioSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(lblHoraSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(lblMinSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(fldDiaSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(fldMesSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(fldAnioSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(fldHoraSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(fldMinSal, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(lblComentario, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(fldComentario, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarSalida.setLayer(btnAgrSalida, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout layAgregarSalidaLayout = new javax.swing.GroupLayout(layAgregarSalida);
        layAgregarSalida.setLayout(layAgregarSalidaLayout);
        layAgregarSalidaLayout.setHorizontalGroup(
            layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layAgregarSalidaLayout.createSequentialGroup()
                .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layAgregarSalidaLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAgrSalida))
                    .addGroup(layAgregarSalidaLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jScrollEntradasSal, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 196, Short.MAX_VALUE)
                        .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layAgregarSalidaLayout.createSequentialGroup()
                                .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(lblHoraSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblAnioSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblMesSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblDiaSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblMinSal))
                                .addGap(30, 30, 30)
                                .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(fldMinSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fldHoraSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fldAnioSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fldMesSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fldDiaSal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(fldComentario, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblComentario))))
                .addGap(34, 34, 34))
            .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layAgregarSalidaLayout.createSequentialGroup()
                    .addGap(196, 196, 196)
                    .addComponent(jScrollEmpleadosSal, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(197, Short.MAX_VALUE)))
        );
        layAgregarSalidaLayout.setVerticalGroup(
            layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layAgregarSalidaLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(jScrollEntradasSal, javax.swing.GroupLayout.DEFAULT_SIZE, 330, Short.MAX_VALUE)
                .addGap(54, 54, 54))
            .addGroup(layAgregarSalidaLayout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDiaSal)
                    .addComponent(fldDiaSal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMesSal)
                    .addComponent(fldMesSal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAnioSal)
                    .addComponent(fldAnioSal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHoraSal)
                    .addComponent(fldHoraSal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMinSal)
                    .addComponent(fldMinSal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblComentario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fldComentario, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAgrSalida)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layAgregarSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layAgregarSalidaLayout.createSequentialGroup()
                    .addGap(53, 53, 53)
                    .addComponent(jScrollEmpleadosSal)
                    .addGap(53, 53, 53)))
        );

        jTextAreaFaltaSalida.setEditable(false);
        jTextAreaFaltaSalida.setColumns(20);
        jTextAreaFaltaSalida.setRows(5);

        layFaltaAlgoSalida.setLayer(jTextAreaFaltaSalida, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout layFaltaAlgoSalidaLayout = new javax.swing.GroupLayout(layFaltaAlgoSalida);
        layFaltaAlgoSalida.setLayout(layFaltaAlgoSalidaLayout);
        layFaltaAlgoSalidaLayout.setHorizontalGroup(
            layFaltaAlgoSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layFaltaAlgoSalidaLayout.createSequentialGroup()
                .addContainerGap(144, Short.MAX_VALUE)
                .addComponent(jTextAreaFaltaSalida, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(122, Short.MAX_VALUE))
        );
        layFaltaAlgoSalidaLayout.setVerticalGroup(
            layFaltaAlgoSalidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layFaltaAlgoSalidaLayout.createSequentialGroup()
                .addContainerGap(150, Short.MAX_VALUE)
                .addComponent(jTextAreaFaltaSalida, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(146, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout salidasLayout = new javax.swing.GroupLayout(salidas);
        salidas.setLayout(salidasLayout);
        salidasLayout.setHorizontalGroup(
            salidasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 578, Short.MAX_VALUE)
            .addGroup(salidasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(salidasLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layAgregarSalida)
                    .addContainerGap()))
            .addGroup(salidasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(salidasLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layFaltaAlgoSalida)
                    .addContainerGap()))
        );
        salidasLayout.setVerticalGroup(
            salidasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 448, Short.MAX_VALUE)
            .addGroup(salidasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(salidasLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layAgregarSalida)
                    .addContainerGap()))
            .addGroup(salidasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(salidasLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layFaltaAlgoSalida)
                    .addContainerGap()))
        );

        menuMovi.addTab("Salidas", salidas);

        jScrollVehiculosServ.setViewportView(jListaVehiculosServ);

        jScrollEmpleadoServ.setViewportView(jListaEmpleadosServ);

        lblDiaServ.setText("Día:");

        lblMesServ.setText("Mes:");

        lblAnioServ.setText("Año:");

        lblHoraServ.setText("Hora:");

        lblMinServ.setText("Minutos");

        lblCostoServ.setText("Costo:");

        fldDiaServ.setText("jTextField1");

        fldMesServ.setText("jTextField2");

        fldAnioServ.setText("jTextField3");

        fldHoraServ.setText("jTextField4");

        fldMinServ.setText("jTextField5");

        fldCostoServ.setText("jTextField6");

        jComboBoxServ.setModel(new javax.swing.DefaultComboBoxModel<>(TipoServicio.values()));

        btnAgrServicio.setText("Agregar");

        lblTipoServicio.setText("Tipo de Servicio:");

        btnListarServicios.setText("Listar Servicios");

        layAgregarServicio.setLayer(jScrollVehiculosServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(jScrollEmpleadoServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(lblDiaServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(lblMesServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(lblAnioServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(lblHoraServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(lblMinServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(lblCostoServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(fldDiaServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(fldMesServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(fldAnioServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(fldHoraServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(fldMinServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(fldCostoServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(jComboBoxServ, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(btnAgrServicio, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(lblTipoServicio, javax.swing.JLayeredPane.DEFAULT_LAYER);
        layAgregarServicio.setLayer(btnListarServicios, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout layAgregarServicioLayout = new javax.swing.GroupLayout(layAgregarServicio);
        layAgregarServicio.setLayout(layAgregarServicioLayout);
        layAgregarServicioLayout.setHorizontalGroup(
            layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layAgregarServicioLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jScrollVehiculosServ, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(192, 192, 192)
                .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBoxServ, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layAgregarServicioLayout.createSequentialGroup()
                        .addGap(0, 5, Short.MAX_VALUE)
                        .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layAgregarServicioLayout.createSequentialGroup()
                                .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(lblHoraServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblAnioServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblMesServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblDiaServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblMinServ))
                                .addGap(30, 30, 30)
                                .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(fldMinServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fldHoraServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fldAnioServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fldMesServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fldDiaServ, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnAgrServicio, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(layAgregarServicioLayout.createSequentialGroup()
                        .addComponent(lblTipoServicio)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layAgregarServicioLayout.createSequentialGroup()
                        .addComponent(lblCostoServ, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(30, 30, 30)
                        .addComponent(fldCostoServ, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(31, 31, 31))
            .addGroup(layAgregarServicioLayout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addComponent(btnListarServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layAgregarServicioLayout.createSequentialGroup()
                    .addGap(196, 196, 196)
                    .addComponent(jScrollEmpleadoServ, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(197, Short.MAX_VALUE)))
        );
        layAgregarServicioLayout.setVerticalGroup(
            layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layAgregarServicioLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollVehiculosServ, javax.swing.GroupLayout.DEFAULT_SIZE, 330, Short.MAX_VALUE)
                    .addGroup(layAgregarServicioLayout.createSequentialGroup()
                        .addComponent(lblTipoServicio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBoxServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDiaServ)
                            .addComponent(fldDiaServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMesServ)
                            .addComponent(fldMesServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblAnioServ)
                            .addComponent(fldAnioServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblHoraServ)
                            .addComponent(fldHoraServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMinServ)
                            .addComponent(fldMinServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCostoServ)
                            .addComponent(fldCostoServ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addComponent(btnAgrServicio)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addComponent(btnListarServicios)
                .addGap(13, 13, 13))
            .addGroup(layAgregarServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layAgregarServicioLayout.createSequentialGroup()
                    .addGap(53, 53, 53)
                    .addComponent(jScrollEmpleadoServ)
                    .addGap(53, 53, 53)))
        );

        jTextAreaFaltaServicio.setEditable(false);
        jTextAreaFaltaServicio.setColumns(20);
        jTextAreaFaltaServicio.setRows(5);

        layFaltaAlgoServicio.setLayer(jTextAreaFaltaServicio, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout layFaltaAlgoServicioLayout = new javax.swing.GroupLayout(layFaltaAlgoServicio);
        layFaltaAlgoServicio.setLayout(layFaltaAlgoServicioLayout);
        layFaltaAlgoServicioLayout.setHorizontalGroup(
            layFaltaAlgoServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layFaltaAlgoServicioLayout.createSequentialGroup()
                .addContainerGap(144, Short.MAX_VALUE)
                .addComponent(jTextAreaFaltaServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(122, Short.MAX_VALUE))
        );
        layFaltaAlgoServicioLayout.setVerticalGroup(
            layFaltaAlgoServicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layFaltaAlgoServicioLayout.createSequentialGroup()
                .addContainerGap(150, Short.MAX_VALUE)
                .addComponent(jTextAreaFaltaServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(146, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout serviAdicLayout = new javax.swing.GroupLayout(serviAdic);
        serviAdic.setLayout(serviAdicLayout);
        serviAdicLayout.setHorizontalGroup(
            serviAdicLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 578, Short.MAX_VALUE)
            .addGroup(serviAdicLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(serviAdicLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layFaltaAlgoServicio)
                    .addContainerGap()))
            .addGroup(serviAdicLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(serviAdicLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layAgregarServicio)
                    .addContainerGap()))
        );
        serviAdicLayout.setVerticalGroup(
            serviAdicLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 448, Short.MAX_VALUE)
            .addGroup(serviAdicLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(serviAdicLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layFaltaAlgoServicio)
                    .addContainerGap()))
            .addGroup(serviAdicLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(serviAdicLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(layAgregarServicio)
                    .addContainerGap()))
        );

        menuMovi.addTab("Servicios Adicionales", serviAdic);

        menuPrin.addTab("Movimientos", menuMovi);

        btnInfoAutores.setText("<html><center>Información<br>de los autores</center></html>");
        btnInfoAutores.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnInfoAutores.setMaximumSize(new java.awt.Dimension(95, 39));
        btnInfoAutores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInfoAutoresActionPerformed(evt);
            }
        });

        btnMiniJuego.setText("MiniJuego");

        btnGrabar.setText("<html><center>Grabar <br>datos</center></html>");
        btnGrabar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGrabarActionPerformed(evt);
            }
        });

        btnRecuperar.setText("<html><center>Recuperar <br>datos</center></html>");
        btnRecuperar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRecuperarActionPerformed(evt);
            }
        });

        btnReportes.setText("Reportes");
        btnReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportesActionPerformed(evt);
            }
        });

        btnModo.setText("Cambiar Modo");

        btnSalir.setText("Salir");

        javax.swing.GroupLayout jPanelVariosLayout = new javax.swing.GroupLayout(jPanelVarios);
        jPanelVarios.setLayout(jPanelVariosLayout);
        jPanelVariosLayout.setHorizontalGroup(
            jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelVariosLayout.createSequentialGroup()
                .addContainerGap(75, Short.MAX_VALUE)
                .addGroup(jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelVariosLayout.createSequentialGroup()
                        .addGroup(jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnInfoAutores, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(btnGrabar)
                                .addComponent(btnReportes, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnMiniJuego, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                            .addComponent(btnRecuperar)
                            .addComponent(btnModo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(68, 68, 68))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelVariosLayout.createSequentialGroup()
                        .addComponent(btnSalir)
                        .addGap(148, 148, 148))))
        );
        jPanelVariosLayout.setVerticalGroup(
            jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelVariosLayout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMiniJuego, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGrabar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRecuperar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnInfoAutores, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnModo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout menuVariosLayout = new javax.swing.GroupLayout(menuVarios);
        menuVarios.setLayout(menuVariosLayout);
        menuVariosLayout.setHorizontalGroup(
            menuVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuVariosLayout.createSequentialGroup()
                .addContainerGap(90, Short.MAX_VALUE)
                .addComponent(jPanelVarios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(112, Short.MAX_VALUE))
        );
        menuVariosLayout.setVerticalGroup(
            menuVariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuVariosLayout.createSequentialGroup()
                .addContainerGap(75, Short.MAX_VALUE)
                .addComponent(jPanelVarios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(167, Short.MAX_VALUE))
        );

        menuPrin.addTab("Varios", menuVarios);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menuPrin)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menuPrin)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

  @Override
  public void update(Observable sis, Object info) {
    verificarSistemaContrato(
      sistema.getMapaClientes(),
      sistema.getMapaVehiculos(),
      sistema.getMapaEmpleados()
    );
    Interfaz.llenarLista(sistema.getMapaClientes(), jListaClientes);
    Interfaz.llenarLista(sistema.getMapaVehiculos(), jListaVehiculos);
    Interfaz.llenarLista(sistema.getMapaEmpleados(), jListaEmpleados);
    verificarSistemaEntrada(
      sistema.getMapaVehiculos(),
      sistema.getMapaEmpleados()
    );
    Interfaz.llenarListaVehiEntrada(
      sistema.getMapaVehiculos(),
      jListaVehiculosEnt
    );
    Interfaz.llenarLista(sistema.getMapaEmpleados(), jListaEmpleadosEnt);
    verificarSistemaSalida(
      sistema.getMapaVehiculos(),
      sistema.getMapaEmpleados()
    );
    Interfaz.llenarListaEstadia(
      Sistema.revisarEstadias(sistema.getMapaVehiculos()),
      jListaEntradasSal
    );
    Interfaz.llenarLista(sistema.getMapaEmpleados(), jListaEmpleadosSal);
    verificarSistemaServicio(
      sistema.getMapaVehiculos(),
      sistema.getMapaEmpleados()
    );
    Interfaz.llenarLista(sistema.getMapaVehiculos(), jListaVehiculosServ);
    Interfaz.llenarLista(sistema.getMapaEmpleados(), jListaEmpleadosServ);
    fldDiaEnt.setText("");
    fldMesEnt.setText("");
    fldAnioEnt.setText("");
    fldHoraEnt.setText("");
    fldMinEnt.setText("");
    fldNotasEnt.setText("");
    fldDiaSal.setText("");
    fldMesSal.setText("");
    fldAnioSal.setText("");
    fldHoraSal.setText("");
    fldMinSal.setText("");
    fldComentario.setText("");
    fldDiaServ.setText("");
    fldMesServ.setText("");
    fldAnioServ.setText("");
    fldHoraServ.setText("");
    fldMinServ.setText("");
    fldCostoServ.setText("");
  }

  private void verificarSistemaContrato(
    HashMap<String, Cliente> mapCli,
    HashMap<String, Vehiculo> mapVehi,
    HashMap<String, Empleado> mapEmp
  ) {
    if (mapCli.isEmpty() || mapVehi.isEmpty() || mapEmp.isEmpty()) {
      layAgregarContrato.setVisible(false);
      layFaltaAlgo.setVisible(true);
      jTextAreaFalta.setHighlighter(null);
      jTextAreaFalta.setFocusable(false);
      jTextAreaFalta.setLineWrap(true);
      jTextAreaFalta.setWrapStyleWord(true);
      jTextAreaFalta.setOpaque(false);
      Font f = jTextAreaFalta.getFont();
      jTextAreaFalta.setFont(new Font(f.getName(), f.getStyle(), 20));
      if (mapCli.isEmpty() && mapVehi.isEmpty()) {
        if (mapEmp.isEmpty()) {
          jTextAreaFalta.setText(
            "NO SE PUEDE AGREGAR UN CONTRATO, DEBE AGREGAR AL MENOS UN CLIENTE, UN VEHÍCULO Y UN EMPLEADO"
          );
        } else {
          jTextAreaFalta.setText(
            "NO SE PUEDE AGREGAR UN CONTRATO, DEBE AGREGAR AL MENOS UN CLIENTE Y UN VEHÍCULO"
          );
        }
      } else {
        if (mapCli.isEmpty() && mapEmp.isEmpty()) {
          jTextAreaFalta.setText(
            "NO SE PUEDE AGREGAR UN CONTRATO, DEBE AGREGAR AL MENOS UN CLIENTE Y UN EMPLEADO"
          );
        } else {
          if (mapVehi.isEmpty() && mapEmp.isEmpty()) {
            jTextAreaFalta.setText(
              "NO SE PUEDE AGREGAR UN CONTRATO, DEBE AGREGAR AL MENOS UN VEHÍCULO Y UN EMPLEADO"
            );
          } else {
            if (mapCli.isEmpty()) {
              jTextAreaFalta.setText(
                "NO SE PUEDE AGREGAR UN CONTRATO, DEBE AGREGAR AL MENOS UN CLIENTE"
              );
            } else {
              if (mapVehi.isEmpty()) {
                jTextAreaFalta.setText(
                  "NO SE PUEDE AGREGAR UN CONTRATO, DEBE AGREGAR AL MENOS UN VEHÍCULO"
                );
              } else {
                jTextAreaFalta.setText(
                  "NO SE PUEDE AGREGAR UN CONTRATO, DEBE AGREGAR AL MENOS UN EMPLEADO"
                );
              }
            }
          }
        }
      }
    } else {
      layAgregarContrato.setVisible(true);
      layFaltaAlgo.setVisible(false);
    }
  }

  private void verificarSistemaEntrada(
    HashMap<String, Vehiculo> mapVehi,
    HashMap<String, Empleado> mapEmp
  ) {
    jTextAreaFaltaEntrada.setHighlighter(null);
    jTextAreaFaltaEntrada.setFocusable(false);
    jTextAreaFaltaEntrada.setLineWrap(true);
    jTextAreaFaltaEntrada.setWrapStyleWord(true);
    jTextAreaFaltaEntrada.setOpaque(false);
    Font f = jTextAreaFaltaEntrada.getFont();
    jTextAreaFaltaEntrada.setFont(new Font(f.getName(), f.getStyle(), 20));
    if (mapVehi.isEmpty() || mapEmp.isEmpty()) {
      layAgregarEntrada.setVisible(false);
      layFaltaAlgoEntrada.setVisible(true);
      if (mapVehi.isEmpty() && mapEmp.isEmpty()) {
        jTextAreaFaltaEntrada.setText(
          "NO SE PUEDE AGREGAR UNA ENTRADA, DEBE INGRESAR AL MENOS UN VEHICULO Y UN EMPLEADO"
        );
      } else {
        if (mapVehi.isEmpty()) {
          jTextAreaFaltaEntrada.setText(
            "NO SE PUEDE AGREGAR UNA ENTRADA, DEBE INGRESAR AL MENOS UN VEHICULO"
          );
        } else {
          if (mapEmp.isEmpty() && sistema.hayVehiculosFuera()) {
            jTextAreaFaltaEntrada.setText(
              "NO SE PUEDE AGREGAR UNA ENTRADA, DEBE INGRESAR AL MENOS UN EMPLEADO"
            );
          } else {
            jTextAreaFaltaEntrada.setText(
              "NO SE PUEDE AGREGAR UNA ENTRADA, TODOS LOS VEHICULOS REGISTRADOS ESTÁN DENTRO DEL PARKING Y DEBE INGRESAR AL MENOS UN EMPLEADO"
            );
          }
        }
      }
    } else {
      if (sistema.hayVehiculosFuera()) {
        layAgregarEntrada.setVisible(true);
        layFaltaAlgoEntrada.setVisible(false);
      } else {
        layAgregarEntrada.setVisible(false);
        layFaltaAlgoEntrada.setVisible(true);
        jTextAreaFaltaEntrada.setText(
          "NO SE PUEDE AGREGAR UNA ENTRADA, TODOS LOS VEHICULOS REGISTRADOS ESTÁN DENTRO DEL PARKING"
        );
      }
    }
  }

  private void verificarSistemaSalida(
    HashMap<String, Vehiculo> mapVehi,
    HashMap<String, Empleado> mapEmp
  ) {
    if (mapVehi.isEmpty() || mapEmp.isEmpty()) {
      layAgregarSalida.setVisible(false);
      layFaltaAlgoSalida.setVisible(true);
      jTextAreaFaltaSalida.setHighlighter(null);
      jTextAreaFaltaSalida.setFocusable(false);
      jTextAreaFaltaSalida.setLineWrap(true);
      jTextAreaFaltaSalida.setWrapStyleWord(true);
      jTextAreaFaltaSalida.setOpaque(false);
      Font f = jTextAreaFaltaSalida.getFont();
      jTextAreaFaltaSalida.setFont(new Font(f.getName(), f.getStyle(), 20));
      if (mapVehi.isEmpty() && mapEmp.isEmpty()) {
        jTextAreaFaltaSalida.setText(
          "NO SE PUEDE REGISTRAR UNA SALIDA, DEBE REGISTRAR AL MENOS UN VEHICULO, UN EMPLEADO Y UNA ENTRADA"
        );
      } else {
        if (mapVehi.isEmpty()) {
          jTextAreaFaltaSalida.setText(
            "NO SE PUEDE AGREGAR UNA SALIDA, DEBE INGRESAR AL MENOS UN VEHICULO Y UNA ENTRADA"
          );
        } else {
          if (Sistema.revisarEstadias(mapVehi).length == 0) {
            jTextAreaFaltaSalida.setText(
              "NO SE PUEDE REGISTRAR UNA SALIDA, DEBE REGISTRAR AL MENOS UN EMPLEADO Y UNA ENTRADA"
            );
          } else {
            jTextAreaFaltaSalida.setText(
              "NO SE PUEDE AGREGAR UNA SALIDA, DEBE INGRESAR AL MENOS UN EMPLEADO"
            );
          }
        }
      }
    } else {
      if (Sistema.revisarEstadias(mapVehi).length == 0) {
        layAgregarSalida.setVisible(false);
        layFaltaAlgoSalida.setVisible(true);
        jTextAreaFaltaSalida.setLineWrap(true);
        jTextAreaFaltaSalida.setWrapStyleWord(true);
        jTextAreaFaltaSalida.setOpaque(false);
        Font f = jTextAreaFaltaSalida.getFont();
        jTextAreaFaltaSalida.setFont(new Font(f.getName(), f.getStyle(), 20));
        jTextAreaFaltaSalida.setText(
          "NO SE PUEDE REGISTRAR UNA SALIDA, DEBE REGISTRAR AL MENOS UNA ENTRADA"
        );
      } else {
        layAgregarSalida.setVisible(true);
        layFaltaAlgoSalida.setVisible(false);
      }
    }
  }

  private void verificarSistemaServicio(
    HashMap<String, Vehiculo> mapVehi,
    HashMap<String, Empleado> mapEmp
  ) {
    //requiere vehiculos y empleados
    if (mapVehi.isEmpty() || mapEmp.isEmpty()) {
      layAgregarServicio.setVisible(false);
      layFaltaAlgoServicio.setVisible(true);
      jTextAreaFaltaServicio.setHighlighter(null);
      jTextAreaFaltaServicio.setFocusable(false);
      jTextAreaFaltaServicio.setLineWrap(true);
      jTextAreaFaltaServicio.setWrapStyleWord(true);
      jTextAreaFaltaServicio.setOpaque(false);
      Font f = jTextAreaFaltaServicio.getFont();
      jTextAreaFaltaServicio.setFont(new Font(f.getName(), f.getStyle(), 20));
      if (mapVehi.isEmpty() && mapEmp.isEmpty()) {
        jTextAreaFaltaServicio.setText(
          "NO SE PUEDE AGREGAR UN SERVICIO, DEBE INGRESAR AL MENOS UN VEHICULO Y UN EMPLEADO"
        );
      } else {
        if (mapVehi.isEmpty()) {
          jTextAreaFaltaServicio.setText(
            "NO SE PUEDE AGREGAR UN SERVICIO, DEBE INGRESAR AL MENOS UN VEHICULO"
          );
        } else {
          jTextAreaFaltaServicio.setText(
            "NO SE PUEDE AGREGAR UN SERVICIO, DEBE INGRESAR AL MENOS UN EMPLEADO"
          );
        }
      }
    } else {
      layAgregarServicio.setVisible(true);
      layFaltaAlgoServicio.setVisible(false);
    }
  }

  private void btnAgrVehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgrVehiculoActionPerformed
    // TODO add your handling code here:
  }//GEN-LAST:event_btnAgrVehiculoActionPerformed

  private void btnInfoAutoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInfoAutoresActionPerformed
    InformacionAutores ventana = new InformacionAutores();
    ventana.setVisible(true);
  }//GEN-LAST:event_btnInfoAutoresActionPerformed

  private void btnAgrClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgrClienteActionPerformed
    // TODO add your handling code here:
  }//GEN-LAST:event_btnAgrClienteActionPerformed

  private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
    // TODO add your handling code here:
  }//GEN-LAST:event_btnReportesActionPerformed

  private void btnGrabarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGrabarActionPerformed
    int confirm = JOptionPane.showConfirmDialog(
      this,
      "¿Desea grabar los datos actuales?",
      "Confirmar grabación",
      JOptionPane.YES_NO_OPTION
    );
    if (confirm == JOptionPane.YES_OPTION) {
      Sistema.grabarDatos(sistema);
      JOptionPane.showMessageDialog(
        this,
        "Datos grabados correctamente.",
        "Éxito",
        JOptionPane.INFORMATION_MESSAGE
      );
    }
  }//GEN-LAST:event_btnGrabarActionPerformed

  private void btnRecuperarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecuperarActionPerformed
    int confirmar = JOptionPane.showConfirmDialog(
      this,
      "¿Desea recuperar los datos guardados? Se perderán los datos actuales.",
      "Confirmar recuperación",
      JOptionPane.YES_NO_OPTION
    );
    if (confirmar == JOptionPane.YES_OPTION) {
      sistema = Sistema.recuperarDatos();
      sistema.addObserver(this);
      update(sistema, null);
      JOptionPane.showMessageDialog(
        this,
        "Datos recuperados correctamente.",
        "Éxito",
        JOptionPane.INFORMATION_MESSAGE
      );
    }
  }//GEN-LAST:event_btnRecuperarActionPerformed

  /**
   * @param args the command line arguments
   */
  public static void main(String args[]) {
    /* Set the Nimbus look and feel */
    //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
    /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
     * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
     */
    try {
      for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
        if ("Nimbus".equals(info.getName())) {
          javax.swing.UIManager.setLookAndFeel(info.getClassName());
          break;
        }
      }
    } catch (
      ReflectiveOperationException
      | javax.swing.UnsupportedLookAndFeelException ex
    ) {
      logger.log(java.util.logging.Level.SEVERE, null, ex);
    }
    //</editor-fold>

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(() ->
      new MenuPrincipal(sistema).setVisible(true)
    );
  }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgrCliente;
    private javax.swing.JButton btnAgrContrato;
    private javax.swing.JButton btnAgrEmp;
    private javax.swing.JButton btnAgrEntrada;
    private javax.swing.JButton btnAgrSalida;
    private javax.swing.JButton btnAgrServicio;
    private javax.swing.JButton btnAgrVehiculo;
    private javax.swing.JButton btnElimCliente;
    private javax.swing.JButton btnGrabar;
    private javax.swing.JButton btnInfoAutores;
    private javax.swing.JButton btnListarClientes;
    private javax.swing.JButton btnListarContratos;
    private javax.swing.JButton btnListarEmp;
    private javax.swing.JButton btnListarServicios;
    private javax.swing.JButton btnListarVehiculos;
    private javax.swing.JButton btnMiniJuego;
    private javax.swing.JButton btnModo;
    private javax.swing.JButton btnRecuperar;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnSalir;
    private javax.swing.JPanel entradas;
    private javax.swing.JTextField fldAnioEnt;
    private javax.swing.JTextField fldAnioSal;
    private javax.swing.JTextField fldAnioServ;
    private javax.swing.JTextField fldComentario;
    private javax.swing.JTextField fldCostoServ;
    private javax.swing.JTextField fldDiaEnt;
    private javax.swing.JTextField fldDiaSal;
    private javax.swing.JTextField fldDiaServ;
    private javax.swing.JTextField fldHoraEnt;
    private javax.swing.JTextField fldHoraSal;
    private javax.swing.JTextField fldHoraServ;
    private javax.swing.JTextField fldMesEnt;
    private javax.swing.JTextField fldMesSal;
    private javax.swing.JTextField fldMesServ;
    private javax.swing.JTextField fldMinEnt;
    private javax.swing.JTextField fldMinSal;
    private javax.swing.JTextField fldMinServ;
    private javax.swing.JTextField fldNotasEnt;
    private javax.swing.JPanel gestClientes;
    private javax.swing.JPanel gestContratos;
    private javax.swing.JPanel gestEmp;
    private javax.swing.JPanel gestVehiculos;
    private javax.swing.JComboBox<TipoServicio> jComboBoxServ;
    private javax.swing.JList<Cliente> jListaClientes;
    private javax.swing.JList<Empleado> jListaEmpleados;
    private javax.swing.JList<Empleado> jListaEmpleadosEnt;
    private javax.swing.JList<Empleado> jListaEmpleadosSal;
    private javax.swing.JList<Empleado> jListaEmpleadosServ;
    private javax.swing.JList<Estadia> jListaEntradasSal;
    private javax.swing.JList<Vehiculo> jListaVehiculos;
    private javax.swing.JList<Vehiculo> jListaVehiculosEnt;
    private javax.swing.JList<Vehiculo> jListaVehiculosServ;
    private javax.swing.JPanel jPanelVarios;
    private javax.swing.JScrollPane jScrollClientes;
    private javax.swing.JScrollPane jScrollEmpleadoServ;
    private javax.swing.JScrollPane jScrollEmpleados;
    private javax.swing.JScrollPane jScrollEmpleadosEnt;
    private javax.swing.JScrollPane jScrollEmpleadosSal;
    private javax.swing.JScrollPane jScrollEntradasSal;
    private javax.swing.JScrollPane jScrollVehiculos;
    private javax.swing.JScrollPane jScrollVehiculosEnt;
    private javax.swing.JScrollPane jScrollVehiculosServ;
    private javax.swing.JTextArea jTextAreaFalta;
    private javax.swing.JTextArea jTextAreaFaltaEntrada;
    private javax.swing.JTextArea jTextAreaFaltaSalida;
    private javax.swing.JTextArea jTextAreaFaltaServicio;
    private javax.swing.JLabel labelClientes;
    private javax.swing.JLabel labelEmpleados;
    private javax.swing.JLabel labelVehiculos;
    private javax.swing.JLayeredPane layAgregarContrato;
    private javax.swing.JLayeredPane layAgregarEntrada;
    private javax.swing.JLayeredPane layAgregarSalida;
    private javax.swing.JLayeredPane layAgregarServicio;
    private javax.swing.JLayeredPane layFaltaAlgo;
    private javax.swing.JLayeredPane layFaltaAlgoEntrada;
    private javax.swing.JLayeredPane layFaltaAlgoSalida;
    private javax.swing.JLayeredPane layFaltaAlgoServicio;
    private javax.swing.JLabel lblAnioEnt;
    private javax.swing.JLabel lblAnioSal;
    private javax.swing.JLabel lblAnioServ;
    private javax.swing.JLabel lblComentario;
    private javax.swing.JLabel lblCostoServ;
    private javax.swing.JLabel lblDiaEnt;
    private javax.swing.JLabel lblDiaSal;
    private javax.swing.JLabel lblDiaServ;
    private javax.swing.JLabel lblHoraEnt;
    private javax.swing.JLabel lblHoraSal;
    private javax.swing.JLabel lblHoraServ;
    private javax.swing.JLabel lblMesEnt;
    private javax.swing.JLabel lblMesSal;
    private javax.swing.JLabel lblMesServ;
    private javax.swing.JLabel lblMinEnt;
    private javax.swing.JLabel lblMinSal;
    private javax.swing.JLabel lblMinServ;
    private javax.swing.JLabel lblNotasEnt;
    private javax.swing.JLabel lblTipoServicio;
    private javax.swing.JTabbedPane menuGestion;
    private javax.swing.JTabbedPane menuMovi;
    private javax.swing.JTabbedPane menuPrin;
    private javax.swing.JPanel menuVarios;
    private javax.swing.JPanel salidas;
    private javax.swing.JPanel serviAdic;
    // End of variables declaration//GEN-END:variables
  private static Sistema sistema;
}
