/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

// El código de este MiniJuego fue creado completamente con ChatGPT. Versión GPT-4.1.

package interfaz;

import java.awt.*;
import java.util.*;
import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.border.Border;

/**
 *
 * @author chamo
 */
public class MiniJuego extends javax.swing.JFrame {

  private static final java.util.logging.Logger logger =
    java.util.logging.Logger.getLogger(MiniJuego.class.getName());

  private JButton[] botones;
  private Color[] colores = {
    Color.RED,
    Color.GREEN,
    Color.BLUE,
    Color.YELLOW,
  };
  private java.util.List<Integer> secuencia = new ArrayList<>();
  private java.util.List<Integer> inputUsuario = new ArrayList<>();
  private Random random = new Random();
  private JButton btnIniciar;
  private JLabel lblNivel;
  private boolean esperandoInput = false;

  /**
   * Creates new form MiniJuego
   */
  public MiniJuego() {
    setTitle("MiniJuego: Simón Dice");
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    setSize(400, 350);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());

    JPanel panelBotones = new JPanel(new GridLayout(2, 2, 10, 10));
    botones = new JButton[4];
    for (int i = 0; i < 4; i++) {
      final int idx = i;
      botones[i] = new JButton();
      botones[i].setBackground(colores[i]);
      botones[i].setOpaque(true);
      botones[i].setBorderPainted(false);
      botones[i].setPreferredSize(new Dimension(100, 100));
      botones[i].addActionListener(e -> {
          if (esperandoInput) {
            inputUsuario.add(idx);
            chequearInput();
          }
        });
      panelBotones.add(botones[i]);
    }

    btnIniciar = new JButton("Iniciar");
    btnIniciar.addActionListener(e -> iniciarJuego());
    lblNivel = new JLabel("Nivel: 1", SwingConstants.CENTER);
    lblNivel.setFont(new Font("Arial", Font.BOLD, 18));

    JPanel panelInferior = new JPanel(new BorderLayout());
    panelInferior.add(btnIniciar, BorderLayout.CENTER);
    panelInferior.add(lblNivel, BorderLayout.SOUTH);

    add(panelBotones, BorderLayout.CENTER);
    add(panelInferior, BorderLayout.SOUTH);
  }

  private void iniciarJuego() {
    secuencia.clear();
    inputUsuario.clear();
    lblNivel.setText("Nivel: 1");
    siguienteNivel();
  }

  private void siguienteNivel() {
    esperandoInput = false;
    inputUsuario.clear();
    secuencia.add(random.nextInt(4));
    lblNivel.setText("Nivel: " + secuencia.size());
    mostrarSecuencia(0);
  }

  private void sonar() {
    try {
      Tone t = new Tone(1000, 100); // frecuencia, duración
      t.play();
    } catch (Exception ex) {
      // Ignorar errores de sonido
    }
  }

  // Clase interna para generar un beep simple
  private static class Tone {

    private final float freq;
    private final int ms;

    public Tone(float freq, int ms) {
      this.freq = freq;
      this.ms = ms;
    }

    public void play() throws Exception {
      float sampleRate = 44100;
      byte[] buf = new byte[((int) sampleRate * ms) / 1000];
      for (int i = 0; i < buf.length; i++) {
        double angle = (i / (sampleRate / freq)) * 2.0 * Math.PI;
        buf[i] = (byte) (Math.sin(angle) * 127f);
      }
      AudioFormat af = new AudioFormat(sampleRate, 8, 1, true, false);
      try (SourceDataLine sdl = AudioSystem.getSourceDataLine(af)) {
        sdl.open(af);
        sdl.start();
        sdl.write(buf, 0, buf.length);
        sdl.drain();
        sdl.stop();
      }
    }
  }

  private void mostrarSecuencia(int idx) {
    if (idx >= secuencia.size()) {
      esperandoInput = true;
      return;
    }
    int botonIdx = secuencia.get(idx);
    Border originalBorder = botones[botonIdx].getBorder();
    Border highlightBorder = BorderFactory.createLineBorder(Color.WHITE, 6);
    Color originalColor = botones[botonIdx].getBackground();
    Color animColor = Color.WHITE;
    botones[botonIdx].setBorder(highlightBorder);
    botones[botonIdx].setBackground(animColor);
    sonar();
    javax.swing.Timer timer = new javax.swing.Timer(350, e -> {
      botones[botonIdx].setBorder(originalBorder);
      botones[botonIdx].setBackground(originalColor);
      javax.swing.Timer nextTimer = new javax.swing.Timer(200, ev ->
        mostrarSecuencia(idx + 1)
      );
      nextTimer.setRepeats(false);
      nextTimer.start();
    });
    timer.setRepeats(false);
    timer.start();
  }

  private void chequearInput() {
    int idx = inputUsuario.size() - 1;
    if (!inputUsuario.get(idx).equals(secuencia.get(idx))) {
      esperandoInput = false;
      JOptionPane.showMessageDialog(
        this,
        "¡Perdiste! Nivel alcanzado: " + secuencia.size(),
        "Simon Says",
        JOptionPane.INFORMATION_MESSAGE
      );
      return;
    }
    if (inputUsuario.size() == secuencia.size()) {
      esperandoInput = false;
      javax.swing.Timer t = new javax.swing.Timer(800, e -> siguienteNivel());
      t.setRepeats(false);
      t.start();
    }
  }

  /**
   * This method is called from within the constructor to initialize the form.
   * WARNING: Do NOT modify this code. The content of this method is always
   * regenerated by the Form Editor.
   */
  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {
    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(
      getContentPane()
    );
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
      layout
        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 400, Short.MAX_VALUE)
    );
    layout.setVerticalGroup(
      layout
        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 300, Short.MAX_VALUE)
    );

    pack();
  } // </editor-fold>//GEN-END:initComponents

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
    java.awt.EventQueue.invokeLater(() -> new MiniJuego().setVisible(true));
  }
  // Variables declaration - do not modify//GEN-BEGIN:variables
  // End of variables declaration//GEN-END:variables
}
