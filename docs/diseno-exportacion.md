# Diseño: exportación del catálogo a CSV

## Objetivo
Volcar el catálogo a un archivo CSV (UTF-8) legible por hoja de cálculo.

## Requisitos
- Columnas: id, titulo, autor, prestatario (vacío si disponible).
- Separador `;` para no chocar con comas de los títulos.
- Cabecera siempre presente, aunque el catálogo esté vacío.
- Los campos con `;` o comillas se escapan duplicando comillas y encerrando
  el campo entre comillas.
- Si el archivo no se puede escribir, informar del error sin cerrar la app.

## Archivos afectados
- `Biblioteca.java`: método `exportarCsv(Path destino)`.
- `Main.java`: opción 7 del menú.

## Ejemplo
id;titulo;autor;prestatario
1;Don Quijote de la Mancha;Miguel de Cervantes;
2;La metamorfosis;Franz Kafka;Ana
