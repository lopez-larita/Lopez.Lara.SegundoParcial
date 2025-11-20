package Entidades;

public class RobotDomestico extends Robot{
    
    private int cantidadTareasDomesticas;

    public RobotDomestico(String nombre, int nivelEnergia, int numeroSerie, int cantidadTareasDomesticas) throws EnergiaFueraDeRangoException, NumeroSerieDuplicadoException, NumeroSerieNegativoException {
        super(nombre, nivelEnergia, numeroSerie);
        this.cantidadTareasDomesticas = cantidadTareasDomesticas;
    }

    public int getCantidadTareasDomesticas() {
        return this.cantidadTareasDomesticas;
    }

    public void setCantidadTareasDomesticas(int cantidadTareasDomesticas) {
        this.cantidadTareasDomesticas = cantidadTareasDomesticas;
    }

    @Override
    public String toString() {
        return super.toString() +  ", Cantidad de Tareas Domesticas: " + cantidadTareasDomesticas;
    }
    
    
    
    

}
