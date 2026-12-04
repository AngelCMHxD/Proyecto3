package edu.seneca.interfaz.graficas;

import edu.seneca.ClubDeportivoSeneca;
import edu.seneca.modelo.deportes.Equipo;
import edu.seneca.modelo.usuarios.Socio;
import edu.seneca.modelo.usuarios.Usuario;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VentanaGraficas extends JFrame implements ActionListener {

    private static final String GRAF_PASTEL_EQUIPO = "Pastel: Resultados de Equipo";
    private static final String GRAF_PASTEL_JUGADOR = "Pastel: Resultados de Jugador";
    private static final String GRAF_BARRAS_DESEMPENO = "Barras: Desempeno por Equipo";
    private static final String GRAF_BARRAS_INGRESOS = "Barras: Ingresos Netos (5 dias)";
    private static final String GRAF_LINEAS_RANKING = "Lineas: Evolucion Ranking";
    private static final String GRAF_LINEAS_ASISTENCIA = "Lineas: Asistencia Entrenamientos";
    private static final String GRAF_COMPLEMENTARIA = "Complementaria: Ocupacion de Torneos";

    private static final String CMD_ACTUALIZAR = "ACTUALIZAR";
    private static final String CMD_CAMBIO_TIPO = "CAMBIO_TIPO";

    private ClubDeportivoSeneca club;
    private DatosGraficas datosGraficas;
    private List<Equipo> equipos;
    private List<Socio> socios;

    private JComboBox<String> comboGrafica;
    private JComboBox<String> comboEquipo;
    private JComboBox<String> comboJugador;
    private JComboBox<String> comboDisciplina;
    private JComboBox<String> comboCompetencia;
    private JTextField campoFechaInicio;
    private JButton botonActualizar;
    private JPanel panelContenedorGrafica;
    private JLabel etiquetaResumen;

    public VentanaGraficas(ClubDeportivoSeneca club) {
        this.club = club;
        this.datosGraficas = new DatosGraficas(club);
        this.equipos = new ArrayList<>(club.getEquipos());
        this.socios = new ArrayList<>();
        for (Usuario u : club.getUsuarios()) {
            if (u instanceof Socio) {
                socios.add((Socio) u);
            }
        }

        setTitle(club.getNombre() + " - Visualizaciones y Graficas");
        setSize(980, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        construirPanelControles();

        panelContenedorGrafica = new JPanel(new BorderLayout());
        panelContenedorGrafica.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        add(panelContenedorGrafica, BorderLayout.CENTER);

        etiquetaResumen = new JLabel("Seleccione una grafica y los filtros deseados.");
        etiquetaResumen.setBorder(BorderFactory.createEmptyBorder(6, 12, 8, 12));
        add(etiquetaResumen, BorderLayout.SOUTH);

        actualizarEstadoFiltros();
        actualizarGrafica();
        setVisible(true);
    }

    private void construirPanelControles() {
        JPanel panelNorte = new JPanel(new GridLayout(2, 1, 4, 4));
        panelNorte.setBorder(BorderFactory.createEmptyBorder(8, 10, 4, 10));

        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        fila1.add(new JLabel("Grafica:"));
        comboGrafica = new JComboBox<>(new String[] {
                GRAF_PASTEL_EQUIPO,
                GRAF_PASTEL_JUGADOR,
                GRAF_BARRAS_DESEMPENO,
                GRAF_BARRAS_INGRESOS,
                GRAF_LINEAS_RANKING,
                GRAF_LINEAS_ASISTENCIA,
                GRAF_COMPLEMENTARIA
        });
        comboGrafica.setActionCommand(CMD_CAMBIO_TIPO);
        comboGrafica.addActionListener(this);
        fila1.add(comboGrafica);

        botonActualizar = new JButton("Actualizar grafica");
        botonActualizar.setActionCommand(CMD_ACTUALIZAR);
        botonActualizar.addActionListener(this);
        fila1.add(botonActualizar);

        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));

        fila2.add(new JLabel("Equipo:"));
        String[] nombresEquipos = new String[equipos.size()];
        for (int i = 0; i < equipos.size(); i++) {
            Equipo eq = equipos.get(i);
            nombresEquipos[i] = eq.getId() + " (" + eq.getDeporte() + ")";
        }
        comboEquipo = new JComboBox<>(nombresEquipos);
        fila2.add(comboEquipo);

        fila2.add(new JLabel("Jugador:"));
        String[] nombresSocios = new String[socios.size()];
        for (int i = 0; i < socios.size(); i++) {
            Socio s = socios.get(i);
            nombresSocios[i] = s.getId() + " - " + s.getNombre();
        }
        comboJugador = new JComboBox<>(nombresSocios);
        fila2.add(comboJugador);

        fila2.add(new JLabel("Deporte:"));
        comboDisciplina = new JComboBox<>(new String[] {"Todas", "Tenis", "Padel", "Tenis de mesa", "Futbol", "Baloncesto", "Voleibol"});
        fila2.add(comboDisciplina);

        fila2.add(new JLabel("Competencia:"));
        comboCompetencia = new JComboBox<>(new String[] {
                DatosGraficas.FILTRO_TODAS,
                DatosGraficas.FILTRO_TORNEO_RECREATIVO,
                DatosGraficas.FILTRO_TORNEO_COMPETITIVO,
                DatosGraficas.FILTRO_PARTIDO_COMPETENCIA,
                DatosGraficas.FILTRO_PARTIDO_INTERNO,
                DatosGraficas.FILTRO_PARTIDO_PRACTICA
        });
        fila2.add(comboCompetencia);

        fila2.add(new JLabel("Inicio 5 dias:"));
        campoFechaInicio = new JTextField(LocalDate.now().minusDays(4).toString(), 9);
        fila2.add(campoFechaInicio);

        panelNorte.add(fila1);
        panelNorte.add(fila2);
        add(panelNorte, BorderLayout.NORTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();
        if (CMD_CAMBIO_TIPO.equals(comando)) {
            actualizarEstadoFiltros();
            actualizarGrafica();
        } else if (CMD_ACTUALIZAR.equals(comando)) {
            actualizarGrafica();
        }
    }

    private void actualizarEstadoFiltros() {
        String tipo = (String) comboGrafica.getSelectedItem();
        comboEquipo.setEnabled(GRAF_PASTEL_EQUIPO.equals(tipo) || GRAF_BARRAS_DESEMPENO.equals(tipo) || GRAF_LINEAS_ASISTENCIA.equals(tipo));
        comboJugador.setEnabled(GRAF_PASTEL_JUGADOR.equals(tipo) || GRAF_LINEAS_RANKING.equals(tipo));
        comboDisciplina.setEnabled(GRAF_LINEAS_RANKING.equals(tipo) || GRAF_COMPLEMENTARIA.equals(tipo));
        comboCompetencia.setEnabled(GRAF_PASTEL_EQUIPO.equals(tipo) || GRAF_PASTEL_JUGADOR.equals(tipo) || GRAF_BARRAS_DESEMPENO.equals(tipo) || GRAF_COMPLEMENTARIA.equals(tipo));
        campoFechaInicio.setEnabled(GRAF_BARRAS_INGRESOS.equals(tipo));

        if (GRAF_LINEAS_RANKING.equals(tipo) && "Todas".equals(comboDisciplina.getSelectedItem())) {
            comboDisciplina.setSelectedItem("Tenis");
        }
    }

    private void actualizarGrafica() {
        String tipo = (String) comboGrafica.getSelectedItem();
        JFreeChart chart = null;

        try {
            if (GRAF_PASTEL_EQUIPO.equals(tipo)) {
                Equipo eq = equipos.get(comboEquipo.getSelectedIndex());
                String comp = (String) comboCompetencia.getSelectedItem();
                DefaultPieDataset<String> ds = datosGraficas.crearDatasetResultadosEquipo(eq.getId(), comp);
                chart = ChartFactory.createPieChart("Distribucion de resultados - " + eq.getId() + " (" + comp + ")", ds, true, true, false);
                etiquetaResumen.setText("Resultados del equipo " + eq.getId() + " con filtro: " + comp);
            } else if (GRAF_PASTEL_JUGADOR.equals(tipo)) {
                Socio socio = socios.get(comboJugador.getSelectedIndex());
                String comp = (String) comboCompetencia.getSelectedItem();
                DefaultPieDataset<String> ds = datosGraficas.crearDatasetResultadosJugador(socio.getId(), comp);
                chart = ChartFactory.createPieChart("Distribucion de resultados - " + socio.getNombre() + " (" + comp + ")", ds, true, true, false);
                etiquetaResumen.setText("Resultados del jugador " + socio.getNombre() + " con filtro: " + comp);
            } else if (GRAF_BARRAS_DESEMPENO.equals(tipo)) {
                Equipo eq = equipos.get(comboEquipo.getSelectedIndex());
                String comp = (String) comboCompetencia.getSelectedItem();
                String metrica = datosGraficas.nombreMetricaEquipo(eq.getDeporte());
                DefaultCategoryDataset ds = datosGraficas.crearDatasetDesempenoEquipo(eq.getId(), comp);
                chart = ChartFactory.createBarChart("Desempeno (" + metrica + ") - " + eq.getId(), "Jugador", metrica, ds, PlotOrientation.VERTICAL, true, true, false);
                etiquetaResumen.setText("Comparacion de " + metrica + " entre jugadores de " + eq.getId() + " (" + comp + ")");
            } else if (GRAF_BARRAS_INGRESOS.equals(tipo)) {
                LocalDate fechaInicio = LocalDate.parse(campoFechaInicio.getText().trim());
                DefaultCategoryDataset ds = datosGraficas.crearDatasetIngresos5Dias(fechaInicio);
                chart = ChartFactory.createBarChart("Ingresos netos sin impuestos (" + fechaInicio + " a " + fechaInicio.plusDays(4) + ")", "Dia", "Valor neto ($)", ds, PlotOrientation.VERTICAL, true, true, false);
                etiquetaResumen.setText("Ingresos netos diarios discriminados entre Tienda, Cafeteria y Mensualidades.");
            } else if (GRAF_LINEAS_RANKING.equals(tipo)) {
                Socio socio = socios.get(comboJugador.getSelectedIndex());
                String disciplina = (String) comboDisciplina.getSelectedItem();
                DefaultCategoryDataset ds = datosGraficas.crearDatasetEvolucionRanking(socio.getId(), disciplina);
                chart = ChartFactory.createLineChart("Evolucion de ranking - " + socio.getNombre() + " (" + disciplina + ")", "Semana", "Puntaje", ds, PlotOrientation.VERTICAL, true, true, false);
                etiquetaResumen.setText("Evolucion del puntaje de ranking de " + socio.getNombre() + " en " + disciplina);
            } else if (GRAF_LINEAS_ASISTENCIA.equals(tipo)) {
                Equipo eq = equipos.get(comboEquipo.getSelectedIndex());
                DefaultCategoryDataset ds = datosGraficas.crearDatasetAsistenciaEquipo(eq.getId());
                chart = ChartFactory.createLineChart("Asistencia a entrenamientos - " + eq.getId(), "Sesion / Semana", "Jugadores asistentes", ds, PlotOrientation.VERTICAL, true, true, false);
                etiquetaResumen.setText("Evolucion de asistencia a entrenamientos del equipo " + eq.getId());
            } else if (GRAF_COMPLEMENTARIA.equals(tipo)) {
                String deporte = (String) comboDisciplina.getSelectedItem();
                String comp = (String) comboCompetencia.getSelectedItem();
                DefaultCategoryDataset ds = datosGraficas.crearDatasetOcupacionTorneos(deporte, comp);
                chart = ChartFactory.createBarChart("Ocupacion de cupos por torneo", "Torneo", "Cantidad de cupos", ds, PlotOrientation.VERTICAL, true, true, false);
                etiquetaResumen.setText("Grafica complementaria: ocupacion preferencial, regular y cupos libres por torneo.");
            }

            panelContenedorGrafica.removeAll();
            if (chart != null) {
                panelContenedorGrafica.add(new ChartPanel(chart), BorderLayout.CENTER);
            }
            panelContenedorGrafica.revalidate();
            panelContenedorGrafica.repaint();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al generar la grafica: " + ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }
}
