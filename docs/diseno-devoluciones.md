# Diseño: fechas de devolución

## Objetivo
Registrar la fecha de préstamo y calcular la fecha de devolución (14 días
naturales), avisando cuando el plazo se ha superado.

## Requisitos
- Al prestar un libro se guarda `fechaPrestamo` (LocalDate) y se calcula
  `fechaDevolucion = fechaPrestamo.plusDays(14)`.
- Un préstamo está "retrasado" si `LocalDate.now()` es posterior a la fecha
  de devolución y el libro sigue prestado.
- Al devolver se limpian ambas fechas.
- Los libros disponibles no muestran fechas ni aviso.

## Archivos afectados
- `Libro.java`: campos `fechaPrestamo` y `fechaDevolucion`.
- `Biblioteca.java`: cálculo en `prestar` y `devolver`; método `estaRetrasado`.
- `Main.java`: mostrar fechas y marca de retraso en el listado.

## Ejemplo
Préstamo el 2026-12-01 → devolución 2026-12-15.
Consultado el 2026-12-16 → "RETRASADO".
