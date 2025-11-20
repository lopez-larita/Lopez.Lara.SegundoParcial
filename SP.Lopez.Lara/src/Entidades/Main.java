package Entidades;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws EnergiaFueraDeRangoException {

        GestorRobots gestor = new GestorRobots();
        // Lista para robots con energía baja
        List<Robot> robotsBajaEnergia = new ArrayList<>();

        //Robots válidos
        System.out.println("Creando robots...");
        try {
            RobotDomestico rd1 = gestor.crearRobotDomestico("Limpito", 10, 100, 8); //energia baja
            RobotDomestico rd2 = gestor.crearRobotDomestico("Cocinita", 80, 200, 3);
            RobotIndustrial ri1 = gestor.crearRobotIndustrial("Fabrica-1", 15, 300, 500); //energia baja
            RobotIndustrial ri2 = gestor.crearRobotIndustrial("Grua1", 90, 301, 200);

        } catch (EnergiaFueraDeRangoException | NumeroSerieDuplicadoException | NumeroSerieNegativoException e) {
            System.err.println(e.getMessage());
        }

        try {
            gestor.crearRobotDomestico("robotEnergiaInvalida", 150, 1, 5); // 150 es inválido en energia
        } catch (EnergiaFueraDeRangoException | NumeroSerieDuplicadoException | NumeroSerieNegativoException e) {
            System.err.println(e.getMessage());
        }

        try {
            gestor.crearRobotIndustrial("robotNumeroSerieNegarivo", 50, -10, 100); // numero de serie negativo
        } catch (EnergiaFueraDeRangoException | NumeroSerieDuplicadoException | NumeroSerieNegativoException e) {
            System.err.println(e.getMessage());
        }

        try {
            gestor.crearRobotDomestico("robotNumeroSerieDuplicado", 50, 100, 2); //numero de serie duplicado
        } catch (EnergiaFueraDeRangoException | NumeroSerieDuplicadoException | NumeroSerieNegativoException e) {
            System.err.println(e.getMessage());
        }

        //Detectar robots con energía baja
        ArrayList<Robot> listaRobots = gestor.obtenerTodos();

        for (Robot r : listaRobots) {
            if (r != null && r.tieneEnergiaBaja()) {
                robotsBajaEnergia.add(r);
            }
        }

        // Mostrar
        System.out.println("\nRobots con energia baja:");
        for (Robot r : robotsBajaEnergia) {
            System.out.println(r);
        }

        // Exportar a CSV de robots con energia baja
        try {
            new ExportadorCSV<Robot>().exportar("robotsBajaEnergia.csv", robotsBajaEnergia);
            System.out.println("\nArchivo CSV exportado con exito");
        } catch (Exception e) {
            System.out.println("Error exportando CSV.");
        }

        //Mostrar robots desde el json:
        //System.out.println("Mostrar robots cargados desde JSON");
        //ArrayList<Robot> robotsCargados = BibliotecaRobots.cargarRobots();

        //for (Robot r : robotsCargados) {
        //    System.out.println(r);
        //}

    }
}
