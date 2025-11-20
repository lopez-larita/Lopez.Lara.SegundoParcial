package Entidades;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class BibliotecaRobots {

    private static final String RUTA = "robots.json";

    // GUARDAR
    public static void guardarRobots(ArrayList<Robot> robots) {
        try (FileWriter writer = new FileWriter(RUTA)) {

            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();

            gson.toJson(robots, writer);

            System.out.println("Robot guardado en JSON.");

        } catch (IOException e) {
            System.err.println("Error guardando JSON: " + e.getMessage());
        }
    }

    // CARGAR
    public static ArrayList<Robot> cargarRobots() {

        try (FileReader reader = new FileReader(RUTA)) {

            Gson gson = new Gson();

            Type tipoLista = new TypeToken<ArrayList<Robot>>() {}.getType();

            ArrayList<Robot> robots = gson.fromJson(reader, tipoLista);

            if (robots == null)
                return new ArrayList<>();

            System.out.println("Robots cargados desde JSON.");

            return robots;

        } catch (IOException e) {
            System.out.println("No se encontró JSON. Se crea lista vacía.");
            return new ArrayList<>();
        }
    }
}
