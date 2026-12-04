package edu.seneca.modelo.usuarios;

import java.io.Serializable;
import java.time.LocalDate;

public class RegistroRanking implements Serializable {

    private static final long serialVersionUID = 1L;

    private String disciplina;
    private LocalDate fecha;
    private int puntaje;

    public RegistroRanking(String disciplina, LocalDate fecha, int puntaje) {
        this.disciplina = disciplina;
        this.fecha = fecha;
        this.puntaje = puntaje;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getPuntaje() {
        return puntaje;
    }
}
