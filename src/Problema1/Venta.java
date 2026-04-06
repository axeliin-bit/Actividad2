package Problema1;

public class Venta {

    private Prenda prenda;
    private Lote lote;

    public Venta(Prenda prenda, Lote lote) {
        this.prenda = prenda;
        this.lote = lote;
    }

    // Precio por pieza = +15%
    public double precioPorPrenda() {
        return prenda.getCostoProduccion() * 1.15;
    }

    // Precio por lote completo = +5% por pieza
    public double precioPorLote() {
        return prenda.getCostoProduccion() * 1.05 * lote.getNoPiezas();
    }

    // Monto de recuperación total
    public double montoRecuperacion() {
        return precioPorPrenda() * lote.getNoPiezas();
    }

    public void mostrarResumen() {
        System.out.println(prenda);
        System.out.println(lote);
        System.out.println("Precio por prenda: $" + precioPorPrenda());
        System.out.println("Costo total del lote: $" +
                lote.calcularCostoLote(prenda.getCostoProduccion()));
        System.out.println("Monto de recuperación: $" + montoRecuperacion());
    }
}