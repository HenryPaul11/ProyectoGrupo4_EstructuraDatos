package vista;

import javax.swing.*;
import java.awt.*;
import controlador.ControladorLogistico;

public class PanelRegistroPuntos extends JPanel {
    private JTextField txtNombreCiudad;
    private JButton btnAgregar;
    private JTextArea txtSalida;
    private ControladorLogistico controlador;

    public PanelRegistroPuntos(ControladorLogistico controlador, JTextArea txtSalida) {
        this.controlador = controlador;
        this.txtSalida = txtSalida;

        setBorder(BorderFactory.createTitledBorder("🏙️ Agregar Ciudad"));
        setLayout(new FlowLayout(FlowLayout.LEFT));

        add(new JLabel("Nombre Ciudad:"));
        txtNombreCiudad = new JTextField(10);
        add(txtNombreCiudad);

        btnAgregar = new JButton("Agregar Centro");
        add(btnAgregar);

        btnAgregar.addActionListener(e -> {
            String nombre = txtNombreCiudad.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el nombre de la ciudad", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            controlador.agregarVertice(nombre);
            txtSalida.append("✅ Centro de distribución agregado: " + nombre + "\n");
            txtNombreCiudad.setText("");
        });
    }
}

