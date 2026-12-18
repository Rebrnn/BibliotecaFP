import biblioteca.Biblioteca;
import biblioteca.Libro;

public class PruebasDevoluciones {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro l = b.agregar("El Quijote", "Cervantes");
        b.prestar(l.id(), "Ana");

        Libro p = b.listar().get(0);
        System.out.println("T01 fecha devolución a 14 días: "
                + (p.fechaDevolucion().equals(p.fechaPrestamo().plusDays(14)) ? "PASS" : "FAIL"));
        System.out.println("T02 préstamo nuevo no retrasado: "
                + (p.retrasado() ? "FAIL" : "PASS"));

        b.devolver(l.id());
        Libro d = b.listar().get(0);
        System.out.println("T03 devuelto sin fechas: "
                + (d.fechaPrestamo() == null && d.fechaDevolucion() == null ? "PASS" : "FAIL"));
        System.out.println("T04 devuelto no retrasado: "
                + (d.retrasado() ? "FAIL" : "PASS"));
    }
}
