import biblioteca.Biblioteca;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PruebasExportacion {
    public static void main(String[] args) throws Exception {
        Biblioteca b = new Biblioteca();
        b.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        b.agregar("La metamorfosis", "Franz Kafka");
        b.prestar(2, "Ana");

        Path csv = Path.of("catalogo.csv");
        b.exportarCsv(csv);
        List<String> lineas = Files.readAllLines(csv);

        System.out.println("T01 cabecera: " + (lineas.get(0).equals("id;titulo;autor;prestatario") ? "PASS" : "FAIL"));
        System.out.println("T02 tres líneas: " + (lineas.size() == 3 ? "PASS" : "FAIL"));
        System.out.println("T03 disponible vacío: " + (lineas.get(1).endsWith(";") ? "PASS" : "FAIL"));
        System.out.println("T04 prestado con nombre: " + (lineas.get(2).endsWith(";Ana") ? "PASS" : "FAIL"));

        Biblioteca vacia = new Biblioteca();
        vacia.exportarCsv(csv);
        System.out.println("T05 catálogo vacío solo cabecera: "
                + (Files.readAllLines(csv).size() == 1 ? "PASS" : "FAIL"));
    }
}
