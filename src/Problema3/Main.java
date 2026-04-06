package Problema3;

public class Main {

    public static void main(String[] args) {

        // Crear cuerpo celeste
        CuerpoCeleste estrella = new CuerpoCeleste(
                "Estrella X",
                "Gaseoso",
                4.5,
                "años luz"
        );

        // Crear observaciones
        Observacion obs1 = new Observacion(20.5, "N", 100.3, "E", "Enero");
        Observacion obs2 = new Observacion(22.0, "N", 102.1, "E", "Marzo");

        // Agregar observaciones
        estrella.agregarObservacion(obs1);
        estrella.agregarObservacion(obs2);

        // Mostrar datos
        System.out.println("Cuerpo Celeste: " + estrella.getNombre());
        System.out.println("Composición: " + estrella.getComposicion());

        // Calcular desplazamiento
        double desplazamiento = estrella.calcularDesplazamiento(0, 1);

        System.out.println("Desplazamiento entre observaciones: " + desplazamiento);

        // Mostrar posiciones
        for (Observacion o : estrella.obtenerObservaciones()) {
            System.out.println("Posición: " + o.obtenerPosicion() +
                    " | Mes: " + o.getMesDeObservacion());
        }
    }
}