package edu.seneca.persistencia;

import edu.seneca.ClubDeportivoSeneca;
import edu.seneca.modelo.deportes.Competencia;
import edu.seneca.modelo.deportes.Equipo;
import edu.seneca.modelo.deportes.PartidoCompetencia;
import edu.seneca.modelo.deportes.PartidoInterno;
import edu.seneca.modelo.deportes.PartidoPractica;
import edu.seneca.modelo.entrenamiento.RegistroAsistencia;
import edu.seneca.modelo.entrenamiento.SesionEntrenamiento;
import edu.seneca.modelo.instalaciones.Instalacion;
import edu.seneca.modelo.torneos.Modalidad;
import edu.seneca.modelo.torneos.TipoTorneo;
import edu.seneca.modelo.torneos.Torneo;
import edu.seneca.modelo.usuarios.Administrador;
import edu.seneca.modelo.usuarios.Entrenador;
import edu.seneca.modelo.usuarios.Fisioterapeuta;
import edu.seneca.modelo.usuarios.NivelDeportivo;
import edu.seneca.modelo.usuarios.Socio;
import edu.seneca.modelo.usuarios.Turno;
import edu.seneca.modelo.ventas.ArticuloTienda;
import edu.seneca.modelo.ventas.Bebida;
import edu.seneca.modelo.ventas.LineaVenta;
import edu.seneca.modelo.ventas.Producto;
import edu.seneca.modelo.ventas.Snack;
import edu.seneca.modelo.ventas.TipoUbicacion;
import edu.seneca.modelo.ventas.Venta;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GeneradorDatosPrueba {

    public static void generar() throws Exception {
        PersistenciaClub.guardar(crearClub());
    }

    public static ClubDeportivoSeneca crearClub() throws Exception {
        ClubDeportivoSeneca club = new ClubDeportivoSeneca("Club Deportivo Seneca");
        agregarUsuarios(club);
        agregarInstalaciones(club);
        agregarProductos(club);
        agregarDeportes(club);
        agregarActividad(club);
        agregarTorneos(club);
        agregarDatosGraficas(club);
        return club;
    }

    private static void agregarUsuarios(ClubDeportivoSeneca club) {
        club.agregarUsuario(new Socio("S1", "Laura Gomez", "laura", "laura123", NivelDeportivo.INTERMEDIO, LocalDate.of(2012, 5, 10)));
        club.agregarUsuario(new Socio("S2", "Mateo Rojas", "mateo", "mateo123", NivelDeportivo.AVANZADO, LocalDate.of(2003, 2, 21)));
        club.agregarUsuario(new Socio("S3", "Sofia Herrera", "sofia", "sofia123", NivelDeportivo.PRINCIPIANTE, LocalDate.of(2004, 9, 3)));
        club.agregarUsuario(new Socio("S4", "Daniel Castro", "daniel", "daniel123", NivelDeportivo.INTERMEDIO, LocalDate.of(2002, 11, 15)));
        club.agregarUsuario(new Socio("S5", "Valentina Ruiz", "valentina", "valentina123", NivelDeportivo.AVANZADO, LocalDate.of(2001, 7, 28)));

        Entrenador carlos = new Entrenador("E1", "Carlos Mejia", "carlos", "carlos123");
        Entrenador paula = new Entrenador("E2", "Paula Torres", "paula", "paula123");
        Fisioterapeuta andres = new Fisioterapeuta("E3", "Andres Pardo", "andres", "andres123");
        String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes"};
        for (String dia : dias) {
            carlos.agregarTurno(new Turno(dia, LocalTime.of(6, 0), LocalTime.of(14, 0)));
            paula.agregarTurno(new Turno(dia, LocalTime.of(12, 0), LocalTime.of(20, 0)));
            andres.agregarTurno(new Turno(dia, LocalTime.of(8, 0), LocalTime.of(16, 0)));
        }
        club.agregarUsuario(carlos);
        club.agregarUsuario(paula);
        club.agregarUsuario(andres);
        club.agregarUsuario(new Administrador("A1", "Marta Leon", "admin", "admin123"));
    }

    private static void agregarInstalaciones(ClubDeportivoSeneca club) {
        club.agregarInstalacion(new Instalacion("TEN-1", "Tenis", 4));
        club.agregarInstalacion(new Instalacion("TEN-2", "Tenis", 4));
        club.agregarInstalacion(new Instalacion("PAD-1", "Padel", 4));
        club.agregarInstalacion(new Instalacion("MESA-1", "Tenis de mesa", 4));
    }

    private static void agregarProductos(ClubDeportivoSeneca club) {
        club.agregarProducto(new ArticuloTienda("P1", "Raqueta de tenis", 250000, 8, "Tenis"));
        club.agregarProducto(new ArticuloTienda("P2", "Balon de futbol", 120000, 15, "Futbol"));
        club.agregarProducto(new ArticuloTienda("P3", "Uniforme de baloncesto", 90000, 20, "Baloncesto"));
        club.agregarProducto(new ArticuloTienda("P4", "Tubo de pelotas de padel", 35000, 0, "Padel"));
        club.agregarProducto(new Bebida("P5", "Cafe", 4000, 50, true));
        club.agregarProducto(new Bebida("P6", "Agua", 3000, 60, false));
        club.agregarProducto(new Bebida("P7", "Jugo de naranja", 6000, 25, false));
        List<String> alergenosBarra = new ArrayList<>();
        alergenosBarra.add("mani");
        club.agregarProducto(new Snack("P8", "Barra de mani", 5000, 40, alergenosBarra));

        List<String> alergenosGalletas = new ArrayList<>();
        alergenosGalletas.add("gluten");
        alergenosGalletas.add("lacteos");
        club.agregarProducto(new Snack("P9", "Galletas de avena", 4500, 40, alergenosGalletas));
    }

    private static void agregarDeportes(ClubDeportivoSeneca club) throws Exception {
        club.agregarEquipo(new Equipo("FUT-SUB15", "Futbol", "Sub-15", 22));
        club.agregarEquipo(new Equipo("FUT-MAY", "Futbol", "Mayores", 22));
        club.agregarEquipo(new Equipo("BAL-MAY", "Baloncesto", "Mayores", 12));
        club.agregarEquipo(new Equipo("VOL-MAY", "Voleibol", "Mayores", 14));

        Competencia cerros = new Competencia("Torneo de los Cerros", "Universidades de Bogota", "Liga", "Futbol", "Mayores");
        Competencia ascun = new Competencia("ASCUN Baloncesto", "ASCUN", "Grupos y eliminacion", "Baloncesto", "Mayores");
        cerros.inscribirEquipo(club.buscarEquipo("FUT-MAY"));
        ascun.inscribirEquipo(club.buscarEquipo("BAL-MAY"));
        club.agregarCompetencia(cerros);
        club.agregarCompetencia(ascun);
    }

    private static void agregarActividad(ClubDeportivoSeneca club) throws Exception {
        club.procesarInscripcion("S1", "FUT-SUB15", "Mediocampista", 8);
        club.procesarInscripcion("S2", "FUT-MAY", "Delantero", 9);
        club.procesarInscripcion("S4", "FUT-MAY", "Portero", 1);
        club.procesarInscripcion("S2", "BAL-MAY", "Base", 5);
        club.procesarInscripcion("S5", "VOL-MAY", "Armadora", 3);

        LocalDate fecha = LocalDate.of(2026, 10, 24);
        club.procesarReserva("S2", "TEN-1", fecha, LocalTime.of(9, 0), "S5");
        club.procesarReserva("S4", "PAD-1", fecha, LocalTime.of(16, 0), null);

        PartidoInterno interno = new PartidoInterno("PI-1", LocalDate.of(2026, 10, 10), "Futbol", club.buscarEquipo("FUT-MAY"), club.buscarEquipo("FUT-MAY"));
        interno.registrarResultado("2-1");
        club.agregarPartido(interno);
        Map<String, Integer> datosFutbol = new HashMap<>();
        datosFutbol.put("goles", 2);
        datosFutbol.put("amarillas", 1);
        club.registrarEstadistica("PI-1", "S2", datosFutbol);

        PartidoCompetencia partidoAscun = new PartidoCompetencia("PC-1", LocalDate.of(2026, 10, 12), "Baloncesto", club.buscarEquipo("BAL-MAY"), "Universidad Nacional", "Coliseo El Salitre");
        partidoAscun.registrarResultado("78-71");
        club.buscarCompetencia("ASCUN Baloncesto").registrarPartido(partidoAscun);
        club.agregarPartido(partidoAscun);
        Map<String, Integer> datosBaloncesto = new HashMap<>();
        datosBaloncesto.put("puntos", 21);
        datosBaloncesto.put("rebotes", 6);
        club.registrarEstadistica("PC-1", "S2", datosBaloncesto);

        PartidoPractica practica = new PartidoPractica("PP-1", fecha, "Tenis", club.getReservas().get(0));
        club.agregarPartido(practica);
        Map<String, Integer> datosMateo = new HashMap<>();
        datosMateo.put("setsGanados", 2);
        datosMateo.put("gamesGanados", 12);
        club.registrarEstadistica("PP-1", "S2", datosMateo);

        Map<String, Integer> datosValentina = new HashMap<>();
        datosValentina.put("setsGanados", 1);
        datosValentina.put("gamesGanados", 9);
        club.registrarEstadistica("PP-1", "S5", datosValentina);

        Entrenador carlos = (Entrenador) club.buscarUsuario("E1");
        SesionEntrenamiento sesion = carlos.planearSesion(LocalDate.of(2026, 10, 20), LocalTime.of(7, 0), 90, club.buscarInstalacion("TEN-2"));
        sesion.registrarAsistencia(new RegistroAsistencia(club.buscarSocio("S2"), "Asistio", 4, "Buen saque"));
        sesion.registrarAsistencia(new RegistroAsistencia(club.buscarSocio("S5"), "Llego tarde", 3, null));

        List<String> carritoLaura = new ArrayList<>();
        carritoLaura.add("P2");
        carritoLaura.add("P6");
        carritoLaura.add("P6");
        club.procesarVenta("S1", carritoLaura, "Tarjeta", TipoUbicacion.CAFETERIA);

        List<String> carritoPaula = new ArrayList<>();
        carritoPaula.add("P5");
        carritoPaula.add("P9");
        club.procesarVenta("E2", carritoPaula, "Efectivo", TipoUbicacion.CAFETERIA);
    }

    private static void agregarTorneos(ClubDeportivoSeneca club) throws Exception {
        club.buscarSocio("S1").actualizarRanking("Tenis", 1500);
        club.buscarSocio("S2").actualizarRanking("Tenis", 1800);
        club.buscarSocio("S4").actualizarRanking("Tenis", 1400);
        club.buscarSocio("S5").actualizarRanking("Tenis", 1700);

        club.agregarEquipo(new Equipo("FUT-MAY-B", "Futbol", "Mayores", 22));
        String[] nombres = {"Felipe Mora", "Julian Rios", "Nicolas Vega", "Samuel Ortiz", "David Pena", "Juan Salazar", "Miguel Cano", "Pablo Nieto", "Sergio Luna", "Esteban Gil", "Oscar Duarte", "Ivan Bernal"};

        for (int i = 0; i < nombres.length; i++) {
            String id = "S" + (i + 6);
            String login = nombres[i].split(" ")[0].toLowerCase();
            club.agregarUsuario(new Socio(id, nombres[i], login, login + "123", NivelDeportivo.INTERMEDIO, LocalDate.of(2000 + i % 5, 3, 12)));

            if (i < 5) {
                club.procesarInscripcion(id, "FUT-MAY", "Campo", 10 + i);
            } else {
                club.procesarInscripcion(id, "FUT-MAY-B", "Campo", 10 + i);
            }
        }

        club.buscarEquipo("FUT-MAY").setRanking(1200);
        club.buscarEquipo("FUT-MAY-B").setRanking(1100);

        Torneo copa = club.crearTorneo("Copa tenis avanzado", "Tenis", "Avanzado", Modalidad.SENCILLOS, TipoTorneo.RECREATIVO, 4, LocalDate.of(2026, 11, 7), 0, 0, 30000);
        club.inscribirEnTorneo(copa.getId(), "S2", true);
        club.inscribirEnTorneo(copa.getId(), "S5", true);
        club.iniciarTorneo(copa.getId());
        club.programarEncuentro(copa.getId(), "S2", "S5");
        club.registrarResultadoEncuentro(copa.getId(), 1, "6-4 7-5", "S2");
        club.finalizarTorneo(copa.getId(), "S2");

        Torneo abierto = club.crearTorneo("Abierto tenis intermedio", "Tenis", "Intermedio", Modalidad.SENCILLOS, TipoTorneo.COMPETITIVO, 8, LocalDate.of(2026, 11, 21), 20000, 50, 0);
        club.inscribirEnTorneo(abierto.getId(), "S1", true);
        club.inscribirEnTorneo(abierto.getId(), "S4", true);
        club.inscribirEnTorneo(abierto.getId(), "E1", true);
        club.iniciarTorneo(abierto.getId());
        club.programarEncuentro(abierto.getId(), "S1", "S4");

        Torneo futbol = club.crearTorneo("Mini-campeonato de futbol", "Futbol", "Mayores", Modalidad.CONJUNTO, TipoTorneo.RECREATIVO, 8, LocalDate.of(2026, 12, 12), 0, 0, 25000);
        club.inscribirEquipoEnTorneo(futbol.getId(), "FUT-MAY");
        club.crearTorneo("Dobles de padel", "Padel", "Intermedio", Modalidad.DOBLES, TipoTorneo.COMPETITIVO, 6, LocalDate.of(2026, 12, 5), 15000, 60, 0);
        club.crearTorneo("Festival de tenis de mesa", "Tenis de mesa", "Intermedio", Modalidad.SENCILLOS, TipoTorneo.RECREATIVO, 10, LocalDate.of(2026, 12, 19), 0, 0, 20000);
    }

    private static void agregarDatosGraficas(ClubDeportivoSeneca club) throws Exception {
        Equipo futMay = club.buscarEquipo("FUT-MAY");
        Equipo futMayB = club.buscarEquipo("FUT-MAY-B");
        Equipo balMay = club.buscarEquipo("BAL-MAY");
        Equipo volMay = club.buscarEquipo("VOL-MAY");

        club.procesarInscripcion("S4", "BAL-MAY", "Alero", 11);
        club.procesarInscripcion("S6", "BAL-MAY", "Escolta", 7);
        club.procesarInscripcion("S2", "VOL-MAY", "Rematador", 4);
        club.procesarInscripcion("S4", "VOL-MAY", "Libero", 12);

        PartidoCompetencia pcFut1 = new PartidoCompetencia("PC-2", LocalDate.of(2026, 10, 15), "Futbol", futMay, "Universidad Javeriana", "Cancha Norte");
        pcFut1.registrarResultado("3-1");
        club.agregarPartido(pcFut1);
        registrarDato(club, "PC-2", "S2", "goles", 2);
        registrarDato(club, "PC-2", "S6", "goles", 1);

        PartidoCompetencia pcFut2 = new PartidoCompetencia("PC-3", LocalDate.of(2026, 10, 22), "Futbol", futMay, "Universidad Rosario", "Cancha Norte");
        pcFut2.registrarResultado("1-1");
        club.agregarPartido(pcFut2);
        registrarDato(club, "PC-3", "S7", "goles", 1);

        PartidoCompetencia pcFut3 = new PartidoCompetencia("PC-4", LocalDate.of(2026, 10, 29), "Futbol", futMay, "Universidad Nacional", "Cancha Sur");
        pcFut3.registrarResultado("0-2");
        club.agregarPartido(pcFut3);

        PartidoInterno piFut = new PartidoInterno("PI-2", LocalDate.of(2026, 11, 2), "Futbol", futMay, futMayB);
        piFut.registrarResultado("4-2");
        club.agregarPartido(piFut);
        registrarDato(club, "PI-2", "S2", "goles", 1);
        registrarDato(club, "PI-2", "S6", "goles", 2);
        registrarDato(club, "PI-2", "S8", "goles", 1);

        PartidoCompetencia pcBal2 = new PartidoCompetencia("PC-5", LocalDate.of(2026, 10, 19), "Baloncesto", balMay, "Universidad Javeriana", "Coliseo");
        pcBal2.registrarResultado("64-70");
        club.agregarPartido(pcBal2);
        registrarDato(club, "PC-5", "S2", "puntos", 18);
        registrarDato(club, "PC-5", "S4", "puntos", 14);
        registrarDato(club, "PC-5", "S6", "puntos", 10);

        PartidoCompetencia pcVol1 = new PartidoCompetencia("PC-6", LocalDate.of(2026, 10, 25), "Voleibol", volMay, "Externado", "Coliseo");
        pcVol1.registrarResultado("3-1");
        club.agregarPartido(pcVol1);
        registrarDato(club, "PC-6", "S5", "aces", 5);
        registrarDato(club, "PC-6", "S2", "aces", 3);
        registrarDato(club, "PC-6", "S4", "aces", 2);

        Socio mateo = club.buscarSocio("S2");
        Socio valentina = club.buscarSocio("S5");
        Socio laura = club.buscarSocio("S1");
        Socio daniel = club.buscarSocio("S4");

        LocalDate baseSemana = LocalDate.of(2026, 10, 5);
        mateo.actualizarRanking("Tenis", 25, baseSemana);
        mateo.actualizarRanking("Tenis", 40, baseSemana.plusWeeks(1));
        mateo.actualizarRanking("Tenis", -15, baseSemana.plusWeeks(2));
        mateo.actualizarRanking("Tenis", 35, baseSemana.plusWeeks(3));
        mateo.actualizarRanking("Tenis", 30, baseSemana.plusWeeks(4));

        valentina.actualizarRanking("Tenis", 20, baseSemana);
        valentina.actualizarRanking("Tenis", -10, baseSemana.plusWeeks(1));
        valentina.actualizarRanking("Tenis", 30, baseSemana.plusWeeks(2));
        valentina.actualizarRanking("Tenis", 25, baseSemana.plusWeeks(3));

        laura.actualizarRanking("Tenis", 15, baseSemana);
        laura.actualizarRanking("Tenis", 20, baseSemana.plusWeeks(1));
        laura.actualizarRanking("Tenis", 10, baseSemana.plusWeeks(2));
        laura.actualizarRanking("Tenis", -5, baseSemana.plusWeeks(3));

        daniel.actualizarRanking("Padel", 1300, baseSemana);
        daniel.actualizarRanking("Padel", 30, baseSemana.plusWeeks(1));
        daniel.actualizarRanking("Padel", 45, baseSemana.plusWeeks(2));
        daniel.actualizarRanking("Padel", 20, baseSemana.plusWeeks(3));

        Entrenador carlos = (Entrenador) club.buscarUsuario("E1");
        Entrenador paula = (Entrenador) club.buscarUsuario("E2");
        Instalacion cancha = club.buscarInstalacion("TEN-2");

        String[][] asistenciaSemanas = {
            {"S2", "S4", "S6", "S7"},
            {"S2", "S4", "S6", "S7", "S8", "S9"},
            {"S2", "S6", "S7", "S8", "S10"},
            {"S2", "S4", "S6", "S7", "S8", "S9", "S10"}
        };
        for (int i = 0; i < asistenciaSemanas.length; i++) {
            SesionEntrenamiento sesionFut = carlos.planearSesion(baseSemana.plusWeeks(i), LocalTime.of(16, 0), 90, cancha);
            for (String idSocio : asistenciaSemanas[i]) {
                sesionFut.registrarAsistencia(new RegistroAsistencia(club.buscarSocio(idSocio), "Asistio", 4, null));
            }
        }

        String[][] asistenciaBal = {
            {"S2", "S4"},
            {"S2", "S4", "S6"},
            {"S2", "S6"},
            {"S2", "S4", "S6"}
        };
        for (int i = 0; i < asistenciaBal.length; i++) {
            SesionEntrenamiento sesionBal = paula.planearSesion(baseSemana.plusWeeks(i).plusDays(2), LocalTime.of(18, 0), 75, cancha);
            for (String idSocio : asistenciaBal[i]) {
                sesionBal.registrarAsistencia(new RegistroAsistencia(club.buscarSocio(idSocio), "Asistio", 5, null));
            }
        }

        LocalDate hoy = LocalDate.now();
        registrarVentaFecha(club, "S1", hoy.minusDays(4), new String[] {"P2", "P6"});
        registrarVentaFecha(club, "S2", hoy.minusDays(3), new String[] {"P1", "P5", "P8"});
        registrarVentaFecha(club, "S4", hoy.minusDays(2), new String[] {"P3", "P7", "P9"});
        registrarVentaFecha(club, "S5", hoy.minusDays(1), new String[] {"P2", "P5", "P6", "P8"});
        registrarVentaFecha(club, "S6", hoy, new String[] {"P3", "P7"});

        club.registrarMensualidad("S1", hoy.minusDays(4), 150000);
        club.registrarMensualidad("S2", hoy.minusDays(3), 180000);
        club.registrarMensualidad("S4", hoy.minusDays(2), 150000);
        club.registrarMensualidad("S5", hoy.minusDays(1), 180000);
        club.registrarMensualidad("S6", hoy, 150000);
    }

    private static void registrarDato(ClubDeportivoSeneca club, String idPartido, String idSocio, String clave, int valor) throws Exception {
        Map<String, Integer> datos = new HashMap<>();
        datos.put(clave, valor);
        club.registrarEstadistica(idPartido, idSocio, datos);
    }

    private static void registrarVentaFecha(ClubDeportivoSeneca club, String idUsuario, LocalDate fecha, String[] idsProductos) throws Exception {
        Venta venta = new Venta(fecha, idUsuario);
        for (String idProducto : idsProductos) {
            Producto producto = club.buscarProducto(idProducto);
            double subtotal = producto.getPrecioBase() + producto.getImpuesto();
            venta.agregarLineaVenta(new LineaVenta(producto, 1, subtotal));
        }
        venta.calcularTotalFinal(0);
        club.agregarVenta(venta);
    }
}
