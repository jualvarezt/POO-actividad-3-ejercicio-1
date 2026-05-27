import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
 
public class CalificacionesEstudiante extends JFrame {
 
    private JTextField[] camposNotas = new JTextField[5];
    private JLabel lblPromedio, lblDesviacion, lblMayor, lblMenor;
    private JButton btnCalcular, btnLimpiar;
 
    // Paleta de colores
    private static final Color FONDO        = new Color(13, 17, 23);
    private static final Color PANEL_DARK   = new Color(22, 27, 34);
    private static final Color ACENTO       = new Color(88, 166, 255);
    private static final Color ACENTO2      = new Color(63, 185, 80);
    private static final Color TEXTO        = new Color(201, 209, 217);
    private static final Color TEXTO_DIM    = new Color(110, 118, 129);
    private static final Color BORDE        = new Color(48, 54, 61);
    private static final Color ROJO         = new Color(248, 81, 73);
    private static final Color AMARILLO     = new Color(210, 153, 34);
 
    public CalificacionesEstudiante() {
        setTitle("Registro de Calificaciones");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(FONDO);
 
        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearPanelCentral(), BorderLayout.CENTER);
        add(crearPanelResultados(), BorderLayout.SOUTH);
 
        pack();
        setMinimumSize(new Dimension(480, 600));
        setLocationRelativeTo(null);
        setVisible(true);
    }
 
    // ── Encabezado ──────────────────────────────────────────────────────────
    private JPanel crearEncabezado() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(30, 40, 60),
                                                     getWidth(), 0, new Color(20, 28, 45));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // línea inferior decorativa
                g2.setColor(ACENTO);
                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(0, getHeight()-1, getWidth(), getHeight()-1);
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(24, 28, 20, 28));
 
        JLabel titulo = new JLabel("Calificaciones del Estudiante");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
 
        JLabel subtitulo = new JLabel("Ingresa cinco notas para obtener estadísticas");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitulo.setForeground(TEXTO_DIM);
 
        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(4));
        textos.add(subtitulo);
 
        panel.add(textos, BorderLayout.CENTER);
        return panel;
    }
 
    // ── Panel central con campos ─────────────────────────────────────────────
    private JPanel crearPanelCentral() {
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(FONDO);
        contenedor.setBorder(new EmptyBorder(20, 28, 10, 28));
 
        JPanel grid = new JPanel(new GridLayout(5, 1, 0, 12));
        grid.setOpaque(false);
 
        String[] etiquetas = {"Nota 1", "Nota 2", "Nota 3", "Nota 4", "Nota 5"};
 
        for (int i = 0; i < 5; i++) {
            JPanel fila = new JPanel(new BorderLayout(14, 0));
            fila.setOpaque(false);
 
            JLabel lbl = new JLabel(etiquetas[i]);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lbl.setForeground(TEXTO_DIM);
            lbl.setPreferredSize(new Dimension(58, 20));
 
            camposNotas[i] = new JTextField();
            camposNotas[i].setFont(new Font("Segoe UI", Font.PLAIN, 15));
            camposNotas[i].setForeground(TEXTO);
            camposNotas[i].setBackground(PANEL_DARK);
            camposNotas[i].setCaretColor(ACENTO);
            camposNotas[i].setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDE, 1, true),
                    new EmptyBorder(8, 12, 8, 12)));
            camposNotas[i].setPreferredSize(new Dimension(0, 42));
 
            // Highlight al enfocar
            final int idx = i;
            camposNotas[i].addFocusListener(new FocusAdapter() {
                @Override public void focusGained(FocusEvent e) {
                    camposNotas[idx].setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(ACENTO, 1, true),
                            new EmptyBorder(8, 12, 8, 12)));
                }
                @Override public void focusLost(FocusEvent e) {
                    camposNotas[idx].setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(BORDE, 1, true),
                            new EmptyBorder(8, 12, 8, 12)));
                }
            });
 
            fila.add(lbl, BorderLayout.WEST);
            fila.add(camposNotas[i], BorderLayout.CENTER);
            grid.add(fila);
        }
 
        // Botones
        JPanel botones = new JPanel(new GridLayout(1, 2, 12, 0));
        botones.setOpaque(false);
        botones.setBorder(new EmptyBorder(20, 0, 0, 0));
 
        btnCalcular = crearBoton("Calcular", ACENTO, FONDO);
        btnLimpiar  = crearBoton("Limpiar",  PANEL_DARK, TEXTO_DIM);
        btnLimpiar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1, true),
                new EmptyBorder(10, 0, 10, 0)));
 
        btnCalcular.addActionListener(e -> calcular());
        btnLimpiar.addActionListener(e -> limpiar());
 
        botones.add(btnCalcular);
        botones.add(btnLimpiar);
 
        contenedor.add(grid, BorderLayout.CENTER);
        contenedor.add(botones, BorderLayout.SOUTH);
        return contenedor;
    }
 
    private JButton crearBoton(String texto, Color bg, Color fg) {
        JButton btn = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) g2.setColor(bg.darker());
                else if (getModel().isRollover()) g2.setColor(bg.brighter());
                else g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(fg);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(new EmptyBorder(10, 0, 10, 0));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
 
    // ── Panel de resultados ──────────────────────────────────────────────────
    private JPanel crearPanelResultados() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(FONDO);
        outer.setBorder(new EmptyBorder(8, 28, 28, 28));
 
        // Separador
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDE);
        sep.setBackground(BORDE);
        outer.add(sep, BorderLayout.NORTH);
 
        JPanel panel = new JPanel(new GridLayout(2, 2, 12, 12));
        panel.setBackground(FONDO);
        panel.setBorder(new EmptyBorder(16, 0, 0, 0));
 
        lblPromedio   = crearTarjetaResultado("Promedio",          "—", ACENTO);
        lblDesviacion = crearTarjetaResultado("Desviación Estándar","—", new Color(139, 148, 255));
        lblMayor      = crearTarjetaResultado("Nota Mayor",         "—", ACENTO2);
        lblMenor      = crearTarjetaResultado("Nota Menor",         "—", ROJO);
 
        panel.add(lblPromedio.getParent());
        panel.add(lblDesviacion.getParent());
        panel.add(lblMayor.getParent());
        panel.add(lblMenor.getParent());
 
        outer.add(panel, BorderLayout.CENTER);
        return outer;
    }
 
    /** Crea una tarjeta de resultado y devuelve el JLabel del valor. */
    private JLabel crearTarjetaResultado(String titulo, String valor, Color acento) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 6)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(PANEL_DARK);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                // barra superior de color
                g2.setColor(acento);
                g2.fillRoundRect(0, 0, getWidth(), 3, 3, 3);
                g2.dispose();
            }
        };
        tarjeta.setOpaque(false);
        tarjeta.setBorder(new EmptyBorder(14, 16, 14, 16));
 
        JLabel lblTitulo = new JLabel(titulo.toUpperCase());
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblTitulo.setForeground(TEXTO_DIM);
 
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblValor.setForeground(acento);
 
        tarjeta.add(lblTitulo, BorderLayout.NORTH);
        tarjeta.add(lblValor, BorderLayout.CENTER);
 
        return lblValor;   // devolvemos el label de valor para actualizarlo
    }
 
    // ── Lógica de cálculo ────────────────────────────────────────────────────
    private void calcular() {
        double[] notas = new double[5];
 
        for (int i = 0; i < 5; i++) {
            String texto = camposNotas[i].getText().trim().replace(',', '.');
            try {
                notas[i] = Double.parseDouble(texto);
                if (notas[i] < 0 || notas[i] > 10) {
                    mostrarError("La nota " + (i+1) + " debe estar entre 0 y 10.");
                    return;
                }
            } catch (NumberFormatException ex) {
                mostrarError("El campo \"Nota " + (i+1) + "\" no contiene un número válido.");
                return;
            }
        }
 
        // Promedio
        double suma = 0;
        for (double n : notas) suma += n;
        double promedio = suma / 5;
 
        // Desviación estándar poblacional
        double varianza = 0;
        for (double n : notas) varianza += Math.pow(n - promedio, 2);
        double desviacion = Math.sqrt(varianza / 5);
 
        // Mayor y menor
        double mayor = notas[0], menor = notas[0];
        for (double n : notas) {
            if (n > mayor) mayor = n;
            if (n < menor) menor = n;
        }
 
        // Actualizar etiquetas
        lblPromedio.setText(String.format("%.2f", promedio));
        lblDesviacion.setText(String.format("%.2f", desviacion));
        lblMayor.setText(String.format("%.2f", mayor));
        lblMenor.setText(String.format("%.2f", menor));
    }
 
    private void limpiar() {
        for (JTextField campo : camposNotas) campo.setText("");
        lblPromedio.setText("—");
        lblDesviacion.setText("—");
        lblMayor.setText("—");
        lblMenor.setText("—");
        camposNotas[0].requestFocus();
    }
 
    private void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error de entrada", JOptionPane.ERROR_MESSAGE);
    }
 
    // ── Main ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
 
        SwingUtilities.invokeLater(CalificacionesEstudiante::new);
    }
}