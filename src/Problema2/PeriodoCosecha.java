package Problema2;

public class PeriodoCosecha {

    private float cantidadCosechada; // toneladas totales
    private String temporada;
    private Fruta fruta;
    private float cantidadEstimadaPorHectarea;

    public PeriodoCosecha(String temporada,
                          float cantidadEstimadaPorHectarea,
                          Fruta fruta) {
        this.temporada = temporada;
        this.cantidadEstimadaPorHectarea = cantidadEstimadaPorHectarea;
        this.fruta = fruta;
        this.cantidadCosechada = 0;
    }

    // Calcula producción total (toneladas)
    public double calcularProduccionTotal() {
        return fruta.getExtension() * cantidadEstimadaPorHectarea;
    }

    // Calcula costo total del periodo
    public double calcularCostoTotalPeriodo() {
        return calcularProduccionTotal() * fruta.getCostoProduccion();
    }

    // Calcula ganancia estimada del periodo
    public double calcularGananciaEstimada() {
        double ingreso = calcularProduccionTotal() * fruta.getPrecioVenta();
        double costo = calcularCostoTotalPeriodo();
        return ingreso - costo;
    }

    public String getTemporada() {
        return temporada;
    }

    public float getCantidadEstimadaPorHectarea() {
        return cantidadEstimadaPorHectarea;
    }

    public String toString() {
        return "Temporada: " + temporada +
                ", Ton/Ha: " + cantidadEstimadaPorHectarea +
                ", Producción total: " + calcularProduccionTotal();
    }
}