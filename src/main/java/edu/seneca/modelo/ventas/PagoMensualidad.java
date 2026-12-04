package edu.seneca.modelo.ventas;

import java.io.Serializable;
import java.time.LocalDate;

public class PagoMensualidad implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idSocio;
    private LocalDate fecha;
    private double valorNeto;

    public PagoMensualidad(String idSocio, LocalDate fecha, double valorNeto) {
        this.idSocio = idSocio;
        this.fecha = fecha;
        this.valorNeto = valorNeto;
    }

    public String getIdSocio() {
        return idSocio;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public double getValorNeto() {
        return valorNeto;
    }
}
