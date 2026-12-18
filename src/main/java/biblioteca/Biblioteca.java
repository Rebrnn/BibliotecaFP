package biblioteca;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;


/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;

    public Libro agregar(String titulo, String autor) {
        Libro libro = new Libro(siguienteId, validar(titulo), validar(autor), null);
        libros.put(siguienteId++, libro);
        return libro;
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    public boolean prestar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), validar(persona)));
        return true;
    }

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), null));
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
    public void exportarCsv(Path destino) throws IOException {
    try (BufferedWriter w = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
        w.write("id;titulo;autor;prestatario");
        w.newLine();
        for (Libro libro : libros.values()) {
            w.write(libro.id() + ";" + escapar(libro.titulo()) + ";"
                    + escapar(libro.autor()) + ";"
                    + (libro.disponible() ? "" : escapar(libro.prestatario())));
            w.newLine();
        }
    }
}

private static String escapar(String campo) {
    if (campo == null) return "";
    if (campo.contains(";") || campo.contains("\"")) {
        return "\"" + campo.replace("\"", "\"\"") + "\"";
    }
    return campo;
}

}
