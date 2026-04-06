package Problema3;

public class Observacion {

    private double latitud;
    private String latitudHemisferio; // N o S
    private double longitud;
    private String longitudHemisferio; // E o O
    private double desplazamiento;
    private String mesDeObservacion;

    public Observacion(double latitud, String latitudHemisferio,
                       double longitud, String longitudHemisferio,
                       String mesDeObservacion) {
        this.latitud = latitud;
        this.latitudHemisferio = latitudHemisferio;
        this.longitud = longitud;
        this.longitudHemisferio = longitudHemisferio;
        this.mesDeObservacion = mesDeObservacion;
        this.desplazamiento = 0;
    }

    public double getLatitud() {
        return latitud;
    }

    public String getLatitudHemisferio() {
        return latitudHemisferio;
    }

    public double getLongitud() {
        return longitud;
    }

    public String getLongitudHemisferio() {
        return longitudHemisferio;
    }

    public String getMesDeObservacion() {
        return mesDeObservacion;
    }

    public double getDesplazamiento() {
        return desplazamiento;
    }

    public void asignarDesplazamiento(double desplazamiento) {
        this.desplazamiento = desplazamiento;
    }

    // Calcula distancia entre dos observaciones (simple)
    public double calcularDesplazamiento(Observacion otra) {
        double deltaLat = this.latitud - otra.latitud;
        double deltaLon = this.longitud - otra.longitud;
        return Math.sqrt(deltaLat * deltaLat + deltaLon * deltaLon);
    }

    public String obtenerPosicion() {
        return latitud + "° " + latitudHemisferio + ", " +
                longitud + "° " + longitudHemisferio;
    }
}