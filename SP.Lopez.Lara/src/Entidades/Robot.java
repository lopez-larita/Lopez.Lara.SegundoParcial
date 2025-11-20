package Entidades;

import java.util.ArrayList;

public abstract class Robot implements FiltrablePorEnergia{

    private String nombre;
    private int nivelEnergia; // entre 0 y 100 es valido
    private int numeroSerie; //no puede ser negativo ni repetirse con otros robots

    private static ArrayList<Integer> numerosSerieRegistrados = new ArrayList();

    public Robot(String nombre, int nivelEnergia, int numeroSerie)
            throws EnergiaFueraDeRangoException, NumeroSerieDuplicadoException, NumeroSerieNegativoException {

        if (nivelEnergia < 0 || nivelEnergia > 100) {
            throw new EnergiaFueraDeRangoException("Error: El nivel de energía debe estar entre 0 y 100.");
        }

        if (numeroSerie <= 0) {
            throw new NumeroSerieNegativoException("Error: El número de serie debe ser positivo.");
        }

        if (numerosSerieRegistrados.contains(numeroSerie)) {
            throw new NumeroSerieDuplicadoException("Error: El número de serie ya está registrado.");
        }

        this.nombre = nombre;
        this.nivelEnergia = nivelEnergia;
        this.numeroSerie = numeroSerie;

        numerosSerieRegistrados.add(numeroSerie);
    }

    public static void eliminarNumeroSerie(int numeroSerie) {
        numerosSerieRegistrados.remove(Integer.valueOf(numeroSerie));
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getNivelEnergia() {
        return this.nivelEnergia;
    }

    public int getNumeroSerie() {
        return this.numeroSerie;
    }

    @Override
    public String toString() {
        return "Nombre: " + this.nombre + ", Nivel de Energia: " + this.nivelEnergia + ", Numero de Serie:" + this.numeroSerie;
    }

    @Override
    public boolean tieneEnergiaBaja() {
        return nivelEnergia < 20;
    }
    
    

}
