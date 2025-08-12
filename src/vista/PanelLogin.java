package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class PanelLogin extends JPanel {
    private JTextField usuarioField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private Map<String, String> usuarios;
    private VentanaPrincipal ventanaPrincipal;

    public PanelLogin(VentanaPrincipal ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
        setLayout(new GridBagLayout());
        cargarUsuarios();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Usuario:"), gbc);
        gbc.gridx = 1;
        usuarioField = new JTextField(15);
        add(usuarioField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        add(passwordField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        loginButton = new JButton("Ingresar");
        add(loginButton, gbc);

        loginButton.addActionListener(e -> autenticar());
    }

    private void cargarUsuarios() {
        usuarios = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("usuarios.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 2)
                    usuarios.put(partes[0].trim(), partes[1].trim());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudo leer usuarios.txt", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void autenticar() {
        String usuario = usuarioField.getText().trim();
        String pass = new String(passwordField.getPassword()).trim();

        if (usuarios.containsKey(usuario) && usuarios.get(usuario).equals(pass)) {
            JOptionPane.showMessageDialog(this, "¡Bienvenido, " + usuario + "!");
            ventanaPrincipal.mostrarPanelPrincipal();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}