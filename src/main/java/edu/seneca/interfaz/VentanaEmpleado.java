package edu.seneca.interfaz;

import edu.seneca.ClubDeportivoSeneca;
import edu.seneca.modelo.deportes.Partido;
import edu.seneca.modelo.entrenamiento.SesionEntrenamiento;
import edu.seneca.modelo.instalaciones.Instalacion;
import edu.seneca.modelo.usuarios.Empleado;
import edu.seneca.modelo.usuarios.Entrenador;
import edu.seneca.modelo.usuarios.Fisioterapeuta;
import edu.seneca.modelo.usuarios.Socio;
import edu.seneca.modelo.usuarios.Turno;
import edu.seneca.modelo.usuarios.Usuario;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VentanaEmpleado extends VentanaBase {

    private static final String CMD_VER_TURNOS = "VER_TURNOS";
    private static final String CMD_PLANEAR_SESION = "PLANEAR_SESION";
    private static final String CMD_REGISTRAR_ESTADISTICA = "REGISTRAR_ESTADISTICA";
    private static final String CMD_REGISTRAR_ATENCION = "REGISTRAR_ATENCION";

    public VentanaEmpleado(ClubDeportivoSeneca club, Usuario usuario) {
        super(club, usuario);
    }

    @Override
    protected String titulo() {
        return "Empleados";
    }

    @Override
    protected void agregarBotonesMenu() {
        agregarBotonMenu("Consultar torneos", CMD_CONSULTAR_TORNEOS);
        agregarBotonMenu("Ver historial de torneo", CMD_HISTORIAL_TORNEO);
        agregarBotonMenu("Inscribirme en torneo individual", CMD_INSCRIBIR_TORNEO);
        agregarBotonMenu("Inscribir pareja en dobles", CMD_INSCRIBIR_PAREJA);
        agregarBotonMenu("Salirme de un torneo", CMD_SALIR_TORNEO);
        agregarBotonMenu("Ver mis turnos", CMD_VER_TURNOS);
        agregarBotonMenu("Comprar con descuento", CMD_COMPRAR);

        if (usuario instanceof Entrenador) {
            agregarBotonMenu("Planear sesion entrenamiento", CMD_PLANEAR_SESION);
            agregarBotonMenu("Registrar estadisticas partido", CMD_REGISTRAR_ESTADISTICA);
        }
        if (usuario instanceof Fisioterapeuta) {
            agregarBotonMenu("Registrar atencion a socio", CMD_REGISTRAR_ATENCION);
        }
    }

    @Override
    protected void manejarAccion(String comando) throws Exception {
        if (CMD_CONSULTAR_TORNEOS.equals(comando)) {
            consultarTorneos();
        } else if (CMD_HISTORIAL_TORNEO.equals(comando)) {
            verHistorialTorneo();
        } else if (CMD_INSCRIBIR_TORNEO.equals(comando)) {
            inscribirmeEnTorneo();
        } else if (CMD_INSCRIBIR_PAREJA.equals(comando)) {
            inscribirPareja();
        } else if (CMD_SALIR_TORNEO.equals(comando)) {
            salirmeDeTorneo();
        } else if (CMD_VER_TURNOS.equals(comando)) {
            verTurnos();
        } else if (CMD_COMPRAR.equals(comando)) {
            comprar();
        } else if (CMD_PLANEAR_SESION.equals(comando)) {
            planearSesion();
        } else if (CMD_REGISTRAR_ESTADISTICA.equals(comando)) {
            registrarEstadistica();
        } else if (CMD_REGISTRAR_ATENCION.equals(comando)) {
            registrarAtencion();
        }
    }

    private void verTurnos() {
        Empleado empleado = (Empleado) usuario;
        String texto = "MIS TURNOS ASIGNADOS\n";
        texto += "--------------------------------------------------\n";
        if (empleado.getTurnos().isEmpty()) {
            texto += "No tiene turnos asignados.\n";
        } else {
            for (Turno turno : empleado.getTurnos()) {
                texto += "  " + turno.getDiaSemana() + " de "
                        + turno.getHoraInicio() + " a " + turno.getHoraFin() + "\n";
            }
        }
        mostrarTexto(texto);
    }

    private void planearSesion() throws Exception {
        List<Instalacion> instalaciones = club.getInstalaciones();
        String[] opciones = new String[instalaciones.size()];
        for (int i = 0; i < instalaciones.size(); i++) {
            opciones[i] = instalaciones.get(i).getId();
        }

        JComboBox<String> comboInstalacion = new JComboBox<>(opciones);
        JTextField campoFecha = new JTextField(LocalDate.now().plusDays(1).toString());
        JTextField campoHora = new JTextField("08:00");
        JTextField campoDuracion = new JTextField("90");

        JPanel panel = new JPanel(new GridLayout(4, 2, 6, 6));
        panel.add(new JLabel("Instalacion:"));
        panel.add(comboInstalacion);
        panel.add(new JLabel("Fecha (AAAA-MM-DD):"));
        panel.add(campoFecha);
        panel.add(new JLabel("Hora (HH:MM):"));
        panel.add(campoHora);
        panel.add(new JLabel("Duracion (minutos):"));
        panel.add(campoDuracion);

        int r = JOptionPane.showConfirmDialog(this, panel, "Planear sesion de entrenamiento", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        Instalacion instalacion = club.buscarInstalacion((String) comboInstalacion.getSelectedItem());
        LocalDate fecha = LocalDate.parse(campoFecha.getText().trim());
        LocalTime hora = LocalTime.parse(campoHora.getText().trim());
        int duracion = Integer.parseInt(campoDuracion.getText().trim());
        if (duracion < 15 || duracion > 480) {
            throw new Exception("La duracion debe estar entre 15 y 480 minutos");
        }

        SesionEntrenamiento sesion = ((Entrenador) usuario).planearSesion(fecha, hora, duracion, instalacion);
        mostrarTexto("Sesion planeada correctamente para el " + sesion.getFecha() + " a las " + sesion.getHora() + " en " + instalacion.getId() + ".");
    }

    private void registrarEstadistica() throws Exception {
        List<Partido> partidos = club.getPartidos();
        if (partidos.isEmpty()) {
            throw new Exception("No hay partidos registrados");
        }
        String[] opcionesPartido = new String[partidos.size()];
        for (int i = 0; i < partidos.size(); i++) {
            Partido p = partidos.get(i);
            opcionesPartido[i] = p.getId() + " | " + p.getDeporte();
        }

        List<Socio> socios = new ArrayList<>();
        for (Usuario u : club.getUsuarios()) {
            if (u instanceof Socio) {
                socios.add((Socio) u);
            }
        }
        String[] opcionesSocio = new String[socios.size()];
        for (int i = 0; i < socios.size(); i++) {
            opcionesSocio[i] = socios.get(i).getId() + " - " + socios.get(i).getNombre();
        }

        JComboBox<String> comboPartido = new JComboBox<>(opcionesPartido);
        JComboBox<String> comboSocio = new JComboBox<>(opcionesSocio);
        JTextField campoEstadisticas = new JTextField("goles=1,amarillas=0");

        JPanel panel = new JPanel(new GridLayout(4, 2, 6, 6));
        panel.add(new JLabel("Partido:"));
        panel.add(comboPartido);
        panel.add(new JLabel("Socio:"));
        panel.add(comboSocio);
        panel.add(new JLabel("Datos (clave=valor, ...):"));
        panel.add(campoEstadisticas);
        panel.add(new JLabel("Claves validas:"));
        panel.add(new JLabel("goles, amarillas, rojas, puntos, rebotes, aces, bloqueos, setsGanados, gamesGanados, puntosTotales"));

        int r = JOptionPane.showConfirmDialog(this, panel, "Registrar estadisticas de partido", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        Partido partido = partidos.get(comboPartido.getSelectedIndex());
        Socio socio = socios.get(comboSocio.getSelectedIndex());
        Map<String, Integer> datos = new HashMap<>();
        String texto = campoEstadisticas.getText().trim();
        if (!texto.isEmpty()) {
            String[] pares = texto.split(",");
            for (String par : pares) {
                String[] partes = par.split("=");
                if (partes.length == 2) {
                    datos.put(partes[0].trim(), Integer.parseInt(partes[1].trim()));
                }
            }
        }

        club.registrarEstadistica(partido.getId(), socio.getId(), datos);
        mostrarTexto("Estadisticas registradas para " + socio.getNombre() + " en el partido " + partido.getId() + ".");
    }

    private void registrarAtencion() throws Exception {
        List<Socio> socios = new ArrayList<>();
        for (Usuario u : club.getUsuarios()) {
            if (u instanceof Socio) {
                socios.add((Socio) u);
            }
        }
        String[] opcionesSocio = new String[socios.size()];
        for (int i = 0; i < socios.size(); i++) {
            opcionesSocio[i] = socios.get(i).getId() + " - " + socios.get(i).getNombre();
        }

        JComboBox<String> comboSocio = new JComboBox<>(opcionesSocio);
        JTextField campoDescripcion = new JTextField();
        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.add(new JLabel("Socio:"));
        panel.add(comboSocio);
        panel.add(new JLabel("Descripcion de la atencion:"));
        panel.add(campoDescripcion);

        int r = JOptionPane.showConfirmDialog(this, panel, "Registrar atencion", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        Socio socio = socios.get(comboSocio.getSelectedIndex());
        ((Fisioterapeuta) usuario).registrarAtencion(socio, campoDescripcion.getText().trim());
        mostrarTexto("Atencion registrada para " + socio.getNombre() + ".");
    }
}
