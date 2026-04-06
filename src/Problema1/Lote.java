package Problema1;

import java.time.LocalDate;

public class Lote {

    private int noLote;
    private int noPiezas;
    private LocalDate fechaProduccion;

    public Lote(int noLote, int noPiezas, LocalDate fechaProduccion) {
        this.noLote = noLote;
        this.noPiezas = noPiezas;
        this.fechaProduccion = fechaProduccion;
    }

    public int getNoPiezas() {
        return noPiezas;
    }

    public LocalDate getFechaProduccion() {
        return fechaProduccion;
    }

    public double calcularCostoLote(double costoProduccion) {
        return costoProduccion * noPiezas;
    }

    public String toString() {
        return "Lote #" + noLote +
                ", Piezas: " + noPiezas +
                ", Fecha: " + fechaProduccion;
    }
}