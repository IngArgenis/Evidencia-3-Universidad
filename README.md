# 🎓 Sistema de Gestión Universitaria en Java

Repositorio de la Evidencia Final de la materia de Computación en Java. Este proyecto integra los pilares de la Programación Orientada a Objetos (POO), manejo de excepciones personalizadas, flujos de entrada/salida (Streams), programación funcional y ejecución mediante argumentos en consola.

## 🛠️ Características del Programa

La arquitectura está dividida en siete archivos (`Persona`, `Estudiante`, `Materia`, `Universidad`, `Imprimible`, `CalificacionInvalidaException` y `Main`) aplicando los siguientes conceptos:

* **POO y Encapsulamiento:** Uso de la clase abstracta `Persona` con atributos `private`, herencia en `Estudiante`, polimorfismo mediante sobreescritura de métodos (`@Override`) e implementación de la interfaz `Imprimible` en `Universidad`.
* **Excepciones Personalizadas:** Validación del rango de calificaciones (`0` a `100`) lanzando `CalificacionInvalidaException`, controlada mediante bloques `try-catch` junto con errores de captura en teclado.
* **Persistencia con Streams:** Escritura y lectura de materias mediante **Byte Streams** (`FileOutputStream` / `FileInputStream`) y de registros de alumnos mediante **Character Streams** (`FileWriter` / `BufferedReader`).
* **Programación Funcional:** Uso de expresiones lambda (`.filter()`) para filtrar alumnos aprobados y métodos de referencia (`System.out::println`, `Estudiante::mostrarInformacion`) para recorrer listas.
* **Línea de Comandos y Entrada Estándar:** Carga inicial de materias a través del arreglo `args` desde la terminal y captura interactiva con `Scanner`.

---
> Desarrollado por: ING. En Sistemas Argenis
