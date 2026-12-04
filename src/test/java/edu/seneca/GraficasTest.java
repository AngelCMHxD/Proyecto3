package edu.seneca;

import edu.seneca.interfaz.graficas.DatosGraficas;
import edu.seneca.persistencia.GeneradorDatosPrueba;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GraficasTest {

    @Test
    @DisplayName("grafica de pastel calcula victorias, derrotas y empates con filtros")
    void resultadosEquipoYJugador() throws Exception {
        ClubDeportivoSeneca club = GeneradorDatosPrueba.crearClub();
        DatosGraficas datos = new DatosGraficas(club);

        DefaultPieDataset<String> dsEquipo = datos.crearDatasetResultadosEquipo("FUT-MAY", DatosGraficas.FILTRO_TODAS);
        assertEquals(3, dsEquipo.getItemCount());
        assertTrue(dsEquipo.getValue(0).intValue() > 0);
        assertTrue(dsEquipo.getValue(1).intValue() > 0);
        assertTrue(dsEquipo.getValue(2).intValue() > 0);

        DefaultPieDataset<String> dsSoloComp = datos.crearDatasetResultadosEquipo("FUT-MAY", DatosGraficas.FILTRO_PARTIDO_COMPETENCIA);
        assertEquals(1, dsSoloComp.getValue(0).intValue());
        assertEquals(1, dsSoloComp.getValue(1).intValue());
        assertEquals(1, dsSoloComp.getValue(2).intValue());

        DefaultPieDataset<String> dsJugador = datos.crearDatasetResultadosJugador("S2", DatosGraficas.FILTRO_TODAS);
        assertTrue(dsJugador.getValue(0).intValue() >= 2);
    }

    @Test
    @DisplayName("grafica de barras compara desempeno por equipo e ingresos netos de 5 dias sin impuestos")
    void barrasDesempenoEIngresos() throws Exception {
        ClubDeportivoSeneca club = GeneradorDatosPrueba.crearClub();
        DatosGraficas datos = new DatosGraficas(club);

        DefaultCategoryDataset dsFutbol = datos.crearDatasetDesempenoEquipo("FUT-MAY", DatosGraficas.FILTRO_TODAS);
        assertTrue(dsFutbol.getColumnCount() > 0);
        assertTrue(dsFutbol.getValue("Goles", "Mateo Rojas").intValue() > 0);

        LocalDate inicio = LocalDate.now().minusDays(4);
        DefaultCategoryDataset dsIngresos = datos.crearDatasetIngresos5Dias(inicio);
        assertEquals(5, dsIngresos.getColumnCount());
        assertEquals(3, dsIngresos.getRowCount());
        assertTrue(dsIngresos.getValue("Mensualidades", inicio.toString()).doubleValue() > 0);
        assertTrue(dsIngresos.getValue("Tienda (sin impuestos)", inicio.toString()).doubleValue() > 0);
    }

    @Test
    @DisplayName("grafica de lineas muestra evolucion de ranking y asistencia a entrenamientos")
    void lineasRankingYAsistencia() throws Exception {
        ClubDeportivoSeneca club = GeneradorDatosPrueba.crearClub();
        DatosGraficas datos = new DatosGraficas(club);

        DefaultCategoryDataset dsRanking = datos.crearDatasetEvolucionRanking("S2", "Tenis");
        assertTrue(dsRanking.getColumnCount() >= 5);

        DefaultCategoryDataset dsAsistencia = datos.crearDatasetAsistenciaEquipo("FUT-MAY");
        assertTrue(dsAsistencia.getColumnCount() >= 4);
    }

    @Test
    @DisplayName("grafica complementaria muestra ocupacion de cupos por torneo con filtros")
    void ocupacionTorneos() throws Exception {
        ClubDeportivoSeneca club = GeneradorDatosPrueba.crearClub();
        DatosGraficas datos = new DatosGraficas(club);

        DefaultCategoryDataset dsTodos = datos.crearDatasetOcupacionTorneos(DatosGraficas.FILTRO_TODAS, DatosGraficas.FILTRO_TODAS);
        assertTrue(dsTodos.getColumnCount() >= 5);
        assertEquals(3, dsTodos.getRowCount());

        DefaultCategoryDataset dsSoloTenis = datos.crearDatasetOcupacionTorneos("Tenis", DatosGraficas.FILTRO_TORNEO_COMPETITIVO);
        assertEquals(1, dsSoloTenis.getColumnCount());
    }
}
