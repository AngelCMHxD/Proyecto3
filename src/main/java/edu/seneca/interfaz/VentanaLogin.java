package edu.seneca.interfaz;

import edu.seneca.ClubDeportivoSeneca;
import edu.seneca.modelo.usuarios.Administrador;
import edu.seneca.modelo.usuarios.Empleado;
import edu.seneca.modelo.usuarios.ParticipanteExterno;
import edu.seneca.modelo.usuarios.Socio;
import edu.seneca.modelo.usuarios.Usuario;
import edu.seneca.persistencia.PersistenciaClub;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaLogin extends JFrame implements ActionListener {

    private static final String COMANDO_INGRESAR = "INGRESAR";
    private static final String COMANDO_SALIR = "SALIR";

    private ClubDeportivoSeneca club;
    private JTextField campoLogin;
    private JPasswordField campoPassword;
    private JButton botonIngresar;
    private JButton botonSalir;

    public VentanaLogin() {
        try {
            club = PersistenciaClub.cargarOCrear();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No se pudieron cargar los datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        setTitle(club.getNombre() + " - Inicio de sesion");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 220);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel etiquetaTitulo = new JLabel(club.getNombre(), JLabel.CENTER);
        etiquetaTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        etiquetaTitulo.setBorder(BorderFactory.createEmptyBorder(12, 10, 4, 10));
        add(etiquetaTitulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(new GridLayout(2, 2, 8, 8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panelCampos.add(new JLabel("Login:"));
        campoLogin = new JTextField();
        campoLogin.setActionCommand(COMANDO_INGRESAR);
        campoLogin.addActionListener(this);
        panelCampos.add(campoLogin);

        panelCampos.add(new JLabel("Password:"));
        campoPassword = new JPasswordField();
        campoPassword.setActionCommand(COMANDO_INGRESAR);
        campoPassword.addActionListener(this);
        panelCampos.add(campoPassword);
        add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        botonIngresar = new JButton("Ingresar");
        botonIngresar.setActionCommand(COMANDO_INGRESAR);
        botonIngresar.addActionListener(this);
        panelBotones.add(botonIngresar);

        botonSalir = new JButton("Salir");
        botonSalir.setActionCommand(COMANDO_SALIR);
        botonSalir.addActionListener(this);
        panelBotones.add(botonSalir);
        add(panelBotones, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();
        if (COMANDO_INGRESAR.equals(comando)) {
            iniciarSesion();
        } else if (COMANDO_SALIR.equals(comando)) {
            dispose();
            System.exit(0);
        }
    }

    private void iniciarSesion() {
        String login = campoLogin.getText().trim();
        String password = new String(campoPassword.getPassword());

        try {
            Usuario usuario = club.autenticar(login, password);
            abrirVentanaSegunRol(usuario);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Acceso denegado", JOptionPane.WARNING_MESSAGE);
            campoPassword.setText("");
        }
    }

    private void abrirVentanaSegunRol(Usuario usuario) {
        if (usuario instanceof Administrador) {
            new VentanaAdministrador(club, usuario);
        } else if (usuario instanceof Socio || usuario instanceof ParticipanteExterno) {
            new VentanaSocio(club, usuario);
        } else if (usuario instanceof Empleado) {
            new VentanaEmpleado(club, usuario);
        } else {
            JOptionPane.showMessageDialog(this, "Rol de usuario no soportado", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new VentanaLogin();
    }
}
