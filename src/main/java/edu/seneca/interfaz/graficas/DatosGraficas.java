package edu.seneca.interfaz.graficas;

import edu.seneca.ClubDeportivoSeneca;
import edu.seneca.modelo.deportes.Equipo;
import edu.seneca.modelo.deportes.InscripcionEquipo;
import edu.seneca.modelo.deportes.Partido;
import edu.seneca.modelo.deportes.PartidoCompetencia;
import edu.seneca.modelo.deportes.PartidoInterno;
import edu.seneca.modelo.deportes.PartidoPractica;
import edu.seneca.modelo.entrenamiento.RegistroAsistencia;
import edu.seneca.modelo.entrenamiento.SesionEntrenamiento;
import edu.seneca.modelo.estadisticas.EstadisticaBaloncesto;
import edu.seneca.modelo.estadisticas.EstadisticaFutbol;
import edu.seneca.modelo.estadisticas.EstadisticaIndividual;
import edu.seneca.modelo.estadisticas.EstadisticaPartido;
import edu.seneca.modelo.estadisticas.EstadisticaVoleibol;
import edu.seneca.modelo.torneos.Encuentro;
import edu.seneca.modelo.torneos.InscripcionTorneo;
import edu.seneca.modelo.torneos.TipoCupo;
import edu.seneca.modelo.torneos.TipoTorneo;
import edu.seneca.modelo.torneos.Torneo;
import edu.seneca.modelo.usuarios.Entrenador;
import edu.seneca.modelo.usuarios.RegistroRanking;
import edu.seneca.modelo.usuarios.Socio;
import edu.seneca.modelo.usuarios.Usuario;
import edu.seneca.modelo.ventas.ArticuloTienda;
import edu.seneca.modelo.ventas.LineaVenta;
import edu.seneca.modelo.ventas.PagoMensualidad;
import edu.seneca.modelo.ventas.ProductoCafeteria;
import edu.seneca.modelo.ventas.Venta;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatosGraficas {

    public static final String FILTRO_TODAS = "Todas";
    public static final String FILTRO_TORNEO_RECREATIVO = "Torneo Recreativo";
    public static final String FILTRO_TORNEO_COMPETITIVO = "Torneo Competitivo";
    public static final String FILTRO_PARTIDO_COMPETENCIA = "Partido Competencia";
    public static final String FILTRO_PARTIDO_INTERNO = "Partido Interno";
    public static final String FILTRO_PARTIDO_PRACTICA = "Partido Practica";

    private ClubDeportivoSeneca club;

    public DatosGraficas(ClubDeportivoSeneca club) {
        this.club = club;
    }

    public DefaultPieDataset<String> crearDatasetResultadosEquipo(String idEquipo, String filtroCompetencia) {
        int victorias = 0;
        int derrotas = 0;
        int empates = 0;

        for (Partido partido : club.getPartidos()) {
            if (partido instanceof PartidoCompetencia && aceptaFiltro(filtroCompetencia, FILTRO_PARTIDO_COMPETENCIA)) {
                PartidoCompetencia pc = (PartidoCompetencia) partido;
                if (pc.getEquipo() != null && pc.getEquipo().getId().equals(idEquipo)) {
                    int res = compararMarcador(pc.getMarcadorFinal());
                    if (res > 0) {
                        victorias++;
                    } else if (res < 0) {
                        derrotas++;
                    } else if (res == 0 && pc.getMarcadorFinal() != null) {
                        empates++;
                    }
                }
            } else if (partido instanceof PartidoInterno && aceptaFiltro(filtroCompetencia, FILTRO_PARTIDO_INTERNO)) {
                PartidoInterno pi = (PartidoInterno) partido;
                boolean esLocal = pi.getEquipoLocal() != null && pi.getEquipoLocal().getId().equals(idEquipo);
                boolean esVisitante = pi.getEquipoVisitante() != null && pi.getEquipoVisitante().getId().equals(idEquipo);
                if (esLocal || esVisitante) {
                    int res = compararMarcador(pi.getMarcadorFinal());
                    if (esVisitante && !esLocal) {
                        res = -res;
                    }
                    if (res > 0) {
                        victorias++;
                    } else if (res < 0) {
                        derrotas++;
                    } else if (res == 0 && pi.getMarcadorFinal() != null) {
                        empates++;
                    }
                }
            }
        }

        for (Torneo torneo : club.getTorneos()) {
            if (!aceptaTorneo(filtroCompetencia, torneo)) {
                continue;
            }
            for (Encuentro encuentro : torneo.getEncuentros()) {
                if (!encuentro.tieneResultado()) {
                    continue;
                }
                InscripcionTorneo a = encuentro.getParticipanteA();
                InscripcionTorneo b = encuentro.getParticipanteB();
                boolean participa = (a.getEquipo() != null && a.getEquipo().getId().equals(idEquipo))
                        || (b.getEquipo() != null && b.getEquipo().getId().equals(idEquipo));
                if (participa) {
                    if (encuentro.getGanador().getEquipo() != null && encuentro.getGanador().getEquipo().getId().equals(idEquipo)) {
                        victorias++;
                    } else {
                        derrotas++;
                    }
                }
            }
        }

        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        dataset.setValue("Victorias (" + victorias + ")", victorias);
        dataset.setValue("Derrotas (" + derrotas + ")", derrotas);
        dataset.setValue("Empates (" + empates + ")", empates);
        return dataset;
    }

    public DefaultPieDataset<String> crearDatasetResultadosJugador(String idSocio, String filtroCompetencia) {
        int victorias = 0;
        int derrotas = 0;
        int empates = 0;

        for (Torneo torneo : club.getTorneos()) {
            if (!aceptaTorneo(filtroCompetencia, torneo)) {
                continue;
            }
            for (Encuentro encuentro : torneo.getEncuentros()) {
                if (!encuentro.tieneResultado()) {
                    continue;
                }
                boolean enA = contieneSocio(encuentro.getParticipanteA(), idSocio);
                boolean enB = contieneSocio(encuentro.getParticipanteB(), idSocio);
                if (enA || enB) {
                    if (contieneSocio(encuentro.getGanador(), idSocio)) {
                        victorias++;
                    } else {
                        derrotas++;
                    }
                }
            }
        }

        if (aceptaFiltro(filtroCompetencia, FILTRO_PARTIDO_PRACTICA)) {
            for (Partido partido : club.getPartidos()) {
                if (partido instanceof PartidoPractica) {
                    PartidoPractica pp = (PartidoPractica) partido;
                    List<EstadisticaIndividual> stats = pp.getEstadisticas();
                    if (stats.size() == 2) {
                        EstadisticaIndividual s0 = stats.get(0);
                        EstadisticaIndividual s1 = stats.get(1);
                        if (s0.getIdSocio().equals(idSocio) || s1.getIdSocio().equals(idSocio)) {
                            int propios;
                            int rival;
                            if (s0.getIdSocio().equals(idSocio)) {
                                propios = s0.getSetsGanados();
                                rival = s1.getSetsGanados();
                            } else {
                                propios = s1.getSetsGanados();
                                rival = s0.getSetsGanados();
                            }
                            if (propios > rival) {
                                victorias++;
                            } else if (propios < rival) {
                                derrotas++;
                            } else {
                                empates++;
                            }
                        }
                    }
                }
            }
        }

        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        dataset.setValue("Victorias (" + victorias + ")", victorias);
        dataset.setValue("Derrotas (" + derrotas + ")", derrotas);
        dataset.setValue("Empates (" + empates + ")", empates);
        return dataset;
    }

    public DefaultCategoryDataset crearDatasetDesempenoEquipo(String idEquipo, String filtroCompetencia) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Equipo equipo = buscarEquipoSeguro(idEquipo);
        if (equipo == null) {
            return dataset;
        }

        String metrica = nombreMetricaEquipo(equipo.getDeporte());
        Map<String, Integer> acumulado = new HashMap<>();
        for (InscripcionEquipo ins : equipo.getInscripciones()) {
            acumulado.put(ins.getSocio().getId(), 0);
        }

        for (Partido partido : club.getPartidos()) {
            List<EstadisticaPartido> lista = null;
            if (partido instanceof PartidoCompetencia && aceptaFiltro(filtroCompetencia, FILTRO_PARTIDO_COMPETENCIA)) {
                PartidoCompetencia pc = (PartidoCompetencia) partido;
                if (pc.getEquipo() != null && pc.getEquipo().getId().equals(idEquipo)) {
                    lista = pc.getEstadisticas();
                }
            } else if (partido instanceof PartidoInterno && aceptaFiltro(filtroCompetencia, FILTRO_PARTIDO_INTERNO)) {
                PartidoInterno pi = (PartidoInterno) partido;
                boolean participa = (pi.getEquipoLocal() != null && pi.getEquipoLocal().getId().equals(idEquipo))
                        || (pi.getEquipoVisitante() != null && pi.getEquipoVisitante().getId().equals(idEquipo));
                if (participa) {
                    lista = pi.getEstadisticas();
                }
            }

            if (lista != null) {
                for (EstadisticaPartido ep : lista) {
                    if (acumulado.containsKey(ep.getIdSocio())) {
                        int valor = extraerValorMetrica(ep);
                        acumulado.put(ep.getIdSocio(), acumulado.get(ep.getIdSocio()) + valor);
                    }
                }
            }
        }

        for (InscripcionEquipo ins : equipo.getInscripciones()) {
            Socio socio = ins.getSocio();
            dataset.addValue(acumulado.get(socio.getId()), metrica, socio.getNombre());
        }
        return dataset;
    }

    public DefaultCategoryDataset crearDatasetIngresos5Dias(LocalDate fechaInicio) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        LocalDate fechaFin = fechaInicio.plusDays(4);

        for (int i = 0; i < 5; i++) {
            LocalDate dia = fechaInicio.plusDays(i);
            double tiendaNeto = 0;
            double cafeteriaNeto = 0;
            double mensualidadesNeto = 0;

            for (Venta venta : club.getVentas()) {
                if (venta.getFecha().equals(dia)) {
                    for (LineaVenta linea : venta.getLineas()) {
                        double valorSinImpuesto = linea.getProducto().getPrecioBase() * linea.getCantidad();
                        if (linea.getProducto() instanceof ArticuloTienda) {
                            tiendaNeto += valorSinImpuesto;
                        } else if (linea.getProducto() instanceof ProductoCafeteria) {
                            cafeteriaNeto += valorSinImpuesto;
                        }
                    }
                }
            }

            for (PagoMensualidad pago : club.getMensualidades()) {
                if (!pago.getFecha().isBefore(fechaInicio) && !pago.getFecha().isAfter(fechaFin) && pago.getFecha().equals(dia)) {
                    mensualidadesNeto += pago.getValorNeto();
                }
            }

            String etiquetaDia = dia.toString();
            dataset.addValue(tiendaNeto, "Tienda (sin impuestos)", etiquetaDia);
            dataset.addValue(cafeteriaNeto, "Cafeteria (sin impuestos)", etiquetaDia);
            dataset.addValue(mensualidadesNeto, "Mensualidades", etiquetaDia);
        }

        return dataset;
    }

    public DefaultCategoryDataset crearDatasetEvolucionRanking(String idSocio, String disciplina) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Socio socio = buscarSocioSeguro(idSocio);
        if (socio == null) {
            return dataset;
        }

        List<RegistroRanking> historial = new ArrayList<>();
        for (RegistroRanking registro : socio.getHistorialRankings(disciplina)) {
            int pos = 0;
            while (pos < historial.size() && !registro.getFecha().isBefore(historial.get(pos).getFecha())) {
                pos++;
            }
            historial.add(pos, registro);
        }

        int semana = 1;
        for (RegistroRanking registro : historial) {
            String etiqueta = "S" + semana + " (" + registro.getFecha() + ")";
            dataset.addValue(registro.getPuntaje(), socio.getNombre() + " - " + disciplina, etiqueta);
            semana++;
        }
        return dataset;
    }

    public DefaultCategoryDataset crearDatasetAsistenciaEquipo(String idEquipo) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Equipo equipo = buscarEquipoSeguro(idEquipo);
        if (equipo == null) {
            return dataset;
        }

        List<String> miembros = new ArrayList<>();
        for (InscripcionEquipo ins : equipo.getInscripciones()) {
            miembros.add(ins.getSocio().getId());
        }

        List<SesionEntrenamiento> sesiones = new ArrayList<>();
        for (Usuario u : club.getUsuarios()) {
            if (u instanceof Entrenador) {
                for (SesionEntrenamiento sesion : ((Entrenador) u).getSesiones()) {
                    int pos = 0;
                    while (pos < sesiones.size() && !sesion.getFecha().isBefore(sesiones.get(pos).getFecha())) {
                        pos++;
                    }
                    sesiones.add(pos, sesion);
                }
            }
        }

        int numero = 1;
        for (SesionEntrenamiento sesion : sesiones) {
            int asistentes = 0;
            for (RegistroAsistencia reg : sesion.getRegistros()) {
                if (miembros.contains(reg.getSocio().getId()) && !"No asistio".equalsIgnoreCase(reg.getEstado())) {
                    asistentes++;
                }
            }
            if (asistentes > 0) {
                String etiqueta = "Sem " + numero + " (" + sesion.getFecha() + ")";
                dataset.addValue(asistentes, "Asistencia " + idEquipo, etiqueta);
                numero++;
            }
        }
        return dataset;
    }

    public DefaultCategoryDataset crearDatasetOcupacionTorneos(String filtroDeporte, String filtroTipo) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Torneo torneo : club.getTorneos()) {
            if (filtroDeporte != null && !FILTRO_TODAS.equals(filtroDeporte) && !torneo.getDeporte().equalsIgnoreCase(filtroDeporte)) {
                continue;
            }
            if (filtroTipo != null && !FILTRO_TODAS.equals(filtroTipo)) {
                if (FILTRO_TORNEO_RECREATIVO.equals(filtroTipo) && torneo.getTipo() != TipoTorneo.RECREATIVO) {
                    continue;
                }
                if (FILTRO_TORNEO_COMPETITIVO.equals(filtroTipo) && torneo.getTipo() != TipoTorneo.COMPETITIVO) {
                    continue;
                }
            }
            int prefOcupados = torneo.contarOcupados(TipoCupo.PREFERENCIAL);
            int regOcupados = torneo.contarOcupados(TipoCupo.REGULAR);
            int libres = Math.max(0, torneo.getCupos() - prefOcupados - regOcupados);

            String etiqueta = torneo.getId() + " " + torneo.getNombre();
            dataset.addValue(prefOcupados, "Preferenciales ocupados", etiqueta);
            dataset.addValue(regOcupados, "Regulares ocupados", etiqueta);
            dataset.addValue(libres, "Cupos libres", etiqueta);
        }
        return dataset;
    }

    public String nombreMetricaEquipo(String deporte) {
        if ("Futbol".equalsIgnoreCase(deporte)) {
            return "Goles";
        }
        if ("Baloncesto".equalsIgnoreCase(deporte)) {
            return "Puntos";
        }
        if ("Voleibol".equalsIgnoreCase(deporte)) {
            return "Aces";
        }
        return "Desempeno";
    }

    private int extraerValorMetrica(EstadisticaPartido ep) {
        if (ep instanceof EstadisticaFutbol) {
            return ((EstadisticaFutbol) ep).getGoles();
        }
        if (ep instanceof EstadisticaBaloncesto) {
            return ((EstadisticaBaloncesto) ep).getPuntos();
        }
        if (ep instanceof EstadisticaVoleibol) {
            return ((EstadisticaVoleibol) ep).getAces();
        }
        return 0;
    }

    private boolean aceptaFiltro(String filtro, String tipoActual) {
        return filtro == null || FILTRO_TODAS.equals(filtro) || filtro.equals(tipoActual);
    }

    private boolean aceptaTorneo(String filtro, Torneo torneo) {
        if (filtro == null || FILTRO_TODAS.equals(filtro)) {
            return true;
        }
        if (FILTRO_TORNEO_RECREATIVO.equals(filtro)) {
            return torneo.getTipo() == TipoTorneo.RECREATIVO;
        }
        if (FILTRO_TORNEO_COMPETITIVO.equals(filtro)) {
            return torneo.getTipo() == TipoTorneo.COMPETITIVO;
        }
        return false;
    }

    private boolean contieneSocio(InscripcionTorneo ins, String idSocio) {
        if (ins == null) {
            return false;
        }
        for (Usuario u : ins.getParticipantes()) {
            if (u.getId().equals(idSocio)) {
                return true;
            }
        }
        return false;
    }

    private int compararMarcador(String marcador) {
        if (marcador == null || !marcador.contains("-")) {
            return 0;
        }
        String[] partes = marcador.trim().split("-");
        if (partes.length < 2) {
            return 0;
        }
        try {
            int a = Integer.parseInt(partes[0].trim());
            int b = Integer.parseInt(partes[1].trim());
            return Integer.compare(a, b);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private Equipo buscarEquipoSeguro(String idEquipo) {
        for (Equipo eq : club.getEquipos()) {
            if (eq.getId().equals(idEquipo)) {
                return eq;
            }
        }
        return null;
    }

    private Socio buscarSocioSeguro(String idSocio) {
        for (Usuario u : club.getUsuarios()) {
            if (u instanceof Socio && u.getId().equals(idSocio)) {
                return (Socio) u;
            }
        }
        return null;
    }
}
