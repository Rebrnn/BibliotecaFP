package biblioteca;

import java.time.LocalDate;

/** Modelo inmutable de un libro del catálogo. */
public record Libro(int id, String titulo, String autor, String prestatario,
                    LocalDate fechaPrestamo, LocalDate fechaDevolucion) {

    public Libro(int id, String titulo, String autor, String prestatario) {
        this(id, titulo, autor, prestatario, null, null);
    }

    public boolean disponible() {
        return prestatario == null;
    }

    public boolean retrasado() {
        return !disponible() && fechaDevolucion != null
                && LocalDate.now().isAfter(fechaDevolucion);
    }
}

