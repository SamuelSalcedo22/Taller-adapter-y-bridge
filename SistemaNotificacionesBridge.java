import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SistemaNotificacionesBridge extends JFrame {

    private JComboBox<String> cbTipo;
    private JComboBox<String> cbCanal;
    private JTextArea txtMensaje;
    private JTextArea txtHistorial;
    private JLabel lblEstado;
    private JLabel lblResumenTipo;
    private JLabel lblResumenCanal;
    private JLabel lblResumenHora;
    private int contadorEnvios = 0;

    public SistemaNotificacionesBridge() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Sistema de Notificaciones - Patrón Bridge");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void inicializarComponentes() {
        JPanel fondo = new JPanel(new BorderLayout());
        fondo.setBackground(new Color(245, 247, 250));
        fondo.setBorder(new EmptyBorder(15, 15, 15, 15));

        fondo.add(crearEncabezado(), BorderLayout.NORTH);
        fondo.add(crearContenidoCentral(), BorderLayout.CENTER);
        fondo.add(crearPie(), BorderLayout.SOUTH);

        setContentPane(fondo);
    }

    private JPanel crearEncabezado() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(33, 53, 85));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Sistema de Notificaciones");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitulo = new JLabel("Aplicación del patrón Bridge en Java Swing");
        subtitulo.setForeground(new Color(210, 220, 235));
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(subtitulo);

        panel.add(textos, BorderLayout.WEST);

        JLabel icono = new JLabel("📩");
        icono.setFont(new Font("SansSerif", Font.PLAIN, 40));
        panel.add(icono, BorderLayout.EAST);

        return panel;
    }

    private JPanel crearContenidoCentral() {
        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 15, 15));
        panelCentral.setOpaque(false);

        panelCentral.add(crearPanelFormulario());
        panelCentral.add(crearPanelHistorial());

        return panelCentral;
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(new Color(220, 225, 230), 1, true));

        JLabel titulo = new JLabel("Configuración del envío");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setBorder(new EmptyBorder(15, 15, 0, 15));

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(new EmptyBorder(10, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTipo = new JLabel("Tipo de notificación:");
        lblTipo.setFont(new Font("SansSerif", Font.BOLD, 14));

        cbTipo = new JComboBox<>(new String[]{
                "Alerta",
                "Recordatorio",
                "Promoción"
        });
        cbTipo.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JLabel lblCanal = new JLabel("Canal de envío:");
        lblCanal.setFont(new Font("SansSerif", Font.BOLD, 14));

        cbCanal = new JComboBox<>(new String[]{
                "Email",
                "SMS",
                "Push"
        });
        cbCanal.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JLabel lblMensaje = new JLabel("Mensaje:");
        lblMensaje.setFont(new Font("SansSerif", Font.BOLD, 14));

        txtMensaje = new JTextArea(7, 20);
        txtMensaje.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtMensaje.setLineWrap(true);
        txtMensaje.setWrapStyleWord(true);
        txtMensaje.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollMensaje = new JScrollPane(txtMensaje);
        scrollMensaje.setBorder(new LineBorder(new Color(200, 205, 210), 1, true));

        JButton btnEnviar = crearBoton("Enviar", new Color(46, 125, 50), Color.WHITE);
        JButton btnLimpiar = crearBoton("Limpiar", new Color(198, 40, 40), Color.WHITE);
        JButton btnEjemplo = crearBoton("Cargar ejemplo", new Color(25, 118, 210), Color.WHITE);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 5));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.add(btnEnviar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEjemplo);

        JPanel panelResumen = crearPanelResumen();

        gbc.gridx = 0;
        gbc.gridy = 0;
        formulario.add(lblTipo, gbc);

        gbc.gridx = 1;
        formulario.add(cbTipo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formulario.add(lblCanal, gbc);

        gbc.gridx = 1;
        formulario.add(cbCanal, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formulario.add(lblMensaje, gbc);

        gbc.gridx = 1;
        formulario.add(scrollMensaje, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formulario.add(panelBotones, gbc);

        gbc.gridy = 4;
        formulario.add(panelResumen, gbc);

        btnEnviar.addActionListener(e -> enviarNotificacion());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnEjemplo.addActionListener(e -> cargarEjemplo());

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(formulario, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelResumen() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 8, 8));
        panel.setBackground(new Color(248, 250, 252));
        panel.setBorder(BorderFactory.createTitledBorder("Resumen del último envío"));

        lblResumenTipo = new JLabel("Tipo: ---");
        lblResumenCanal = new JLabel("Canal: ---");
        lblResumenHora = new JLabel("Hora: ---");

        lblResumenTipo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblResumenCanal.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblResumenHora.setFont(new Font("SansSerif", Font.PLAIN, 14));

        panel.add(lblResumenTipo);
        panel.add(lblResumenCanal);
        panel.add(lblResumenHora);

        return panel;
    }

    private JPanel crearPanelHistorial() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(new Color(220, 225, 230), 1, true));

        JLabel titulo = new JLabel("Historial de notificaciones");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setBorder(new EmptyBorder(15, 15, 0, 15));

        txtHistorial = new JTextArea();
        txtHistorial.setEditable(false);
        txtHistorial.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtHistorial.setLineWrap(true);
        txtHistorial.setWrapStyleWord(true);
        txtHistorial.setBackground(new Color(250, 251, 252));
        txtHistorial.setBorder(new EmptyBorder(12, 12, 12, 12));

        JScrollPane scroll = new JScrollPane(txtHistorial);
        scroll.setBorder(new EmptyBorder(10, 15, 15, 15));

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPie() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(new EmptyBorder(10, 5, 0, 5));

        lblEstado = new JLabel("Estado: listo para enviar notificaciones.");
        lblEstado.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblEstado.setForeground(new Color(40, 90, 140));

        JLabel nota = new JLabel("Patrón Bridge: Notificación + Canal de envío");
        nota.setFont(new Font("SansSerif", Font.ITALIC, 12));
        nota.setForeground(new Color(100, 100, 100));

        panel.add(lblEstado, BorderLayout.WEST);
        panel.add(nota, BorderLayout.EAST);

        return panel;
    }

    private JButton crearBoton(String texto, Color fondo, Color letra) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
        boton.setBackground(fondo);
        boton.setForeground(letra);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(150, 38));
        return boton;
    }

    private void enviarNotificacion() {
        String tipo = cbTipo.getSelectedItem().toString();
        String canal = cbCanal.getSelectedItem().toString();
        String mensaje = txtMensaje.getText().trim();

        if (mensaje.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debes escribir un mensaje antes de enviarlo.",
                    "Campo vacío",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        CanalEnvio canalEnvio = crearCanal(canal);
        Notificacion notificacion = crearNotificacion(tipo, canalEnvio);

        String resultado = notificacion.enviar(mensaje);

        contadorEnvios++;
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        txtHistorial.append("====================================================\n");
        txtHistorial.append("ENVÍO #" + contadorEnvios + "\n");
        txtHistorial.append("Fecha y hora: " + hora + "\n");
        txtHistorial.append("Tipo: " + tipo + "\n");
        txtHistorial.append("Canal: " + canal + "\n");
        txtHistorial.append("Resultado:\n" + resultado + "\n\n");

        lblEstado.setText("Estado: notificación enviada correctamente.");
        lblResumenTipo.setText("Tipo: " + tipo);
        lblResumenCanal.setText("Canal: " + canal);
        lblResumenHora.setText("Hora: " + hora);

        JOptionPane.showMessageDialog(
                this,
                "La notificación fue enviada correctamente.",
                "Envío exitoso",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void limpiarCampos() {
        txtMensaje.setText("");
        txtHistorial.setText("");
        contadorEnvios = 0;

        lblEstado.setText("Estado: formulario reiniciado.");
        lblResumenTipo.setText("Tipo: ---");
        lblResumenCanal.setText("Canal: ---");
        lblResumenHora.setText("Hora: ---");
    }

    private void cargarEjemplo() {
        cbTipo.setSelectedItem("Alerta");
        cbCanal.setSelectedItem("SMS");
        txtMensaje.setText("Se detectó una temperatura elevada en el servidor principal. Revisar inmediatamente.");
        lblEstado.setText("Estado: ejemplo cargado.");
    }

    private CanalEnvio crearCanal(String canal) {
        switch (canal) {
            case "Email":
                return new CanalEmail();
            case "SMS":
                return new CanalSMS();
            case "Push":
                return new CanalPush();
            default:
                return new CanalEmail();
        }
    }

    private Notificacion crearNotificacion(String tipo, CanalEnvio canal) {
        switch (tipo) {
            case "Alerta":
                return new Alerta(canal);
            case "Recordatorio":
                return new Recordatorio(canal);
            case "Promoción":
                return new Promocion(canal);
            default:
                return new Recordatorio(canal);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SistemaNotificacionesBridge ventana = new SistemaNotificacionesBridge();
            ventana.setVisible(true);
        });
    }
}

/* =========================================================
   PATRÓN BRIDGE
   ========================================================= */

/* IMPLEMENTADOR */
interface CanalEnvio {
    String enviar(String contenido);
}

/* IMPLEMENTACIONES CONCRETAS */
class CanalEmail implements CanalEnvio {
    @Override
    public String enviar(String contenido) {
        return "Destino: correo@empresa.com\n"
                + "Medio: Email\n"
                + "Mensaje enviado:\n"
                + contenido + "\n"
                + "Estado: enviado correctamente por Email.";
    }
}

class CanalSMS implements CanalEnvio {
    @Override
    public String enviar(String contenido) {
        String textoFinal = contenido;

        if (contenido.length() > 160) {
            textoFinal = contenido.substring(0, 157) + "...";
            return "Destino: +57 300 000 0000\n"
                    + "Medio: SMS\n"
                    + "Mensaje enviado:\n"
                    + textoFinal + "\n"
                    + "Nota: el mensaje fue recortado a 160 caracteres.\n"
                    + "Estado: enviado correctamente por SMS.";
        }

        return "Destino: +57 300 000 0000\n"
                + "Medio: SMS\n"
                + "Mensaje enviado:\n"
                + textoFinal + "\n"
                + "Estado: enviado correctamente por SMS.";
    }
}

class CanalPush implements CanalEnvio {
    @Override
    public String enviar(String contenido) {
        return "Aplicación: App Empresarial\n"
                + "Medio: Push\n"
                + "Mensaje enviado:\n"
                + contenido + "\n"
                + "Estado: notificación push mostrada correctamente.";
    }
}

/* ABSTRACCIÓN */
abstract class Notificacion {
    protected CanalEnvio canal;

    public Notificacion(CanalEnvio canal) {
        this.canal = canal;
    }

    public abstract String construirMensaje(String mensajeBase);

    public String enviar(String mensajeBase) {
        String mensajePreparado = construirMensaje(mensajeBase);
        return canal.enviar(mensajePreparado);
    }
}

/* ABSTRACCIONES REFINADAS */
class Alerta extends Notificacion {
    public Alerta(CanalEnvio canal) {
        super(canal);
    }

    @Override
    public String construirMensaje(String mensajeBase) {
        return "[ALERTA URGENTE]\n"
                + mensajeBase.toUpperCase() + "\n"
                + "Prioridad: Alta";
    }
}

class Recordatorio extends Notificacion {
    public Recordatorio(CanalEnvio canal) {
        super(canal);
    }

    @Override
    public String construirMensaje(String mensajeBase) {
        return "[RECORDATORIO]\n"
                + "No olvides: " + mensajeBase + "\n"
                + "Prioridad: Media";
    }
}

class Promocion extends Notificacion {
    public Promocion(CanalEnvio canal) {
        super(canal);
    }

    @Override
    public String construirMensaje(String mensajeBase) {
        return "[PROMOCIÓN]\n"
                + "Aprovecha esta oferta: " + mensajeBase + "\n"
                + "Prioridad: Baja";
    }
}