import java.util.ArrayList;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

// 3 y 6. Clase Universidad que gestiona listas e implementa Imprimible
public class Universidad implements Imprimible {
    private String nombreUniversidad;
    private ArrayList<Estudiante> estudiantes;
    private ArrayList<Materia> materias;

    public Universidad(String nombreUniversidad) {
        this.nombreUniversidad = nombreUniversidad;
        this.estudiantes = new ArrayList<>();
        this.materias = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }

    // 8. Escribir datos de materias usando Byte Streams (FileOutputStream)
    public void guardarMateriasByteStream(String archivo) {
        try (FileOutputStream fos = new FileOutputStream(archivo)) {
            for (Materia m : materias) {
                String linea = m.getNombreMateria() + " - Calificación base: " + m.getCalificacion() + "\n";
                fos.write(linea.getBytes());
            }
            System.out.println("[Byte Stream] Materias guardadas en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al escribir con Byte Stream: " + e.getMessage());
        }
    }

    // 8. Leer datos de materias usando Byte Streams (FileInputStream)
    public void leerMateriasByteStream(String archivo) {
        System.out.println("\n--- Lectura de Materias (Byte Stream) ---");
        try (FileInputStream fis = new FileInputStream(archivo)) {
            int byteLeido;
            while ((byteLeido = fis.read()) != -1) {
                System.out.print((char) byteLeido);
            }
        } catch (IOException e) {
            System.out.println("Error al leer con Byte Stream: " + e.getMessage());
        }
    }

    // 8. Escribir datos de estudiantes usando Character Streams (FileWriter)
    public void guardarEstudiantesCharStream(String archivo) {
        try (FileWriter fw = new FileWriter(archivo)) {
            for (Estudiante e : estudiantes) {
                fw.write("Alumno: " + e.getNombre() + " | Edad: " + e.getEdad() + " | Promedio: " + String.format("%.2f", e.calcularPromedio()) + "\n");
            }
            System.out.println("[Character Stream] Estudiantes guardados en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al escribir con Character Stream: " + e.getMessage());
        }
    }

    // 8. Leer datos de estudiantes usando Character Streams (FileReader + BufferedReader)
    public void leerEstudiantesCharStream(String archivo) {
        System.out.println("\n--- Lectura de Estudiantes (Character Stream) ---");
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer con Character Stream: " + e.getMessage());
        }
    }

    // 9. Uso de expresiones lambda y métodos de referencia en listas de estudiantes
    public void analizarEstudiantes() {
        System.out.println("\n--- Resumen con Método de Referencia ---");
        // Método de referencia para imprimir cada estudiante usando su toString()
        estudiantes.forEach(System.out::println);

        System.out.println("\n--- Alumnos Aprobados >= 70 (Expresión Lambda) ---");
        // Expresión lambda para filtrar y mostrar alumnos aprobados
        estudiantes.stream()
                   .filter(e -> e.calcularPromedio() >= 70)
                   .forEach(e -> System.out.println("Aprobado: " + e.getNombre() + " con " + String.format("%.2f", e.calcularPromedio())));
    }

    // 6. Implementación del método de la interfaz Imprimible
    @Override
    public void imprimir() {
        System.out.println("\n========================================");
        System.out.println("REPORTE OFICIAL - " + nombreUniversidad.toUpperCase());
        System.out.println("========================================");
        // Método de referencia llamando a mostrarInformacion de cada Estudiante
        estudiantes.forEach(Estudiante::mostrarInformacion);
    }
}