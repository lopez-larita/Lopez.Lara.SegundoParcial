package Entidades;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExportadorCSV<T> {

    public void exportar(String archivo, List<T> datos) throws IOException {

        FileWriter fw = new FileWriter(archivo);

        for (T item : datos) {
            fw.write(item.toString() + "\n");   // usa el toString del objeto
        }

        fw.close();
    }
}
