package edu.seneca.interfaz;

import edu.seneca.ClubDeportivoSeneca;
import edu.seneca.modelo.deportes.Equipo;
import edu.seneca.modelo.instalaciones.Instalacion;
import edu.seneca.modelo.torneos.BonoDescuento;
import edu.seneca.modelo.usuarios.Socio;
import edu.seneca.modelo.usuarios.Usuario;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class VentanaSocio extends VentanaBase {

    private static final String CMD_VER_BONOS = "VER_BONOS";
    private static final String CMD_RESERVAR = "RESERVAR";
    private static final String CMD_INSCRIBIR_EQUIPO = "INSCRIBIR_EQUIPO";
    private static final String CMD_VER_PERFIL = "VER_PERFIL";

    public VentanaSocio(ClubDeportivoSeneca club, Usuario usuario) {
        super(club, usuario);
    }

    @Override
    protected String titulo() {
        return "Socios y participantes";
    }

    @Override
    protected void agregarBotonesMenu() {
        agregarBotonMenu("Consultar torneos", CMD_CONSULTAR_TORNEOS);
        agregarBotonMenu("Ver historial de torneo", CMD_HISTORIAL_TORNEO);
        agregarBotonMenu("Inscribirme en torneo individual", CMD_INSCRIBIR_TORNEO);
        agregarBotonMenu("Inscribir pareja en dobles", CMD_INSCRIBIR_PAREJA);
        agregarBotonMenu("Salirme de un torneo", CMD_SALIR_TORNEO);

        if (usuario instanceof Socio) {
            agregarBotonMenu("Ver mis bonos", CMD_VER_BONOS);
            agregarBotonMenu("Comprar en tienda/cafeteria", CMD_COMPRAR);
            agregarBotonMenu("Reservar instalacion", CMD_RESERVAR);
            agregarBotonMenu("Inscribirme en un equipo", CMD_INSCRIBIR_EQUIPO);
            agregarBotonMenu("Ver mi perfil", CMD_VER_PERFIL);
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
        } else if (CMD_VER_BONOS.equals(comando)) {
            verBonos();
        } else if (CMD_COMPRAR.equals(comando)) {
            comprar();
        } else if (CMD_RESERVAR.equals(comando)) {
            reservar();
        } else if (CMD_INSCRIBIR_EQUIPO.equals(comando)) {
            inscribirmeEnEquipo();
        } else if (CMD_VER_PERFIL.equals(comando)) {
            verPerfil();
        }
    }

    private void verBonos() throws Exception {
        List<BonoDescuento> bonos = club.consultarBonos(usuario.getId());
        String texto = "MIS BONOS DE DESCUENTO\n";
        texto += "--------------------------------------------------\n";
        if (bonos.isEmpty()) {
            texto += "No tiene bonos registrados.\n";
        } else {
            for (BonoDescuento bono : bonos) {
                texto += "  " + bono.getId() + " | $" + bono.getValor()
                        + " | ganado en: " + bono.getTorneoOrigen()
                        + " | " + bono.getEstado() + "\n";
            }
        }
        mostrarTexto(texto);
    }

    private void reservar() throws Exception {
        List<Instalacion> instalaciones = club.getInstalaciones();
        String[] opciones = new String[instalaciones.size()];
        for (int i = 0; i < instalaciones.size(); i++) {
            opciones[i] = instalaciones.get(i).getId();
        }

        JComboBox<String> comboInstalacion = new JComboBox<>(opciones);
        JTextField campoFecha = new JTextField(LocalDate.now().plusDays(1).toString());
        JTextField campoHora = new JTextField("10:00");
        JTextField campoOponente = new JTextField();

        JPanel panel = new JPanel(new GridLayout(4, 2, 6, 6));
        panel.add(new JLabel("Instalacion:"));
        panel.add(comboInstalacion);
        panel.add(new JLabel("Fecha (AAAA-MM-DD):"));
        panel.add(campoFecha);
        panel.add(new JLabel("Hora (HH:MM):"));
        panel.add(campoHora);
        panel.add(new JLabel("ID oponente (opcional):"));
        panel.add(campoOponente);

        int r = JOptionPane.showConfirmDialog(this, panel, "Reservar instalacion", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        String idInstalacion = (String) comboInstalacion.getSelectedItem();
        LocalDate fecha = LocalDate.parse(campoFecha.getText().trim());
        LocalTime hora = LocalTime.parse(campoHora.getText().trim());
        String idOponente = campoOponente.getText().trim();
        if (idOponente.isEmpty()) {
            idOponente = null;
        } else {
            idOponente = idOponente.toUpperCase();
        }

        if (club.procesarReserva(usuario.getId(), idInstalacion, fecha, hora, idOponente)) {
            mostrarTexto("Reserva confirmada en " + idInstalacion + " para el " + fecha + " a las " + hora + ".");
        } else {
            mostrarError("La instalacion esta ocupada o el nivel del oponente no es compatible.");
        }
    }

    private void inscribirmeEnEquipo() throws Exception {
        List<Equipo> equipos = club.getEquipos();
        String[] opciones = new String[equipos.size()];
        for (int i = 0; i < equipos.size(); i++) {
            Equipo eq = equipos.get(i);
            opciones[i] = eq.getId() + " | " + eq.getDeporte() + " " + eq.getCategoria() + " (" + eq.getInscripciones().size() + "/" + eq.getCupoMaximo() + ")";
        }

        JComboBox<String> comboEquipo = new JComboBox<>(opciones);
        JTextField campoPosicion = new JTextField();
        JTextField campoNumero = new JTextField("10");

        JPanel panel = new JPanel(new GridLayout(3, 2, 6, 6));
        panel.add(new JLabel("Equipo:"));
        panel.add(comboEquipo);
        panel.add(new JLabel("Posicion:"));
        panel.add(campoPosicion);
        panel.add(new JLabel("Numero camiseta (1-99):"));
        panel.add(campoNumero);

        int r = JOptionPane.showConfirmDialog(this, panel, "Inscribirme en un equipo", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        Equipo equipo = equipos.get(comboEquipo.getSelectedIndex());
        String posicion = campoPosicion.getText().trim();
        int numero = Integer.parseInt(campoNumero.getText().trim());
        if (numero < 1 || numero > 99) {
            throw new Exception("El numero de camiseta debe estar entre 1 y 99");
        }

        if (club.procesarInscripcion(usuario.getId(), equipo.getId(), posicion, numero)) {
            mostrarTexto("Inscripcion exitosa en el equipo " + equipo.getId() + " como " + posicion + " (#" + numero + ").");
        } else {
            mostrarError("No se pudo inscribir: revise la categoria por edad, el cupo, el numero de camiseta o si ya juega ese deporte en otro equipo.");
        }
    }

    private void verPerfil() {
        Socio socio = (Socio) usuario;
        String texto = "MI PERFIL DE SOCIO\n";
        texto += "--------------------------------------------------\n";
        texto += "Nombre: " + socio.getNombre() + "\n";
        texto += "ID: " + socio.getId() + "\n";
        texto += "Nivel: " + socio.getNivel() + "\n";
        texto += "Edad: " + socio.getEdad() + " anos\n";
        texto += "Puntos de fidelidad: " + socio.getPuntosFidelidad() + "\n";
        texto += "Ranking Tenis: " + socio.getRanking("Tenis") + "\n";
        texto += "Ranking Padel: " + socio.getRanking("Padel") + "\n";
        texto += "Ranking Tenis de mesa: " + socio.getRanking("Tenis de mesa") + "\n";
        texto += "Sanciones: " + socio.getSanciones().size() + "\n";
        if (socio.isBloqueadoProximoPartido()) {
            texto += "Estado: BLOQUEADO para el proximo partido\n";
        } else {
            texto += "Estado: Habilitado\n";
        }
        mostrarTexto(texto);
    }
}
