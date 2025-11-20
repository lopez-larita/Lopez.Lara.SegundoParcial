package Entidades;

public class RobotIndustrial extends Robot {

    private int capacidadCargaMaxima; //en kg

    public RobotIndustrial(String nombre, int nivelEnergia, int numeroSerie, int capacidadCargaMaxima) throws NumeroSerieDuplicadoException, EnergiaFueraDeRangoException, NumeroSerieNegativoException {
        super(nombre, nivelEnergia, numeroSerie);
        this.capacidadCargaMaxima = capacidadCargaMaxima;
    }

    public int getCapacidadCargaMaxima() {
        return this.capacidadCargaMaxima;
    }

    public void setCapacidadCargaMaxima(int capacidadCargaMaxima) {
        this.capacidadCargaMaxima = capacidadCargaMaxima;
    }

    @Override
    public String toString() {
        return super.toString() + ", Capacidad de Carga Maxima: " + this.capacidadCargaMaxima;
    }

}
