package Problema2;

public class Main {

    public static void main(String[] args) {

        // Crear fruta
        Fruta manzana = new Fruta("Manzana", 10, 500, 800);

        // Crear periodos
        PeriodoCosecha p1 = new PeriodoCosecha("Primavera", 2.5f, manzana);
        PeriodoCosecha p2 = new PeriodoCosecha("Otoño", 3.0f, manzana);

        // Agregar periodos
        manzana.agregarPeriodo(p1);
        manzana.agregarPeriodo(p2);

        // Mostrar información
        System.out.println(manzana);

        for (PeriodoCosecha p : manzana.obtenerPeriodos()) {
            System.out.println("\n" + p);
            System.out.println("Costo total: $" + p.calcularCostoTotalPeriodo());
            System.out.println("Ganancia estimada: $" + p.calcularGananciaEstimada());
        }

        // Eliminar un periodo
        manzana.eliminarPeriodo("Primavera");

        System.out.println("\nDespués de eliminar Primavera:");
        for (PeriodoCosecha p : manzana.obtenerPeriodos()) {
            System.out.println(p);
        }
    }
}