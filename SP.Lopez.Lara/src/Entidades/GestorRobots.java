package Entidades;

import java.util.ArrayList;

public class GestorRobots {

    private ArrayList<Robot> robots = new ArrayList<>();
    private ArrayList<RobotDomestico> robotsDomesticos = new ArrayList<>();
    private ArrayList<RobotIndustrial> robotsIndustriales = new ArrayList<>();

    //Robots Domesticos
    public RobotDomestico crearRobotDomestico(String nombre, int nivelEnergia, int numeroSerie, int cantidadTareasDomesticas) throws EnergiaFueraDeRangoException, NumeroSerieDuplicadoException, NumeroSerieNegativoException {

        RobotDomestico robot = new RobotDomestico(nombre, nivelEnergia, numeroSerie, cantidadTareasDomesticas);
        robotsDomesticos.add(robot);
        robots.add(robot);
        BibliotecaRobots.guardarRobots(robots);
        return robot;

    }

    public RobotDomestico modificarRobotDomestico(RobotDomestico robot, int cantidadTareasDomesticas) {
        robot.setCantidadTareasDomesticas(cantidadTareasDomesticas);
        return robot;
    }

    public void eliminarRobotDomestico(RobotDomestico robot) {
        if (robotsDomesticos.remove(robot)) {
            Robot.eliminarNumeroSerie(robot.getNumeroSerie());
            BibliotecaRobots.guardarRobots(robots);
            System.out.println("Robot doméstico eliminado correctamente.");
        } else {
            System.err.println("No se encontró el robot doméstico en la lista.");
        }
    }

    //Robots industriales
    public RobotIndustrial crearRobotIndustrial(String nombre, int nivelEnergia, int numeroSerie, int capacidadCargaMaxima) throws EnergiaFueraDeRangoException, NumeroSerieDuplicadoException, NumeroSerieNegativoException {

        RobotIndustrial robot = new RobotIndustrial(nombre, nivelEnergia, numeroSerie, capacidadCargaMaxima);
        robotsIndustriales.add(robot);
        robots.add(robot);
        BibliotecaRobots.guardarRobots(robots);
        return robot;

    }

    public RobotIndustrial modificarRobotIndustrial(RobotIndustrial robot, int capacidadCargaMaxima) {
        robot.setCapacidadCargaMaxima(capacidadCargaMaxima);
        return robot;
    }

    public void eliminarRobotIndustrial(RobotIndustrial robot) {
        if (robotsIndustriales.remove(robot)) {
            Robot.eliminarNumeroSerie(robot.getNumeroSerie());
            BibliotecaRobots.guardarRobots(robots);
            System.out.println("Robot doméstico eliminado correctamente.");
        } else {
            System.err.println("No se encontró el robot doméstico en la lista.");
        }
    }

    //Filtrar por energia
    public ArrayList<Robot> obtenerRobotsEnergiaBaja() {
        ArrayList<Robot> robotsEnergiaBaja = new ArrayList<>();

        for (Robot r : robots) {
            if (r.tieneEnergiaBaja()) {
                robotsEnergiaBaja.add(r);
            }
        }

        return robotsEnergiaBaja;
    }

    public ArrayList<Robot> obtenerTodos() {
        return this.robots;
    }
}
