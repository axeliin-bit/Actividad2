package Problema1;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Crear prenda
        Prenda p1 = new Prenda(
                "Camisa Slim Fit",
                "Algodón",
                200,
                "Masculino",
                "Verano"
        );

        // Crear lote
        Lote lote1 = new Lote(
                101,
                50,
                LocalDate.of(2026, 3, 10)
        );

        // Crear venta
        Venta venta1 = new Venta(p1, lote1);

        // Mostrar resultados
        venta1.mostrarResumen();
    }
}