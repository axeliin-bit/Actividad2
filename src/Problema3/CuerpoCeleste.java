package Problema3;

import java.util.ArrayList;

public class CuerpoCeleste {

    private String nombre;
    private String composicion;
    private double distanciaDeLaTierra;
    private String unidadDistancia;
    private ArrayList<Observacion> observaciones;

    public CuerpoCeleste(String nombre, String composicion,
                         double distanciaDeLaTierra, String unidadDistancia) {
        this.nombre = nombre;
        this.composicion = composicion;
        this.distanciaDeLaTierra = distanciaDeLaTierra;
        this.unidadDistancia = unidadDistancia;
        this.observaciones = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getComposicion() {
        return composicion;
    }

    public double getDistanciaDeLaTierra() {
        return distanciaDeLaTierra;
    }

    public String getUnidadDistancia() {
        return unidadDistancia;
    }

    public void agregarObservacion(Observacion obs) {
        observaciones.add(obs);
    }

    public ArrayList<Observacion> obtenerObservaciones() {
        return observaciones;
    }

    // Calcula desplazamiento entre dos observaciones por índice
    public double calcularDesplazamiento(int i, int j) {
        if (i < observaciones.size() && j < observaciones.size()) {
            Observacion o1 = observaciones.get(i);
            Observacion o2 = observaciones.get(j);

            double desplazamiento = o1.calcularDesplazamiento(o2);
            o1.asignarDesplazamiento(desplazamiento);

            return desplazamiento;
        }
        return -1;
    }
}