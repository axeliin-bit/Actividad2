package Problema1;

public class Prenda {

    private String modelo;
    private String tela;
    private double costoProduccion;
    private String genero;
    private String temporada;

    public Prenda(String modelo, String tela, double costoProduccion,
                  String genero, String temporada) {
        this.modelo = modelo;
        this.tela = tela;
        this.costoProduccion = costoProduccion;
        this.genero = genero;
        this.temporada = temporada;
    }

    public double getCostoProduccion() {
        return costoProduccion;
    }

    public void setCostoProduccion(double costoProduccion) {
        this.costoProduccion = costoProduccion;
    }

    public String toString() {
        return "Modelo: " + modelo +
                ", Tela: " + tela +
                ", Costo: " + costoProduccion +
                ", Genero: " + genero +
                ", Temporada: " + temporada;
    }
}