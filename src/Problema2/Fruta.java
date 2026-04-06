package Problema2;

import java.util.ArrayList;

public class Fruta {

    private String nombre;
    private float extension; // hectáreas
    private float costoProduccion; // por tonelada
    private float precioVenta; // por tonelada
    private ArrayList<PeriodoCosecha> periodos;

    public Fruta(String nombre, float extension,
                 float costoProduccion, float precioVenta) {
        this.nombre = nombre;
        this.extension = extension;
        this.costoProduccion = costoProduccion;
        this.precioVenta = precioVenta;
        this.periodos = new ArrayList<>();
    }

    public void agregarPeriodo(PeriodoCosecha p) {
        periodos.add(p);
    }

    public void eliminarPeriodo(String temporada) {
        periodos.removeIf(p -> p.getTemporada().equalsIgnoreCase(temporada));
    }

    public ArrayList<PeriodoCosecha> obtenerPeriodos() {
        return periodos;
    }

    public float getExtension() {
        return extension;
    }

    public float getCostoProduccion() {
        return costoProduccion;
    }

    public float getPrecioVenta() {
        return precioVenta;
    }

    public String toString() {
        return "Fruta: " + nombre +
                ", Hectáreas: " + extension +
                ", Costo/Ton: " + costoProduccion +
                ", Precio/Ton: " + precioVenta;
    }
}