# Diseño: búsqueda por título

## Objetivo
Permitir localizar libros del catálogo por coincidencia parcial del título,
sin distinguir mayúsculas ni minúsculas.

## Requisitos
- Búsqueda parcial: "quijote" encuentra "Don Quijote de la Mancha".
- Insensible a mayúsculas y a espacios sobrantes.
- Si no hay coincidencias, devolver lista vacía y mostrar "No se encontraron libros".
- No modifica el catálogo ni el estado de los préstamos.

## Archivos afectados
- `Biblioteca.java`: método `buscarPorTitulo(String texto)`.
- `Main.java`: opción 6 del menú.

## Ejemplos
| Entrada | Salida esperada |
|---|---|
| `quijote` | Don Quijote de la Mancha |
| `METAMORFOSIS` | La metamorfosis |
| `xyz` | No se encontraron libros |
