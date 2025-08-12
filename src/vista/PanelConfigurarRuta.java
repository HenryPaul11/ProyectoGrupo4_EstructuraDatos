package vista;

import javax.swing.*;
import java.awt.*;
import controlador.ControladorLogistico;

public class PanelConfigurarRuta extends JPanel {
    private JTextField txtOrigen;
    private JTextField txtDestino;
    private JTextField txtCosto;
    private JCheckBox chkDescuento;
    private JButton btnAgregar;
    private JTextArea txtSalida;
    private ControladorLogistico controlador;

    public PanelConfigurarRuta(ControladorLogistico controlador, JTextArea txtSalida) {
        this.controlador = controlador;
        this.txtSalida = txtSalida;

        setBorder(BorderFactory.createTitledBorder("🛣️ Configurar Ruta de Envío"));
        setLayout(new FlowLayout(FlowLayout.LEFT));

        add(new JLabel("Origen:"));
        txtOrigen = new JTextField(8);
        add(txtOrigen);

        add(new JLabel("Destino:"));
        txtDestino = new JTextField(8);
        add(txtDestino);

        add(new JLabel("Costo:"));
        txtCosto = new JTextField(6);
        add(txtCosto);

        chkDescuento = new JCheckBox("Aplicar descuento");
        add(chkDescuento);

        btnAgregar = new JButton("Agregar Ruta");
        add(btnAgregar);

        btnAgregar.addActionListener(e -> {
            try {
                String origen = txtOrigen.getText().trim();
                String destino = txtDestino.getText().trim();
                int costo = Integer.parseInt(txtCosto.getText());

                // Validar campos obligatorios
                if (origen.isEmpty() || destino.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debe ingresar origen y destino", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (costo < 0) {
                    JOptionPane.showMessageDialog(this, "El costo debe ser un número positivo", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Convertir costo a negativo si se aplica descuento
                if (chkDescuento.isSelected()) {
                    costo = -Math.abs(costo);
                }

                controlador.agregarArista(origen, destino, costo);

                String mensaje = String.format("🚛 Ruta configurada: %s → %s (Costo: $%d%s)\n",
                        origen, destino, Math.abs(costo), (chkDescuento.isSelected() ? " - Descuento aplicado" : ""));
                txtSalida.append(mensaje);

                // Limpiar campos para nueva entrada
                txtOrigen.setText("");
                txtDestino.setText("");
                txtCosto.setText("");
                chkDescuento.setSelected(false);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un costo válido (número entero)", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
