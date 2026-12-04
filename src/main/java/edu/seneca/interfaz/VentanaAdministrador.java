package edu.seneca.interfaz;

import edu.seneca.ClubDeportivoSeneca;
import edu.seneca.interfaz.graficas.VentanaGraficas;
import edu.seneca.modelo.deportes.Equipo;
import edu.seneca.modelo.torneos.Encuentro;
import edu.seneca.modelo.torneos.InscripcionTorneo;
import edu.seneca.modelo.torneos.Modalidad;
import edu.seneca.modelo.torneos.TipoTorneo;
import edu.seneca.modelo.torneos.Torneo;
import edu.seneca.modelo.usuarios.Administrador;
import edu.seneca.modelo.usuarios.Empleado;
import edu.seneca.modelo.usuarios.NivelDeportivo;
import edu.seneca.modelo.usuarios.ParticipanteExterno;
import edu.seneca.modelo.usuarios.Turno;
import edu.seneca.modelo.usuarios.Usuario;
import edu.seneca.modelo.ventas.Producto;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class VentanaAdministrador extends VentanaBase {

    private static final String[] NIVELES = {"PRINCIPIANTE", "INTERMEDIO", "AVANZADO"};
    private static final String[] DIAS = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
    private static final String[] DEPORTES_CONJUNTO = {"Futbol", "Baloncesto", "Voleibol"};
    private static final String[] CATEGORIAS = {"Sub-13", "Sub-15", "Sub-17", "Mayores"};
    private static final String[] DISCIPLINAS = {"Tenis", "Padel", "Tenis de mesa"};

    private static final String CMD_CREAR_TORNEO = "CREAR_TORNEO";
    private static final String CMD_INSCRIBIR_EQUIPO = "INSCRIBIR_EQUIPO";
    private static final String CMD_RETIRAR_EQUIPO = "RETIRAR_EQUIPO";
    private static final String CMD_INICIAR_TORNEO = "INICIAR_TORNEO";
    private static final String CMD_PROGRAMAR_ENCUENTRO = "PROGRAMAR_ENCUENTRO";
    private static final String CMD_REGISTRAR_RESULTADO = "REGISTRAR_RESULTADO";
    private static final String CMD_FINALIZAR_TORNEO = "FINALIZAR_TORNEO";
    private static final String CMD_REGISTRAR_EXTERNO = "REGISTRAR_EXTERNO";
    private static final String CMD_ASIGNAR_TURNO = "ASIGNAR_TURNO";
    private static final String CMD_REPORTE_VENTAS = "REPORTE_VENTAS";
    private static final String CMD_REABASTECER = "REABASTECER";
    private static final String CMD_LISTAR_USUARIOS = "LISTAR_USUARIOS";
    private static final String CMD_GRAFICAS = "GRAFICAS";

    public VentanaAdministrador(ClubDeportivoSeneca club, Usuario usuario) {
        super(club, usuario);
    }

    @Override
    protected String titulo() {
        return "Administrador";
    }

    @Override
    protected void agregarBotonesMenu() {
        agregarBotonMenu("Crear torneo", CMD_CREAR_TORNEO);
        agregarBotonMenu("Consultar torneos", CMD_CONSULTAR_TORNEOS);
        agregarBotonMenu("Ver historial de torneo", CMD_HISTORIAL_TORNEO);
        agregarBotonMenu("Inscribir equipo en torneo", CMD_INSCRIBIR_EQUIPO);
        agregarBotonMenu("Retirar equipo de torneo", CMD_RETIRAR_EQUIPO);
        agregarBotonMenu("Iniciar torneo", CMD_INICIAR_TORNEO);
        agregarBotonMenu("Programar encuentro", CMD_PROGRAMAR_ENCUENTRO);
        agregarBotonMenu("Registrar resultado", CMD_REGISTRAR_RESULTADO);
        agregarBotonMenu("Finalizar torneo", CMD_FINALIZAR_TORNEO);
        agregarBotonMenu("Registrar externo", CMD_REGISTRAR_EXTERNO);
        agregarBotonMenu("Asignar turno a empleado", CMD_ASIGNAR_TURNO);
        agregarBotonMenu("Reporte de ventas", CMD_REPORTE_VENTAS);
        agregarBotonMenu("Reabastecer inventario", CMD_REABASTECER);
        agregarBotonMenu("Listar usuarios y equipos", CMD_LISTAR_USUARIOS);
        agregarBotonMenu("Ver graficas y estadisticas", CMD_GRAFICAS);
    }

    @Override
    protected void manejarAccion(String comando) throws Exception {
        if (CMD_CREAR_TORNEO.equals(comando)) {
            crearTorneo();
        } else if (CMD_CONSULTAR_TORNEOS.equals(comando)) {
            consultarTorneos();
        } else if (CMD_HISTORIAL_TORNEO.equals(comando)) {
            verHistorialTorneo();
        } else if (CMD_INSCRIBIR_EQUIPO.equals(comando)) {
            inscribirEquipo();
        } else if (CMD_RETIRAR_EQUIPO.equals(comando)) {
            retirarEquipo();
        } else if (CMD_INICIAR_TORNEO.equals(comando)) {
            iniciarTorneo();
        } else if (CMD_PROGRAMAR_ENCUENTRO.equals(comando)) {
            programarEncuentro();
        } else if (CMD_REGISTRAR_RESULTADO.equals(comando)) {
            registrarResultado();
        } else if (CMD_FINALIZAR_TORNEO.equals(comando)) {
            finalizarTorneo();
        } else if (CMD_REGISTRAR_EXTERNO.equals(comando)) {
            registrarExterno();
        } else if (CMD_ASIGNAR_TURNO.equals(comando)) {
            asignarTurno();
        } else if (CMD_REPORTE_VENTAS.equals(comando)) {
            reporteVentas();
        } else if (CMD_REABASTECER.equals(comando)) {
            reabastecer();
        } else if (CMD_LISTAR_USUARIOS.equals(comando)) {
            listarUsuariosYEquipos();
        } else if (CMD_GRAFICAS.equals(comando)) {
            new VentanaGraficas(club);
        }
    }

    private void crearTorneo() throws Exception {
        JTextField campoNombre = new JTextField();
        JComboBox<String> comboModalidad = new JComboBox<>(new String[] {"CONJUNTO", "SENCILLOS", "DOBLES"});
        JComboBox<String> comboDeporte = new JComboBox<>(DEPORTES_CONJUNTO);
        JComboBox<String> comboCategoria = new JComboBox<>(CATEGORIAS);
        JComboBox<String> comboTipo = new JComboBox<>(new String[] {"RECREATIVO", "COMPETITIVO"});
        JTextField campoCupos = new JTextField("8");
        JTextField campoFecha = new JTextField(LocalDate.now().plusDays(7).toString());
        JTextField campoTarifa = new JTextField("0");
        JTextField campoPorcentaje = new JTextField("0");
        JTextField campoBono = new JTextField("25000");

        comboModalidad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                comboDeporte.removeAllItems();
                comboCategoria.removeAllItems();
                if ("CONJUNTO".equals(comboModalidad.getSelectedItem())) {
                    for (String d : DEPORTES_CONJUNTO) {
                        comboDeporte.addItem(d);
                    }
                    for (String c : CATEGORIAS) {
                        comboCategoria.addItem(c);
                    }
                } else {
                    for (String d : DISCIPLINAS) {
                        comboDeporte.addItem(d);
                    }
                    for (String n : NIVELES) {
                        comboCategoria.addItem(n);
                    }
                }
            }
        });

        comboTipo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean competitivo = "COMPETITIVO".equals(comboTipo.getSelectedItem());
                campoTarifa.setEnabled(competitivo);
                campoPorcentaje.setEnabled(competitivo);
                campoBono.setEnabled(!competitivo);
                if (competitivo) {
                    campoTarifa.setText("20000");
                    campoPorcentaje.setText("50");
                    campoBono.setText("0");
                } else {
                    campoTarifa.setText("0");
                    campoPorcentaje.setText("0");
                    campoBono.setText("25000");
                }
            }
        });
        campoTarifa.setEnabled(false);
        campoPorcentaje.setEnabled(false);

        JPanel panel = new JPanel(new GridLayout(10, 2, 6, 6));
        panel.add(new JLabel("Nombre:"));
        panel.add(campoNombre);
        panel.add(new JLabel("Modalidad:"));
        panel.add(comboModalidad);
        panel.add(new JLabel("Deporte / Disciplina:"));
        panel.add(comboDeporte);
        panel.add(new JLabel("Categoria / Nivel:"));
        panel.add(comboCategoria);
        panel.add(new JLabel("Tipo:"));
        panel.add(comboTipo);
        panel.add(new JLabel("Numero de cupos:"));
        panel.add(campoCupos);
        panel.add(new JLabel("Fecha (AAAA-MM-DD):"));
        panel.add(campoFecha);
        panel.add(new JLabel("Tarifa (competitivo):"));
        panel.add(campoTarifa);
        panel.add(new JLabel("% Premio (1-100):"));
        panel.add(campoPorcentaje);
        panel.add(new JLabel("Valor bono (recreativo):"));
        panel.add(campoBono);

        int r = JOptionPane.showConfirmDialog(this, panel, "Crear torneo", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        LocalDate fecha = LocalDate.parse(campoFecha.getText().trim());
        if (fecha.isBefore(LocalDate.now())) {
            throw new Exception("La fecha no puede estar en el pasado");
        }

        Modalidad modalidad = Modalidad.valueOf((String) comboModalidad.getSelectedItem());
        TipoTorneo tipo = TipoTorneo.valueOf((String) comboTipo.getSelectedItem());
        int cupos = Integer.parseInt(campoCupos.getText().trim());
        double tarifa = 0;
        double porcentaje = 0;
        double bono = 0;
        if (tipo == TipoTorneo.COMPETITIVO) {
            tarifa = Double.parseDouble(campoTarifa.getText().trim());
            porcentaje = Double.parseDouble(campoPorcentaje.getText().trim());
        } else {
            bono = Double.parseDouble(campoBono.getText().trim());
        }

        Torneo torneo = club.crearTorneo(
                campoNombre.getText().trim(),
                (String) comboDeporte.getSelectedItem(),
                (String) comboCategoria.getSelectedItem(),
                modalidad, tipo, cupos, fecha, tarifa, porcentaje, bono
        );

        mostrarTexto("Torneo " + torneo.getId() + " creado correctamente.\n"
                + resumenTorneo(torneo) + "\n"
                + "Cupos preferenciales: " + torneo.getCuposPreferenciales()
                + " | Regulares: " + torneo.getCuposRegulares());
    }

    private Equipo seleccionarEquipo(String mensaje) {
        List<Equipo> equipos = club.getEquipos();
        if (equipos.isEmpty()) {
            mostrarError("No hay equipos registrados");
            return null;
        }
        String[] opciones = new String[equipos.size()];
        for (int i = 0; i < equipos.size(); i++) {
            Equipo eq = equipos.get(i);
            opciones[i] = eq.getId() + " | " + eq.getDeporte() + " " + eq.getCategoria() + " | habilitados: " + eq.contarHabilitados();
        }
        String elegido = (String) JOptionPane.showInputDialog(this, mensaje, "Seleccionar equipo", JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        if (elegido == null) {
            return null;
        }
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(elegido)) {
                return equipos.get(i);
            }
        }
        return null;
    }

    private void inscribirEquipo() throws Exception {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo:", club.getTorneos());
        if (torneo == null) {
            return;
        }
        Equipo equipo = seleccionarEquipo("Seleccione el equipo a inscribir:");
        if (equipo == null) {
            return;
        }
        InscripcionTorneo ins = club.inscribirEquipoEnTorneo(torneo.getId(), equipo.getId());
        mostrarTexto("Equipo " + equipo.getId() + " inscrito en " + torneo.getNombre() + " (cupo " + ins.getTipoCupo() + ")");
    }

    private void retirarEquipo() throws Exception {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo:", club.getTorneos());
        if (torneo == null) {
            return;
        }
        Equipo equipo = seleccionarEquipo("Seleccione el equipo a retirar:");
        if (equipo == null) {
            return;
        }
        club.retirarEquipoDeTorneo(torneo.getId(), equipo.getId());
        mostrarTexto("Equipo " + equipo.getId() + " retirado de " + torneo.getNombre() + ". Se libero su cupo.");
    }

    private void iniciarTorneo() throws Exception {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo a iniciar:", club.getTorneos());
        if (torneo == null) {
            return;
        }
        club.iniciarTorneo(torneo.getId());
        mostrarTexto("El torneo " + torneo.getNombre() + " esta ahora en curso.\nLos cupos preferenciales vacios quedaron como regulares.");
    }

    private void programarEncuentro() throws Exception {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo:", club.getTorneos());
        if (torneo == null) {
            return;
        }
        if (torneo.getInscripciones().size() < 2) {
            throw new Exception("El torneo no tiene suficientes participantes inscritos");
        }

        String[] participantes = new String[torneo.getInscripciones().size()];
        for (int i = 0; i < torneo.getInscripciones().size(); i++) {
            InscripcionTorneo ins = torneo.getInscripciones().get(i);
            participantes[i] = ins.getIdPrincipal() + " - " + ins.getNombre();
        }

        JComboBox<String> comboA = new JComboBox<>(participantes);
        JComboBox<String> comboB = new JComboBox<>(participantes);
        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.add(new JLabel("Participante A:"));
        panel.add(comboA);
        panel.add(new JLabel("Participante B:"));
        panel.add(comboB);

        int r = JOptionPane.showConfirmDialog(this, panel, "Programar encuentro", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        String idA = torneo.getInscripciones().get(comboA.getSelectedIndex()).getIdPrincipal();
        String idB = torneo.getInscripciones().get(comboB.getSelectedIndex()).getIdPrincipal();
        club.programarEncuentro(torneo.getId(), idA, idB);
        mostrarTexto("Encuentro #" + torneo.getEncuentros().size() + " programado en " + torneo.getNombre() + ": " + idA + " vs " + idB);
    }

    private void registrarResultado() throws Exception {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo:", club.getTorneos());
        if (torneo == null) {
            return;
        }
        if (torneo.getEncuentros().isEmpty()) {
            throw new Exception("El torneo no tiene encuentros programados");
        }

        String[] listaEncuentros = new String[torneo.getEncuentros().size()];
        for (int i = 0; i < torneo.getEncuentros().size(); i++) {
            Encuentro enc = torneo.getEncuentros().get(i);
            listaEncuentros[i] = (i + 1) + ". " + enc.getParticipanteA().getNombre() + " vs " + enc.getParticipanteB().getNombre();
        }

        JComboBox<String> comboEncuentro = new JComboBox<>(listaEncuentros);
        JTextField campoMarcador = new JTextField();
        JComboBox<String> comboGanador = new JComboBox<>();

        cargarGanadores(torneo, comboEncuentro, comboGanador);
        comboEncuentro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarGanadores(torneo, comboEncuentro, comboGanador);
            }
        });

        JPanel panel = new JPanel(new GridLayout(3, 2, 6, 6));
        panel.add(new JLabel("Encuentro:"));
        panel.add(comboEncuentro);
        panel.add(new JLabel("Marcador:"));
        panel.add(campoMarcador);
        panel.add(new JLabel("Ganador:"));
        panel.add(comboGanador);

        int r = JOptionPane.showConfirmDialog(this, panel, "Registrar resultado", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        int numero = comboEncuentro.getSelectedIndex() + 1;
        String ganadorTexto = (String) comboGanador.getSelectedItem();
        String idGanador = ganadorTexto.split(" - ")[0];
        club.registrarResultadoEncuentro(torneo.getId(), numero, campoMarcador.getText().trim(), idGanador);
        mostrarTexto("Resultado registrado para el encuentro #" + numero + " de " + torneo.getNombre());
    }

    private void finalizarTorneo() throws Exception {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo a finalizar:", club.getTorneos());
        if (torneo == null) {
            return;
        }
        if (torneo.getInscripciones().isEmpty()) {
            throw new Exception("El torneo no tiene participantes");
        }
        String[] participantes = new String[torneo.getInscripciones().size()];
        for (int i = 0; i < torneo.getInscripciones().size(); i++) {
            InscripcionTorneo ins = torneo.getInscripciones().get(i);
            participantes[i] = ins.getIdPrincipal() + " - " + ins.getNombre();
        }
        String elegido = (String) JOptionPane.showInputDialog(this, "Seleccione el ganador del torneo:", "Finalizar torneo", JOptionPane.PLAIN_MESSAGE, null, participantes, participantes[0]);
        if (elegido == null) {
            return;
        }
        String idGanador = elegido.split(" - ")[0];
        club.finalizarTorneo(torneo.getId(), idGanador);
        mostrarTexto("Torneo " + torneo.getNombre() + " finalizado.\nPremio: " + torneo.describirPremio());
    }

    private void registrarExterno() throws Exception {
        JTextField campoNombre = new JTextField();
        JTextField campoDocumento = new JTextField();
        JTextField campoNacimiento = new JTextField("2003-01-15");
        JTextField campoLogin = new JTextField();
        JTextField campoPassword = new JTextField();
        JComboBox<String> comboNivel = new JComboBox<>(NIVELES);
        JCheckBox checkEstudiante = new JCheckBox("Es estudiante matriculado en la universidad");

        JPanel panel = new JPanel(new GridLayout(7, 2, 6, 6));
        panel.add(new JLabel("Nombre completo:"));
        panel.add(campoNombre);
        panel.add(new JLabel("Documento:"));
        panel.add(campoDocumento);
        panel.add(new JLabel("Nacimiento (AAAA-MM-DD):"));
        panel.add(campoNacimiento);
        panel.add(new JLabel("Login:"));
        panel.add(campoLogin);
        panel.add(new JLabel("Password:"));
        panel.add(campoPassword);
        panel.add(new JLabel("Nivel deportivo:"));
        panel.add(comboNivel);
        panel.add(new JLabel("Universidad:"));
        panel.add(checkEstudiante);

        int r = JOptionPane.showConfirmDialog(this, panel, "Registrar participante externo", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        ParticipanteExterno externo = club.registrarParticipanteExterno(
                campoNombre.getText().trim(),
                campoDocumento.getText().trim(),
                LocalDate.parse(campoNacimiento.getText().trim()),
                campoLogin.getText().trim(),
                campoPassword.getText(),
                NivelDeportivo.valueOf((String) comboNivel.getSelectedItem()),
                checkEstudiante.isSelected()
        );
        mostrarTexto("Participante externo creado:\nID: " + externo.getId() + "\nNombre: " + externo.getNombre() + "\nLogin: " + externo.getLogin());
    }

    private void asignarTurno() throws Exception {
        List<Empleado> empleados = new ArrayList<>();
        for (Usuario u : club.getUsuarios()) {
            if (u instanceof Empleado && !(u instanceof Administrador)) {
                empleados.add((Empleado) u);
            }
        }
        if (empleados.isEmpty()) {
            throw new Exception("No hay empleados registrados");
        }
        String[] opcionesEmp = new String[empleados.size()];
        for (int i = 0; i < empleados.size(); i++) {
            Empleado emp = empleados.get(i);
            opcionesEmp[i] = emp.getId() + " - " + emp.getNombre() + " (" + emp.getCargo() + ")";
        }

        JComboBox<String> comboEmpleado = new JComboBox<>(opcionesEmp);
        JComboBox<String> comboDia = new JComboBox<>(DIAS);
        JTextField campoInicio = new JTextField("08:00");
        JTextField campoFin = new JTextField("16:00");

        JPanel panel = new JPanel(new GridLayout(4, 2, 6, 6));
        panel.add(new JLabel("Empleado:"));
        panel.add(comboEmpleado);
        panel.add(new JLabel("Dia:"));
        panel.add(comboDia);
        panel.add(new JLabel("Hora inicio (HH:MM):"));
        panel.add(campoInicio);
        panel.add(new JLabel("Hora fin (HH:MM):"));
        panel.add(campoFin);

        int r = JOptionPane.showConfirmDialog(this, panel, "Asignar turno", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        Empleado elegido = empleados.get(comboEmpleado.getSelectedIndex());
        Turno turno = new Turno((String) comboDia.getSelectedItem(), LocalTime.parse(campoInicio.getText().trim()), LocalTime.parse(campoFin.getText().trim()));
        club.asignarTurno(elegido.getId(), turno);
        mostrarTexto("Turno asignado a " + elegido.getNombre() + ": " + turno.getDiaSemana() + " de " + turno.getHoraInicio() + " a " + turno.getHoraFin());
    }

    private void reporteVentas() {
        JTextField campoDesde = new JTextField(LocalDate.now().minusDays(7).toString());
        JTextField campoHasta = new JTextField(LocalDate.now().toString());
        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.add(new JLabel("Desde (AAAA-MM-DD):"));
        panel.add(campoDesde);
        panel.add(new JLabel("Hasta (AAAA-MM-DD):"));
        panel.add(campoHasta);

        int r = JOptionPane.showConfirmDialog(this, panel, "Reporte de ventas", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        LocalDate desde = LocalDate.parse(campoDesde.getText().trim());
        LocalDate hasta = LocalDate.parse(campoHasta.getText().trim());
        String reporte = ((Administrador) usuario).construirReporteVentas(desde, hasta, club.getVentas());
        mostrarTexto(reporte);
    }

    private void reabastecer() throws Exception {
        List<Producto> productos = club.getProductos();
        String[] opciones = new String[productos.size()];
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            opciones[i] = p.getId() + " - " + p.getNombre() + " (stock: " + p.getStock() + ")";
        }

        JComboBox<String> comboProducto = new JComboBox<>(opciones);
        JTextField campoCantidad = new JTextField("10");
        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.add(new JLabel("Producto:"));
        panel.add(comboProducto);
        panel.add(new JLabel("Cantidad a ingresar:"));
        panel.add(campoCantidad);

        int r = JOptionPane.showConfirmDialog(this, panel, "Reabastecer inventario", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) {
            return;
        }

        Producto elegido = productos.get(comboProducto.getSelectedIndex());
        int cantidad = Integer.parseInt(campoCantidad.getText().trim());
        if (cantidad <= 0) {
            throw new Exception("La cantidad debe ser mayor que 0");
        }
        ((Administrador) usuario).reabastecerInventario(elegido.getId(), cantidad, club.getProductos());
        mostrarTexto("Inventario actualizado.\n" + elegido.getId() + " - " + elegido.getNombre() + ": nuevas existencias = " + elegido.getStock());
    }

    private void cargarGanadores(Torneo torneo, JComboBox<String> comboEncuentro, JComboBox<String> comboGanador) {
        comboGanador.removeAllItems();
        Encuentro enc = torneo.getEncuentros().get(comboEncuentro.getSelectedIndex());
        comboGanador.addItem(enc.getParticipanteA().getIdPrincipal() + " - " + enc.getParticipanteA().getNombre());
        comboGanador.addItem(enc.getParticipanteB().getIdPrincipal() + " - " + enc.getParticipanteB().getNombre());
    }

    private void listarUsuariosYEquipos() {
        String texto = "USUARIOS (" + club.getUsuarios().size() + ")\n";
        texto += "--------------------------------------------------\n";
        for (Usuario u : club.getUsuarios()) {
            texto += "  " + u.getId() + " | " + u.getNombre() + " | login: " + u.getLogin() + " | " + u.getClass().getSimpleName() + "\n";
        }
        texto += "\nEQUIPOS (" + club.getEquipos().size() + ")\n";
        texto += "--------------------------------------------------\n";
        for (Equipo eq : club.getEquipos()) {
            String estado = "inactivo";
            if (eq.isActivo()) {
                estado = "activo";
            }
            texto += "  " + eq.getId() + " | " + eq.getDeporte() + " " + eq.getCategoria()
                    + " | habilitados: " + eq.contarHabilitados()
                    + " | ranking: " + eq.getRanking()
                    + " | " + estado + "\n";
        }
        mostrarTexto(texto);
    }
}
