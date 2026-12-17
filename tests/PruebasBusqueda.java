import biblioteca.Biblioteca;
import biblioteca.Libro;

public class PruebasBusqueda {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        b.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        b.agregar("La metamorfosis", "Franz Kafka");

        System.out.println("T01 exacta: " + (b.buscarPorTitulo("La metamorfosis").size() == 1 ? "PASS" : "FAIL"));
        System.out.println("T02 parcial: " + (b.buscarPorTitulo("quijote").size() == 1 ? "PASS" : "FAIL"));
        System.out.println("T03 mayúsculas: " + (b.buscarPorTitulo("METAMORFOSIS").size() == 1 ? "PASS" : "FAIL"));
        System.out.println("T04 sin resultados: " + (b.buscarPorTitulo("xyz").isEmpty() ? "PASS" : "FAIL"));
        System.out.println("T05 catálogo vacío: " + (new Biblioteca().buscarPorTitulo("a").isEmpty() ? "PASS" : "FAIL"));
    }
}
