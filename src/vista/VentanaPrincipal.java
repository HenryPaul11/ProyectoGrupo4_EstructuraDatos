package vista;

import javax.swing.*;
import java.awt.*;
import modelo.Grafo;
import controlador.ControladorLogistico;

public class VentanaPrincipal extends JFrame {
    private JTextArea txtSalida;
    private ControladorLogistico controlador;
    private PanelGrafo panelGrafo;
    private JPanel panelPrincipal;

    public VentanaPrincipal() {
        setTitle("Sistema Logístico Bellman-Ford");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); // Centrar ventana

        mostrarPanelLogin();
    }

    public void mostrarPanelLogin() {
        setContentPane(new PanelLogin(this));
        revalidate();
        repaint();
    }

    // Este método lo llamas desde PanelLogin cuando el login es correcto
    public void mostrarPanelPrincipal() {
        // --- TODO tu código original del constructor aquí ---
        // Este panel reemplazará al login tras autenticación exitosa
        controlador = new ControladorLogistico(new Grafo());

        txtSalida = new JTextArea();
        txtSalida.setEditable(false);
        JScrollPane scrollTexto = new JScrollPane(txtSalida);

        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS));
        panelSuperior.add(new PanelRegistroPuntos(controlador, txtSalida));
        panelSuperior.add(new PanelConfigurarRuta(controlador, txtSalida));

        panelGrafo = new PanelGrafo(controlador.getGrafo());

        JTabbedPane pestañas = new JTabbedPane();
        pestañas.addTab("Resultados Texto", scrollTexto);
        pestañas.addTab("Visualización Gráfica", panelGrafo);

        JButton btnCalcular = new JButton("Calcular Costos de Envío");
        btnCalcular.addActionListener(e -> {
            String ciudadOrigen = JOptionPane.showInputDialog(this, "Ingrese la ciudad origen:");
            if (ciudadOrigen != null && !ciudadOrigen.trim().isEmpty()) {
                controlador.ejecutarBellmanFord(ciudadOrigen.trim());
                txtSalida.append(controlador.obtenerResultados() + "\n");

                panelGrafo.setOrigen(controlador.getGrafo().getVertice(ciudadOrigen.trim()));
                panelGrafo.repaint();
                pestañas.setSelectedComponent(panelGrafo);
            }
        });

        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(pestañas, BorderLayout.CENTER);
        panelPrincipal.add(btnCalcular, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
        revalidate();
        repaint();
    }
}